package cn.example.security.starter.mvc.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@ConditionalOnProperty(name = "app.security.type", havingValue = "session", matchIfMissing = true)
public class SessionSecurityConfig {
    @Bean
    public SecurityFilterChain sessionFilterChain(HttpSecurity http) {
        return http
                .formLogin(Customizer.withDefaults()) // 开启传统表单登录
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)) // 有状态
                .build();
    }
}
