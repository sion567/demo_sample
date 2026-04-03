package cn.example.security.starter.mvc.adapter;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import cn.example.core.user.security.SecurityContextAdapter;
import reactor.core.publisher.Mono;

@Component
public class MvcSecurityContextAdapter implements SecurityContextAdapter {

    @Override
    public Mono<Long> getCurrentUserId() {
        // 1. 调用返回 Mono 的方法
        return getLoginUser()
                // 2. 使用 map 进行转换，而不是 block 取值
                .map(LoginUser::getId)
                // 3. 如果找不到用户，可以返回空 Mono 或默认值
                .switchIfEmpty(Mono.empty());
    }

    @Override
    public Mono<LoginUser> getLoginUser() {
        // 1. 获取当前认证信息
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        // 2. 包装并转换：如果 auth 为空，返回 Mono.empty()
        return Mono.justOrEmpty(auth)
                .filter(a -> a.isAuthenticated() && !(a instanceof AnonymousAuthenticationToken))
                .map(Authentication::getPrincipal)
                // 3. 安全强转
                .filter(principal -> principal instanceof SecurityUserAdapter)
                .map(principal -> ((SecurityUserAdapter) principal).getLoginUser());
    }

    @Override
    public Mono<Boolean> isAuthenticated() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        // 判断逻辑
        boolean authenticated = auth != null
                && auth.isAuthenticated()
                && !(auth instanceof AnonymousAuthenticationToken);
        // 包装成 Mono 返回
        return Mono.just(authenticated);
    }
}
