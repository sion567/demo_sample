package cn.example.common.env;

import org.bouncycastle.crypto.InvalidCipherTextException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.EnvironmentPostProcessor;
import org.springframework.boot.env.OriginTrackedMapPropertySource;
import org.springframework.core.env.*;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import cn.example.common.Constants;
import cn.example.common.config.Sm4Config;
import cn.example.common.utils.Sm4Util;

public class Sm4DecryptProcessor implements EnvironmentPostProcessor {

    private static final String SOURCE_NAME = "decryptedProps";

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment env, SpringApplication app) {
        decryptAllMatchingProperties(env);
    }

    private void decryptAllMatchingProperties(ConfigurableEnvironment env) {
        Map<String, Object> decryptedProps = new HashMap<>();

        MutablePropertySources sources = env.getPropertySources();

        sources.stream()
                .filter(source -> source instanceof EnumerablePropertySource)
                .map(source -> (EnumerablePropertySource<?>) source)
                .forEach(source -> {
                    for (String name : source.getPropertyNames()) {
                        // 如果已经被处理过（高优先级已解密），则跳过
                        if (decryptedProps.containsKey(name)) continue;

                        Object value = source.getProperty(name);
                        if (value instanceof String strValue && strValue.startsWith(Constants.PASSWORD_PREFIX)) {
                            String cipherText = strValue.substring(Constants.PASSWORD_PREFIX.length());
                            decryptedProps.put(name, decrypt(name, cipherText, env));
                        }
                    }
                });
        if (!decryptedProps.isEmpty()) {
            sources.addFirst(new OriginTrackedMapPropertySource(SOURCE_NAME, decryptedProps));
        }
    }

    private String decrypt(String propertyName, String cipherText, ConfigurableEnvironment env) {
        byte[] key = Sm4Config.getRawKey(env).getBytes(StandardCharsets.UTF_8);
        byte[] iv = Sm4Config.getRawIv(env).getBytes(StandardCharsets.UTF_8);
        byte[] cipherBytes = Base64.getDecoder().decode(cipherText);

        try {
            return Sm4Util.decrypt(cipherBytes, key, iv);
        } catch (InvalidCipherTextException e) {
            throw new IllegalStateException("配置项 [" + propertyName + "] SM4解密失败，请检查秘钥或密文是否正确!", e);
        }
    }
}
