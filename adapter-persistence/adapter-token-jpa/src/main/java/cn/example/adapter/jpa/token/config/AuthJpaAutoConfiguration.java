package cn.example.adapter.jpa.token.config;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "cn.example.adapter.jpa.token.repository") // 精确到本模块
@EntityScan(basePackages = "cn.example.adapter.jpa.token.entity") // 精确到本模块
public class AuthJpaAutoConfiguration {
    // ...
}