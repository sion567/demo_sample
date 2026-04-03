package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example.demo")
@MapperScan(basePackages = {"com.newproject.mapper", "com.yourname.core.dao.mybatis"})

@EnableJpaRepositories(basePackages = {"com.newproject.dao", "com.yourname.core.dao.jpa"}) // 扫描旧的 JPA Repo
@EntityScan(basePackages = {"com.newproject.entity", "com.yourname.core.entity.jpa"})
public class WebApiApp {

    public static void main(String[] args) {
        SpringApplication.run(WebApiApp.class, args);
    }

}
