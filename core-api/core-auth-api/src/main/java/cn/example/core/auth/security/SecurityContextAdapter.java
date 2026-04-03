package cn.example.core.user.security;

import reactor.core.publisher.Mono;

public interface SecurityContextAdapter {
    /** 获取当前登录人 ID */
    Mono<Long>  getCurrentUserId();

    /** 获取当前完整用户对象 */
    Mono<LoginUser> getLoginUser();

    /** 是否已登录 */
    Mono<Boolean> isAuthenticated();
}
