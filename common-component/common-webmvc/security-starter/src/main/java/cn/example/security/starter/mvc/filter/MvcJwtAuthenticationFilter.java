package cn.example.security.starter.mvc.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class MvcJwtAuthenticationFilter extends OncePerRequestFilter {

    private final TokenProvider tokenProvider; // 你的 Token 校验接口

    public MvcJwtAuthenticationFilter(TokenProvider tokenProvider) {
        this.tokenProvider = tokenProvider;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        // 1. 从 Header 解析 Token
        String token = resolveToken(request);

        // 2. 校验 Token 合法性
        if (StringUtils.hasText(token) && tokenProvider.validateToken(token)) {
            // 3. 解析出 LoginUser（从 JWT 或 Redis）
            cn.example.core.auth.dto.LoginUser loginUser = tokenProvider.getLoginUser(token);

            // 4. 构建适配器（之前实现的 UserDetails）
            cn.example.security.adapter.SecurityUserAdapter principal = new cn.example.security.adapter.SecurityUserAdapter(loginUser);

            // 5. 创建 Authentication 对象
            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(principal, null, principal.getAuthorities());

            // 绑定请求详情（如 IP, SessionID 等）
            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

            // 6. 关键：存入 SecurityContextHolder (基于 ThreadLocal)
            // 这样后续在同一个线程内的所有逻辑（Controller, Service）都能直接获取
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }

        // 7. 继续执行过滤器链
        filterChain.doFilter(request, response);
    }

    private String resolveToken(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
}
