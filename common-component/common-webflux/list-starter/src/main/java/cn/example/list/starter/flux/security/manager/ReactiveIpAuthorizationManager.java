package cn.example.list.starter.flux.security.manager;

import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.authorization.AuthorizationResult;
import org.springframework.security.authorization.ReactiveAuthorizationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.server.authorization.AuthorizationContext;

import cn.example.flux.utils.ReactiveIpUtils;
import cn.example.logic.service.list.service.BlackWhiteListService;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;

@RequiredArgsConstructor
public class ReactiveIpAuthorizationManager implements ReactiveAuthorizationManager<AuthorizationContext> {
    private final BlackWhiteListService service;
    private static final Scheduler AUTH_SCHEDULER = Schedulers.boundedElastic();

    @Override
    public Mono<AuthorizationResult> authorize(Mono<Authentication> authentication, AuthorizationContext context) {
        ServerHttpRequest request = context.getExchange().getRequest();
        String ip = ReactiveIpUtils.getIpAddr(request);
        String path = request.getPath().value();

        return authentication
                .flatMap(userId ->           // 转换为另一个异步流
                        Mono.fromCallable(() -> service.isIpAllowed(ip)) // 3. 将阻塞逻辑包装成异步
                                .subscribeOn(AUTH_SCHEDULER)
                                .map(AuthorizationDecision::new) // 将 boolean 封装成 Security 要求的决策对象
                                .onErrorResume(ex -> Mono.just(new AuthorizationDecision(false))) // 异常保底：报错即拒绝
                )
                .cast(AuthorizationResult.class)
                .defaultIfEmpty(new AuthorizationDecision(false));
    };
}