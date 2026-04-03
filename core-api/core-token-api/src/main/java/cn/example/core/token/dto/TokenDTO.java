package cn.example.core.token.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TokenDTO {
    private String accessToken;
    private Long userId;
    private LocalDateTime expireTime;
}
