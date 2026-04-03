package cn.example.logic.service.auth.service;

import cn.example.core.user.provider.UserProvider;
import cn.example.core.user.security.SecurityContextAdapter;
import lombok.RequiredArgsConstructor;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserProvider provider;
    // 使用 @Autowired(required = false) 或 ObjectProvider
    // 如果项目中引入了 security-starter-mvc，Spring 就会把 Mvc 版的实现塞进来
    @Autowired(required = false)
    private SecurityContextAdapter securityContextAdapter;

    public LoginUser loadUser(String username) {
        return provider.loadUser(username);
    }
}
