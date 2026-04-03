package cn.example.adapter.mybatis.user.provider;

import java.util.HashSet;
import java.util.Set;

import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.stereotype.Service;

import cn.example.adapter.mybatis.user.converter.UserConverter;
import cn.example.adapter.mybatis.user.mapper.UserMapper;
import cn.example.core.user.provider.UserProvider;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@ConditionalOnClass(name = "org.apache.ibatis.session.SqlSession")
public class MybatisUserProvider implements UserProvider {

    private final UserMapper userMapper;
    private final UserConverter converter;

    @Override
    public LoginUser loadUser(String username) {
        // 1. 使用 map 链式处理，避免 if(isPresent) 的啰嗦写法
        return userMapper.selectByUsername(username)
                .map(u -> converter.toLoginUser(u))
                .orElse(null); // 或者根据你的业务抛出 UsernameNotFoundException
    }

    private Set<String> getUserPermissions(Long userId) {
        // TODO: 实际应从数据库查询，这里先返回空集避免 NullPointerException
        return new HashSet<>();
    }
}
