package com.example.demo.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

@Service
public class DashboardService {
    // 响应式广播器：允许多个 WebSocket 订阅同一个流
    private final Sinks.Many<String> sink = Sinks.many().multicast().directBestEffort();

    // 模拟每 2 秒采集一次数据（如 CPU、业务量）
    @Scheduled(fixedRate = 2000)
    public void collectData() {
        String data = "{\"value\": " + Math.random() + "}";
        sink.tryEmitNext(data);
    }

    public Flux<String> getDashboardStream() {
        return sink.asFlux();
    }
}

