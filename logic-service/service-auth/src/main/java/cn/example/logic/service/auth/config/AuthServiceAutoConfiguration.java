package cn.example.logic.service.auth.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("cn.example.logic.service.auth") // 扫描本模块的 Service
public class AuthServiceAutoConfiguration {
}
