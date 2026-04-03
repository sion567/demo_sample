package com.example.demo.controller.filter;

import com.example.demo.utils.IpUtils;
import com.example.demo.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import org.springframework.web.servlet.HandlerExceptionResolver;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Component
@Slf4j
public class JwtTokenAuthenticationFilter implements WebFilter {

    private final JwtUtils jwtUtils;
    private final ReactiveUserDetailsService userDetailsService;
    private final TokenMapper tokenMapper;
    private final HandlerExceptionResolver resolver;
    private static final String TOKEN_PREFIX = "Bearer ";
    private static final String HEADER_STRING = "Authorization";

    public JwtTokenAuthenticationFilter(
            JwtUtils jwtUtils,
            ReactiveUserDetailsService userDetailsService,
            TokenMapper tokenMapper,
            @Qualifier("handlerExceptionResolver") HandlerExceptionResolver resolver
    ) {
        this.jwtUtils = jwtUtils;
        this.userDetailsService = userDetailsService;
        this.tokenMapper = tokenMapper;
        this.resolver = resolver;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        String path = exchange.getRequest().getURI().getPath();
        if (path.startsWith("/api/auth") || path.startsWith("/api/dashboard") || path.startsWith("/ws/dashboard")) {
            return chain.filter(exchange);
        }

        String token = resolveToken(exchange.getRequest());
        String username = jwtUtils.extractUsername(token);
        return ReactiveSecurityContextHolder.getContext()
                .map(SecurityContext::getAuthentication)
                .flatMap(auth -> chain.filter(exchange)) // 如果已有认证，直接跳过
                .switchIfEmpty(Mono.defer(() -> {
                    if (username == null) return chain.filter(exchange);

                    // 3. 将同步查询包装到弹性线程池，防止阻塞 Netty
                    return Mono.fromCallable(() -> tokenMapper.findByToken(token))
                            .subscribeOn(Schedulers.boundedElastic())
                            .flatMap(tokenOpt -> {
                                boolean isTokenValid = tokenOpt.map(t -> !t.isExpired() && !t.isRevoked()).orElse(false);
                                if (!isTokenValid) return chain.filter(exchange);

                                // 4. 加载用户并校验
                                return userDetailsService.findByUsername(username)
                                        .flatMap(userDetails -> {
                                            if (jwtUtils.isTokenValid(token, userDetails)) {
                                                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                                                        userDetails, null, userDetails.getAuthorities()
                                                );
                                                // 设置 IP (注意：IpUtils 需适配 ServerHttpRequest)
                                                authToken.setDetails(exchange.getRequest().getRemoteAddress());

                                                // 5. 写入响应式上下文
                                                return chain.filter(exchange)
                                                        .contextWrite(ReactiveSecurityContextHolder.withAuthentication(authToken));
                                            }
                                            return chain.filter(exchange);
                                        });
                            });
                }));
    }

    private String resolveToken(ServerHttpRequest request) {
        String bearerToken = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith(TOKEN_PREFIX)) {
            return bearerToken.substring(7);
        }
        return null;
    }
}
