package cn.example.security.starter.flux.service;

import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import cn.example.flux.security.adapter.SecurityUserAdapter;
import cn.example.logic.service.auth.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReactiveUserDetailsServiceImpl implements ReactiveUserDetailsService {
    private final AuthService authService;

    @Override
    public Mono<UserDetails> findByUsername(String username) {
//        从数据库（如 R2DBC）或 Redis 异步获取 LoginUser
//        return authService.loadUser(username).map(loginUser -> new SecurityUserAdapter(loginUser));

        // 1. 使用 fromCallable 将阻塞调用包装起来
        return Mono.fromCallable(() -> authService.loadUser(username))
                // 2. 关键：切换到专门处理阻塞 IO 的线程池，避免卡死主线程
                .subscribeOn(Schedulers.boundedElastic())
                .map(loginUser -> new SecurityUserAdapter(loginUser));
    }
}
