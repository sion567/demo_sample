package cn.example.common.security.strategy;

public interface AccessStrategy {
    /**
     * 统一判断逻辑
     * @param ip 访问者IP
     * @param userId 用户ID (已登录时)
     * @param path 请求路径
     * @return 是否允许访问
     */
    boolean isAllowed(String ip, Long userId, String path);
}
