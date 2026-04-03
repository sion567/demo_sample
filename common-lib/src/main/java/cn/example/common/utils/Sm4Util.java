package cn.example.common.utils;

import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.SM4Engine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.modes.CBCModeCipher;
import org.bouncycastle.crypto.paddings.PKCS7Padding;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.nio.charset.StandardCharsets;
import java.security.Security;
import java.util.Base64;

public class Sm4Util {
    static {
        Security.addProvider(new BouncyCastleProvider());
    }

    /**
     * SM4-CBC 加密
     * @param plainText 明文
     * @param key 16位密钥字节
     * @param iv 16位初始向量字节
     * @return Base64编码的密文
     */
    public static String encrypt(byte[] plainText, byte[] key, byte[] iv) throws InvalidCipherTextException {
        // 使用工厂类 DefaultModeCipher 创建 CBC 模式实例 (解决接口没有方法的问题)
        CBCModeCipher cbcMode = CBCBlockCipher.newInstance(new SM4Engine());

        // 包装填充模式 (PKCS7 是国密常用的填充方式)
        PaddedBufferedBlockCipher cipher = new PaddedBufferedBlockCipher(cbcMode, new PKCS7Padding());

        // 初始化参数 (true 表示加密)
        ParametersWithIV params = new ParametersWithIV(new KeyParameter(key), iv);
        cipher.init(true, params);

        // 执行加密计算
        byte[] out = new byte[cipher.getOutputSize(plainText.length)];
        int len = cipher.processBytes(plainText, 0, plainText.length, out, 0);
        len += cipher.doFinal(out, len);

        // 返回 Base64 字符串方便存储在 yml 中
        byte[] result = new byte[len];
        System.arraycopy(out, 0, result, 0, len);
        return Base64.getEncoder().encodeToString(result);
    }


    /**
     * SM4 CBC 解密
     * @param cipherText 密文
     * @param key 16位密钥字节
     * @param iv 16位偏移量字节
     */
    public static String decrypt(byte[] cipherText, byte[] key, byte[] iv) throws InvalidCipherTextException {
        CBCModeCipher cbcCipher = CBCBlockCipher.newInstance(new SM4Engine());
        PaddedBufferedBlockCipher paddedCipher = new PaddedBufferedBlockCipher(cbcCipher, new PKCS7Padding());

        // 初始化
        ParametersWithIV params = new ParametersWithIV(new KeyParameter(key), iv);
        paddedCipher.init(false, params); // false 表示解密

        // 执行解密
        byte[] output = new byte[paddedCipher.getOutputSize(cipherText.length)];
        int len = paddedCipher.processBytes(cipherText, 0, cipherText.length, output, 0);
        len += paddedCipher.doFinal(output, len);

        // 截取实际长度
        byte[] result = new byte[len];
        System.arraycopy(output, 0, result, 0, result.length);
        return new String(result, StandardCharsets.UTF_8);
    }
}
