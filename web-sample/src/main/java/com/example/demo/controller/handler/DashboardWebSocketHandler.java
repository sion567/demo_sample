package com.example.demo.controller.handler;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.socket.WebSocketHandler;
import org.springframework.web.reactive.socket.WebSocketMessage;
import org.springframework.web.reactive.socket.WebSocketSession;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Component
public class DashboardWebSocketHandler implements WebSocketHandler {

    @Override
    public Mono<Void> handle(WebSocketSession session) {
        // 1. 处理从大屏前端发来的消息（如订阅指令）
        Mono<Void> receive = session.receive()
                .doOnNext(message -> System.out.println("收到大屏指令: " + message.getPayloadAsText()))
                .then();

        // 2. 模拟：每秒向大屏推送一次实时指标数据
        // 在实际业务中，这里可以对接 Redis 的 Pub/Sub 或者消息队列
        Flux<WebSocketMessage> source = Flux.interval(Duration.ofSeconds(1))
                .map(i -> "{\"cpu\": " + (40 + i % 10) + ", \"mem\": 65, \"timestamp\": " + System.currentTimeMillis() + "}")
                .map(session::textMessage);

        // 3. 执行推送逻辑
        Mono<Void> send = session.send(source);

        // 合并接收和发送流
        return Mono.zip(receive, send).then();
    }
}