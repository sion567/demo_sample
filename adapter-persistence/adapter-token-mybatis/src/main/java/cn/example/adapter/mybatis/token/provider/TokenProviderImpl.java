package cn.example.adapter.mybatis.token.provider;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import cn.example.adapter.mybatis.token.converter.TokenConverter;
import cn.example.adapter.mybatis.token.entity.TokenEntity;
import cn.example.adapter.mybatis.token.mapper.TokenMapper;
import cn.example.core.token.dto.TokenDTO;
import cn.example.core.token.provider.TokenProvider;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TokenProviderImpl implements TokenProvider {
    private final TokenMapper tokenMapper;
    private final TokenConverter tokenConverter;

    @Override
    public void storeToken(TokenDTO token) {
        TokenEntity entity = new TokenEntity();
        BeanUtils.copyProperties(token, entity);
        tokenMapper.insert(entity);
    }

    @Override
    public TokenDTO findByAccessToken(String token) {
        return tokenMapper.findByToken(token)
                .filter(entity -> !entity.isRevoked() && !entity.isExpired())
                .map(tokenConverter::toDto)
                .orElse(null);
    }

    @Override
    public void deleteByUserId(Long userId) {
        tokenMapper.delete(new LambdaQueryWrapper<TokenEntity>().eq(TokenEntity::getUserId, userId));
    }
}
