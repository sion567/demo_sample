package cn.example.adapter.mybatis.list.provider;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import cn.example.adapter.mybatis.list.mapper.BlackWhiteListMapper;
import cn.example.core.list.provider.BlackWhiteListProvider;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BlackWhiteListProviderImpl implements BlackWhiteListProvider {

    private final BlackWhiteListMapper mapper;

    @Override
    public List<String> selectEnabledValues(String type, Integer value) {
        return mapper.selectEnabledValues(type, value);
    }

    @Override
    public void add(String type, Integer value, LocalDateTime expireTime) {

    }

    @Override
    public void remove(String type) {

    }
}
