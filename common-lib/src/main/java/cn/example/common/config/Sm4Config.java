package cn.example.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "sm4")
public class Sm4Config {

    private static final String DEFAULT_KEY = "1234567890abcdef";
    private static final String DEFAULT_IV  = "fedcba0987654321";

    /**
     * 16位密钥 (默认值)
     */
    private String key = DEFAULT_KEY;
    /**
     * 16位初始向量 (默认值)
     */
    private String iv = DEFAULT_IV;


    /**
     * 静态方法：专供 EnvironmentPostProcessor 使用
     * Spring 的 Environment 会自动按照优先级读取：
     * 1. 命令行参数 (如 --sm4.key=...)  <-- 优先级最高
     * 2. 操作系统环境变量
     * 3. application.yml
     */
    public static String getRawKey(Environment env) {
        return env.getProperty("sm4.key", DEFAULT_KEY);
    }

    public static String getRawIv(Environment env) {
        return env.getProperty("sm4.iv", DEFAULT_IV);
    }
}