package cn.example.security.starter.mvc.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import cn.example.security.starter.mvc.filter.MvcJwtAuthenticationFilter;


@Configuration
@ConditionalOnProperty(name = "app.security.type", havingValue = "jwt")
public class JwtSecurityConfig {
    @Bean
    public SecurityFilterChain jwtFilterChain(HttpSecurity http) {
        return http
                .csrf(csrf -> csrf.disable()) // JWT 通常不需要 CSRF
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // 无状态
                .addFilterBefore(new MvcJwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class)
                .build();
    }
}
