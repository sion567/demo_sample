package cn.example.logic.service.audit.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

@Configuration
@EnableAsync // 关键：在这里开启异步支持，确保 record 方法的 @Async 生效
@ComponentScan("cn.example.logic.service.audit") // 扫描本模块的 Service
public class AuditServiceAutoConfiguration {
    // 可以在这里配置审计专用的线程池 Bean
}