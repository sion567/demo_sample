package cn.example.adapter.jpa.token.provider;

import cn.example.core.token.dto.TokenDTO;
import cn.example.core.token.provider.TokenProvider;

public class TokenProviderImpl implements TokenProvider {

    @Override
    public void storeToken(TokenDTO token) {

    }

    @Override
    public TokenDTO findByAccessToken(String token) {
        return null;
    }

    @Override
    public void deleteByUserId(Long userId) {

    }
}
