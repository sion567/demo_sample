package com.example.demo.dto;

import com.example.demo.common.StatusCode;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**

 API统一响应封装类

 提供标准化的RESTful API响应格式
 */
@JsonPropertyOrder({"success", "code", "message", "data", "timestamp"})
@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
public class ApiResponse<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 5258287459548154203L;

    // 请求是否成功
    private boolean success;

    // 响应状态码
    private int code;

    // 响应消息
    private String message;

    // 响应数据
    private T data;

    // 时间戳
    private LocalDateTime timestamp;

    // 构造函数
    public ApiResponse() {
        this.timestamp = LocalDateTime.now();
    }

    public ApiResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
        this.timestamp = LocalDateTime.now();
        this.code = success ? StatusCode.SUCCESS.getCode() : StatusCode.ERROR.getCode();
    }

    public ApiResponse(boolean success, String message, T data) {
        this(success, message);
        this.data = data;
    }

    public ApiResponse(boolean success, int code, String message, T data) {
        this.success = success;
        this.code = code;
        this.message = message;
        this.data = data;
        this.timestamp = LocalDateTime.now();
    }

    // 静态工厂方法
    public static <T> ApiResponse<T> success() {
        return new ApiResponse<>(true, StatusCode.SUCCESS.getMessage());
    }

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, StatusCode.SUCCESS.getMessage(), data);
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data);
    }

    public static <T> ApiResponse<T> error() {
        return new ApiResponse<>(false, StatusCode.ERROR.getMessage());
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, message);
    }

    public static <T> ApiResponse<T> error(int code, String message) {
        return new ApiResponse<>(false, code, message, null);
    }

    public static <T> ApiResponse<T> badRequest(String message) {
        return new ApiResponse<>(false, StatusCode.BAD_REQUEST.getCode(), message, null);
    }

    public static <T> ApiResponse<T> unauthorized(String message) {
        return new ApiResponse<>(false, StatusCode.UNAUTHORIZED.getCode(), message, null);
    }

    public static <T> ApiResponse<T> forbidden(String message) {
        return new ApiResponse<>(false, StatusCode.FORBIDDEN.getCode(), message, null);
    }

    public static <T> ApiResponse<T> notFound(String message) {
        return new ApiResponse<>(false, StatusCode.NOT_FOUND.getCode(), message, null);
    }

}


