package cn.example.security.starter.mvc.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.security.autoconfigure.SecurityProperties;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(SecurityProperties.class) // 激活属性读取
@ComponentScan("cn.example.security.starter.mvc") // 扫描本模块的 Filter, Handler, Utils
public class SecurityAutoConfiguration {
    // 这里可以定义一些通用的 Bean，或者保持为空，只靠上面的注解驱动
}
