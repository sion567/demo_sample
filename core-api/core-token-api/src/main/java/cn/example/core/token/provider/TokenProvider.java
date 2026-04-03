package cn.example.core.token.provider;


import cn.example.core.auth.dto.LoginUser;
import cn.example.core.token.dto.TokenDTO;
import reactor.core.publisher.Mono;

public interface TokenProvider {
    /**
     * 1. 登录时用：创建并存储 Token，返回 DTO（包含字符串、过期时间等）
     */
    Mono<TokenDTO> createToken(LoginUser loginUser);

    /**
     * 2. 拦截器用：根据 Token 字符串还原用户信息
     */
    Mono<LoginUser> getLoginUser(String accessToken);

    /**
     * 3. 业务用：根据用户 ID 强制下线（踢人）
     */
    Mono<Void> deleteByUserId(Long userId);

    /**
     * 4. 登出用：根据当前 Token 删除
     */
    Mono<Void> removeToken(String accessToken);
}
