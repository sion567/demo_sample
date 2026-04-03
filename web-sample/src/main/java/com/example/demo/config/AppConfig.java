package com.example.demo.config;

import com.example.demo.entity.User;
import lombok.RequiredArgsConstructor;

import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
// @EnableAspectJAutoProxy 在 Spring Boot 中默认就是开启的（由 AopAutoConfiguration 自动处理）
// 只有当你需要改变默认 AOP 行为时才写这个
// @EnableAspectJAutoProxy(proxyTargetClass = true)
public class AppConfig {

}