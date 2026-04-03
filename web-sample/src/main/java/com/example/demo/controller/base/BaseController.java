package com.example.demo.controller.base;

import com.example.demo.dto.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.concurrent.Callable;

@Slf4j
public abstract class BaseController {

    // 统一的异步包装工具：处理同步业务逻辑
    protected <T> Mono<ResponseEntity<ApiResponse<T>>> async(Callable<T> businessLogic) {
        return Mono.fromCallable(businessLogic)
                .subscribeOn(Schedulers.boundedElastic()) // 核心：隔离阻塞
                .map(ApiResponse::success)
                .map(ResponseEntity::ok)
                .onErrorResume(e -> {
                    log.error("业务异常: ", e);
                    return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                            .body(ApiResponse.error(500, e.getMessage())));
                });
    }
}
