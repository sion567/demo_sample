package com.example.demo.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.common.model.Token;
import com.example.core.token.provider.TokenProvider;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TokenService {
    private final TokenProvider provider; // 注入接口

    public boolean validate(String token) {
        Token model = tokenProvider.findByAccessToken(token);
        if (model == null || model.getExpireTime().isBefore(LocalDateTime.now())) {
            return false;
        }
        return true;
    }
}
