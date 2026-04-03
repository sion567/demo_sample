package com.example.demo.controller.handler;


import io.micrometer.tracing.Tracer;
import org.springframework.boot.webflux.error.ErrorWebExceptionHandler;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.buffer.DataBufferFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import tools.jackson.databind.ObjectMapper;

/**
 * WebFlux 中的底层异常“兜底”处理器。它的核心作用是捕获那些跳过了 Controller（即 @RestControllerAdvice 无法处理）的异常。
 */
@Component
@Order(-2) // 优先级要高于 Spring 默认的错误处理器
public class GlobalErrorWebExceptionHandler implements ErrorWebExceptionHandler {

    private final Tracer tracer;
    private final ObjectMapper objectMapper;
    public GlobalErrorWebExceptionHandler(Tracer tracer, ObjectMapper objectMapper) {
        this.tracer = tracer;
        this.objectMapper = objectMapper;
    }

    @Override
    public Mono<Void> handle(ServerWebExchange exchange, Throwable ex) {
        ServerHttpResponse response = exchange.getResponse();

        String traceId = (tracer.currentSpan() != null)
                ? tracer.currentSpan().context().traceId()
                : "N/A";

        // 1. 构造标准 ProblemDetail
        ProblemDetail detail = ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
        detail.setTitle("系统执行异常");
        detail.setProperty("traceId", traceId);

        // 2. 设置响应头
        response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
        response.getHeaders().setContentType(MediaType.APPLICATION_PROBLEM_JSON);

//        return response.setComplete(); // 立即关闭响应流并发送 Header，不携带任何 Body 内容。

        // 3. 手动转为 JSON 并写入数据缓冲区
        return response.writeWith(Mono.fromCallable(() -> {
            DataBufferFactory factory = response.bufferFactory();
            byte[] bytes = objectMapper.writeValueAsBytes(detail); // 需要注入 ObjectMapper
            return factory.wrap(bytes);
        }));
    }
}