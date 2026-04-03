package cn.example.common.exception;

import lombok.Getter;

public class BusinessException extends RuntimeException {
    @Getter
    private int code;
    @Getter
    private Object data;

    public BusinessException(String message) {
        super(message);
        this.code = 0;
    }

    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    public BusinessException(int code, String message, Object data) {
        super(message);
        this.code = code;
        this.data = data;
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
        this.code = 0;
    }

}
