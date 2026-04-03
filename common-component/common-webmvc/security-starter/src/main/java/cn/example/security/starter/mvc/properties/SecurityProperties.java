package cn.example.security.starter.mvc.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import java.util.List;

@Data
@ConfigurationProperties(prefix = "app.security") // 对应 yml 中的 app.security 前缀
public class SecurityProperties {

    /**
     * 安全模式：jwt 或 session
     */
    private String type = "jwt";

    /**
     * JWT 相关配置
     */
    private Jwt jwt = new Jwt();

    /**
     * 忽略鉴权的白名单路径
     */
    private List<String> ignoreUrls;

    @Data
    public static class Jwt {
        private String secret = "default-secret-key-123456";
        private Long expireTime = 3600L; // 默认 1 小时
        private String header = "Authorization";
    }
}