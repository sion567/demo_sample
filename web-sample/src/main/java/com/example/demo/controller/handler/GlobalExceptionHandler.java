package com.example.demo.controller.handler;

import com.example.demo.exception.AccessDeniedException;
import com.example.demo.exception.BusinessException;
import com.example.demo.exception.ResourceNotFoundException;
import io.micrometer.tracing.Tracer;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.time.Instant;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    private final Tracer tracer;

    public GlobalExceptionHandler(Tracer tracer) {
        this.tracer = tracer;
    }

    /**
     * 处理自定义业务异常
     */
    @ExceptionHandler(BusinessException.class)
    public Mono<ProblemDetail> handleBusinessException(BusinessException ex, WebRequest request) {
        log.warn("业务异常: {}", ex.getMessage());

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST, ex.getMessage());
        problemDetail.setTitle("业务处理失败");
        problemDetail.setType(URI.create("https://example.com/problems/business-error"));
        problemDetail.setProperty("timestamp", Instant.now());
        problemDetail.setProperty("code", ex.getCode());

        if (ex.getData() != null) {
            problemDetail.setProperty("data", ex.getData());
        }

        return Mono.just(problemDetail);
    }

    /**
     * 处理资源未找到异常
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public Mono<ProblemDetail> handleResourceNotFound(ResourceNotFoundException ex) {
        log.warn("资源未找到: {}", ex.getMessage());

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND, ex.getMessage());
        problemDetail.setTitle("请求的资源不存在");
        problemDetail.setType(URI.create("https://example.com/problems/resource-not-found"));
        problemDetail.setProperty("timestamp", Instant.now());

        return Mono.just(problemDetail);
    }

    /**
     * 处理无权限访问异常
     */
    @ExceptionHandler(AccessDeniedException.class)
    public Mono<ProblemDetail> handleAccessDenied(AccessDeniedException ex) {
        log.warn("访问被拒绝: {}", ex.getMessage());

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.FORBIDDEN, ex.getMessage());
        problemDetail.setTitle("访问权限不足");
        problemDetail.setType(URI.create("https://example.com/problems/access-denied"));
        problemDetail.setProperty("timestamp", Instant.now());

        return Mono.just(problemDetail);
    }

    /**
     * 处理JWT异常
     */
    @ExceptionHandler(RuntimeException.class)
    public Mono<ProblemDetail> handleJwtException(RuntimeException ex, HttpServletRequest request) {
        if (ex.getMessage().contains("Token")) {
            log.warn("JWT异常: {}", ex.getMessage());

            ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                    HttpStatus.UNAUTHORIZED, "身份验证失败: " + ex.getMessage());
            problemDetail.setTitle("身份验证错误");
            problemDetail.setType(URI.create("https://example.com/problems/auth-error"));
            problemDetail.setProperty("timestamp", Instant.now());

            return Mono.just(problemDetail);
        }
        return handleGenericException(ex, request);
    }

    /**
     * 处理通用异常
     */
    @ExceptionHandler(Exception.class)
    public Mono<ProblemDetail> handleGenericException(Exception ex, HttpServletRequest request) {
        log.error("系统异常: URI={}, 异常={}", request.getRequestURI(), ex.getMessage(), ex);

        String traceId = (tracer.currentSpan() != null)
                ? tracer.currentSpan().context().traceId()
                : "N/A";

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR, "系统内部错误，请联系管理员");
        problemDetail.setTitle("系统错误");
        problemDetail.setType(URI.create("https://example.com/problems/system-error"));
        problemDetail.setProperty("traceId", traceId);
        problemDetail.setProperty("timestamp", Instant.now());
        problemDetail.setProperty("path", request.getRequestURI());

        return Mono.just(problemDetail);
    }
}
