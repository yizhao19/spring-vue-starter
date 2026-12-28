package io.github.yizhao19.starter.auth;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;

/**
 * 最小 HS256 JWT 实现（零额外依赖），便于理解原理；
 * 生产项目可替换为 jjwt / Spring Security OAuth2 Resource Server。
 */
@Service
public class JwtService {

    private final byte[] secret;
    private final long ttlSeconds;

    public JwtService(@Value("${app.jwt.secret}") String secret,
                      @Value("${app.jwt.ttl-hours}") long ttlHours) {
        this.secret = secret.getBytes(StandardCharsets.UTF_8);
        this.ttlSeconds = ttlHours * 3600;
    }

    public String issue(String subject) {
        return issue(subject, java.util.List.of());
    }

    /** 签发带角色的令牌，roles 写入 claims 供 RBAC 鉴权使用。 */
    public String issue(String subject, java.util.List<String> roles) {
        long exp = Instant.now().getEpochSecond() + ttlSeconds;
        String header = b64("{\"alg\":\"HS256\",\"typ\":\"JWT\"}");
        String payload = b64("{\"sub\":\"" + subject + "\",\"roles\":\""
                + String.join(",", roles) + "\",\"exp\":" + exp + "}");
        String unsigned = header + "." + payload;
        return unsigned + "." + sign(unsigned);
    }

    /** 解析令牌中的角色列表（先验签再解析，无效返回空）。 */
    public java.util.List<String> roles(String token) {
        if (verify(token) == null) {
            return java.util.List.of();
        }
        String payload = new String(Base64.getUrlDecoder().decode(token.split("\\.")[1]),
                StandardCharsets.UTF_8);
        String roles = payload.replaceAll(".*\"roles\":\"([^\"]*)\".*", "$1");
        return roles.isBlank() ? java.util.List.of() : java.util.List.of(roles.split(","));
    }

    /** 校验签名与过期时间，返回 subject；无效返回 null。 */
    public String verify(String token) {
        try {
            String[] parts = token.split("\\.");
            if (parts.length != 3 || !sign(parts[0] + "." + parts[1]).equals(parts[2])) {
                return null;
            }
            String payload = new String(Base64.getUrlDecoder().decode(parts[1]), StandardCharsets.UTF_8);
            long exp = Long.parseLong(payload.replaceAll(".*\"exp\":(\\d+).*", "$1"));
            if (Instant.now().getEpochSecond() > exp) {
                return null;
            }
            return payload.replaceAll(".*\"sub\":\"([^\"]+)\".*", "$1");
        } catch (Exception e) {
            return null;
        }
    }

    private String sign(String data) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret, "HmacSHA256"));
            return Base64.getUrlEncoder().withoutPadding()
                    .encodeToString(mac.doFinal(data.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            throw new IllegalStateException("JWT 签名失败", e);
        }
    }

    private static String b64(String json) {
        return Base64.getUrlEncoder().withoutPadding()
                .encodeToString(json.getBytes(StandardCharsets.UTF_8));
    }
}
