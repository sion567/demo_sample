package cn.example.common.exception;

public class AccessDeniedException extends RuntimeException {

    public AccessDeniedException(String message) {
        super(message);
    }

    public AccessDeniedException(String resource, String permission) {
        super("访问被拒绝: 无'" + permission + "'权限访问'" + resource + "'");
    }
}