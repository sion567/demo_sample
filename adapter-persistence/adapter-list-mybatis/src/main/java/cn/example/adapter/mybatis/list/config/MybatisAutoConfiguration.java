package cn.example.adapter.mybatis.list.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("cn.example.adapter.mybatis.list") // 只扫本模块
public class MybatisAutoConfiguration {
}
