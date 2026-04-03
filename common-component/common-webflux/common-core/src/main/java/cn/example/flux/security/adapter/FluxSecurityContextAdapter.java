package cn.example.flux.security.adapter;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.stereotype.Component;

import cn.example.core.user.security.SecurityContextAdapter;
import reactor.core.publisher.Mono;

@Component
public class FluxSecurityContextAdapter implements SecurityContextAdapter {
    @Override
    public Mono<Long> getCurrentUserId() {
        return getLoginUser() // 1. 获取 Mono<LoginUser> 流
                .map(LoginUser::getId) // 2. 如果流中有数据，转换提取 ID
                // 3. 注意：Reactor 流中严禁返回 null。
                // 如果 LoginUser 为空，map 不执行，流会自动变成 Mono.empty()
                .switchIfEmpty(Mono.empty());
    }

    @Override
    public Mono<LoginUser> getLoginUser() {
        // 使用 .block() 阻塞式获取，适用于非主事件循环线程的调用场景
        return ReactiveSecurityContextHolder.getContext()
                .map(SecurityContext::getAuthentication)
                .filter(Authentication::isAuthenticated)
                .map(auth -> (LoginUser) auth.getPrincipal());
    }

    @Override
    public Mono<Boolean> isAuthenticated() {
        return ReactiveSecurityContextHolder.getContext()
                .map(SecurityContext::getAuthentication)
                .map(Authentication::isAuthenticated)
                .defaultIfEmpty(false);
//                .block() // 注意：block() 在 WebFlux 链路中存在阻塞风险
    }
}
