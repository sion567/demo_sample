package com.example.demo.config;

import com.example.demo.controller.handler.DashboardWebSocketHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.HandlerMapping;
import org.springframework.web.reactive.handler.SimpleUrlHandlerMapping;
import org.springframework.web.reactive.socket.server.support.WebSocketHandlerAdapter;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class WebSocketConfig {

    @Bean
    public HandlerMapping webSocketHandlerMapping(DashboardWebSocketHandler handler) {
        Map<String, Object> map = new HashMap<>();
        // 定义大屏连接的端点地址
        map.put("/ws/dashboard", handler);

        SimpleUrlHandlerMapping handlerMapping = new SimpleUrlHandlerMapping();
        handlerMapping.setOrder(1); // 优先级
        handlerMapping.setUrlMap(map);
        return handlerMapping;
    }

    // 必须注入这个适配器，WebFlux 才能运行 WebSocketHandler
    @Bean
    public WebSocketHandlerAdapter handlerAdapter() {
        return new WebSocketHandlerAdapter();
    }
}