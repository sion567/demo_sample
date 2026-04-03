package cn.example.security.starter.flux.filter;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.token.TokenService;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;

import cn.example.flux.security.adapter.SecurityUserAdapter;
import reactor.core.publisher.Mono;

@Component
public class JwtAuthenticationFilter implements WebFilter {

    private final TokenService tokenProvider;

    public JwtAuthenticationFilter(TokenProvider tokenProvider) {
        this.tokenProvider = tokenProvider;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        // 1. 从 Header 获取 Token
        String token = resolveToken(exchange);

        // 2. 如果 Token 存在且合法
        if (StringUtils.hasText(token) && tokenProvider.validateToken(token)) {
            // 3. 解析出 LoginUser 对象（包含权限信息）
            cn.example.core.auth.dto.LoginUser loginUser = tokenProvider.getLoginUser(token);

            // 4. 构建 Spring Security 的 Authentication 对象
            // 这里的 SecurityUserAdapter 是你之前实现的 UserDetails 适配器
            SecurityUserAdapter principal = new SecurityUserAdapter(loginUser);
            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(principal, null, principal.getAuthorities());

            // 5. 关键：将认证信息存入 Reactive 上下文，并继续过滤链
            return chain.filter(exchange)
                    .contextWrite(ReactiveSecurityContextHolder.withAuthentication(authentication));
        }

        // 6. 没有 Token 或无效，直接走后续逻辑（SecurityConfig 会拦截未授权请求）
        return chain.filter(exchange);
    }

    private String resolveToken(ServerWebExchange exchange) {
        String bearerToken = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
}