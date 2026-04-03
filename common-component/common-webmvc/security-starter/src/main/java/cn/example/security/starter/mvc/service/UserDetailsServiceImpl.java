package cn.example.security.starter.mvc.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import cn.example.logic.service.auth.service.AuthService;
import cn.example.security.adapter.SecurityUserAdapter;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final AuthService authService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        LoginUser loginUser = authService.loadUser(username);

        if (loginUser == null) {
            throw new UsernameNotFoundException("用戶不存在");
        }

        return new SecurityUserAdapter(loginUser);
    }
}
