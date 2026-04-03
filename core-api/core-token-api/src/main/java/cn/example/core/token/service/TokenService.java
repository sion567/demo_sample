package cn.example.core.token.service;

import java.time.LocalDateTime;

import cn.example.core.token.provider.TokenProvider;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TokenService {
    private final TokenProvider tokenProvider; // 注入接口

    public boolean validate(String token) {
        Token model = tokenProvider.findByAccessToken(token);
        if (model == null || model.getExpireTime().isBefore(LocalDateTime.now())) {
            return false;
        }
        return true;
    }
}
