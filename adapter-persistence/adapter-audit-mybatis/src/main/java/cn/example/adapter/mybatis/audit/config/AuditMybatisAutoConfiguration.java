package cn.example.adapter.mybatis.audit.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("cn.example.adapter.mybatis.audit")
@MapperScan("cn.example.adapter.mybatis.audit.mapper") // 自动扫描该模块下的 Mapper
public class AuditMybatisAutoConfiguration {
}