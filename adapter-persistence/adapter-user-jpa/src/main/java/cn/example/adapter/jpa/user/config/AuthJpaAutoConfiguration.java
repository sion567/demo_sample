package cn.example.adapter.jpa.user.config;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "cn.example.adapter.jpa.user.repository") // 精确到本模块
@EntityScan(basePackages = "cn.example.adapter.jpa.user.entity") // 精确到本模块
public class AuthJpaAutoConfiguration {
    // ...
}
