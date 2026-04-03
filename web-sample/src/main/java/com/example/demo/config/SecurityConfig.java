package com.example.demo.config;

import com.example.demo.controller.filter.JwtTokenAuthenticationFilter;
import com.example.demo.entity.Permission;
import com.example.demo.security.manager.IpAuthorizationManager;
import io.micrometer.tracing.Tracer;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.security.config.annotation.method.configuration.EnableReactiveMethodSecurity;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import tools.jackson.databind.ObjectMapper;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

import static com.example.demo.entity.Permission.LOG_READ;

@Configuration
@EnableWebFluxSecurity
@EnableReactiveMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private static final String[] WHITE_LIST_URL = {};

    private final IpAuthorizationManager ipManager;
    private final ObjectMapper objectMapper;
    private final Tracer tracer;

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http, JwtTokenAuthenticationFilter jwtFilter) {
        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                // 1. 设置授权规则
                .authorizeExchange(exchanges -> exchanges
                        // --- 大屏：基于固定 IP 直连，无需 JWT ---
                        .pathMatchers("/ws/dashboard/**", "/api/dashboard/**").access(ipManager)

                        // --- 公共接口 ---
                        .pathMatchers("/api/public/login", "/favicon.ico").permitAll()

                        // --- 管理后台：需要认证 ---
                        // 系统管理员：管理资源、系统设置
                        .pathMatchers("/api/sys/**", "/api/resource/**", "/api/admin/**").hasRole("ADMIN")
                        // 安全管理员：管理用户权限、账号、策略
                        .pathMatchers("/api/auth/**", "/api/security-policy/**", "/api/security/**").hasRole("SECURITY")
                        // 审计管理员：仅能访问日志和监控接口
                        .pathMatchers("/api/logs/**", "/api/audit/**").hasAnyAuthority(auths(LOG_READ))
                        // 公共接口
                        .pathMatchers("/api/public/**", "/favicon.ico", "/login").permitAll()

                        .anyExchange().authenticated()
                )
                // 2. 将 JWT 过滤器放在标准认证过滤器之前
                .addFilterAt(jwtFilter, SecurityWebFiltersOrder.AUTHENTICATION)
                .logout(logout -> logout
                        // 1. 指定注销的接口路径（前端调用此路径触发注销）
                        .logoutUrl("/api/logout")

                        // 2. 注销成功后的逻辑处理
                        .logoutSuccessHandler((exchange, authentication) -> {
                            // 对于 JWT 项目，通常不需要重定向到登录页，而是返回一个 JSON
                            ServerHttpResponse response = exchange.getExchange().getResponse();
                            response.setStatusCode(HttpStatus.OK);
                            response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
                            DataBuffer buffer = response.bufferFactory()
                                    .wrap("{\"code\":200, \"msg\":\"注销成功\"}".getBytes(StandardCharsets.UTF_8));
                            return response.writeWith(Mono.just(buffer));
                        })

                        // 3. 自定义清理逻辑（如清理自定义的 Cookie）
                        .logoutHandler((exchange, authentication) -> {
                            // 如果你有存 Cookie，可以在这里执行清理
                            return Mono.empty();
                        })
                )
//                .exceptionHandling(spec -> spec
//                        // 处理未登录（401）
//                        .authenticationEntryPoint((exchange, e) -> Mono.fromRunnable(() -> exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED)))
//                        // 处理权限不足/IP被拦（403）
//                        .accessDeniedHandler((exchange, e) -> Mono.fromRunnable(() -> exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN)))
//                )
                .exceptionHandling(spec -> spec
                        .accessDeniedHandler((exchange, denied) ->
                                writeProblemDetail(exchange, HttpStatus.FORBIDDEN, "访问被拒绝", denied.getMessage()))
                        .authenticationEntryPoint((exchange, authEx) ->
                                writeProblemDetail(exchange, HttpStatus.UNAUTHORIZED, "请先登录", authEx.getMessage()))
                )
                .build();
    }


    // 在你的业务流中直接抛出
//return Mono.error(new ResponseStatusException(HttpStatus.BAD_REQUEST, "参数非法"));


    private static String[] auths(Permission... permissions) {
        return Arrays.stream(permissions)
                .map(Permission::getPermission)
                .toArray(String[]::new);
    }

    private Mono<Void> writeProblemDetail(ServerWebExchange exchange, HttpStatus status, String title, String detail) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(status);
        response.getHeaders().setContentType(MediaType.APPLICATION_PROBLEM_JSON);


        String traceId = (tracer.currentSpan() != null)
                ? tracer.currentSpan().context().traceId()
                : "N/A";

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setTitle(title);
        problem.setProperty("traceId", traceId);

        return response.writeWith(Mono.fromCallable(() -> {
            byte[] bytes = objectMapper.writeValueAsBytes(problem);
            return response.bufferFactory().wrap(bytes);
        }));
    }
}
