package cn.example.common.utils;

import cn.example.common.config.Sm4Config;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
@Slf4j
@RequiredArgsConstructor
public class JwtUtils {

    private final Sm4Config sm4Config;

    @Value("${application.security.jwt.secret-key:long1234long1234long1234long1234}")
    private String secretKey;
    @Value("${application.security.jwt.expiration:86400000}")
    private long jwtExpiration;
    @Value("${application.security.jwt.refresh-token.expiration:604800000}")
    private long refreshExpiration;
    @Value("${application.security.jwt.issuer}")
    private String issuer;
    @Value("${application.security.jwt.audience}")
    private String audience;

    /**
     * 生成JWT Token
     * @param userDetails
     * @return JWT Token
     */
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("nonce", System.nanoTime());
        return generateToken(userDetails, extraClaims);
    }

    public String generateToken(UserDetails userDetails, Map<String, Object> extraClaims) {
        return buildToken(userDetails, extraClaims, jwtExpiration);
    }

    public String generateRefreshToken(UserDetails userDetails) {
        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("nonce", System.nanoTime());
        return buildToken(userDetails, extraClaims, refreshExpiration);
    }

    /**
     * 创建Token
     * @param userDetails
     * @param extraClaims
     * @param expire
     * @return JWT Token
     */
    private String buildToken(UserDetails userDetails, Map<String, Object> extraClaims, long expire) {
        Instant now = Instant.now();
        Instant expiration = now.plusSeconds(expire);
        return Jwts
                .builder()
                .claims(extraClaims)
                .subject(userDetails.getUsername())
                .issuer(issuer + "-refresh")
                .audience().add(audience).and()
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiration))
                .signWith(getSecretKey())
                .compact();
    }

    /**
     * 验证Token是否有效
     * @param token
     * @param userDetails
     * @return
     */
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

    /**
     * 从Token中提取用户名
     * @param token JWT Token
     * @return 用户名
     */
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    /**
     * 检查Token是否过期
     * @param token JWT Token
     * @return 是否过期
     */
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    /**
     * 从Token中提取过期时间
     * @param token JWT Token
     * @return 过期时间
     */
    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    /**
     * 提取所有Claims
     * @param token JWT Token
     * @return Claims对象
     */
    private Claims extractAllClaims(String token) {
        try {
            JwtParser parser = Jwts.parser().verifyWith(getSecretKey()).clockSkewSeconds(5).build();
            return parser.parseSignedClaims(token).getPayload();
        } catch (io.jsonwebtoken.security.SignatureException | MalformedJwtException | IllegalArgumentException e) {
            log.warn("令牌无效或已被篡改", e);
            // 签名错误或格式错误，统一视为非法令牌
            throw new BadCredentialsException("令牌无效或已被篡改");
        } catch (JwtException e) {
            log.warn("JWT 解析失败");
            // 3. 其他所有 JWT 相关异常
            throw new BadCredentialsException("JWT 解析失败");
        }
    }

    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }
}
