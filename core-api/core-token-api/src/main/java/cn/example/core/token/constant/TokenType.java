package cn.example.core.token.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TokenType {
    OPAQUE(0, "随机字符串令牌"),
    JWT(1, "自包含加密令牌");

    private final int code;
    private final String description;
}