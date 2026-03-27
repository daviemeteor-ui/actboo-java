package com.actboo.common.utils;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

public class JwtUtil {
    private static final long ACCESS_TTL  = 86400_000L;   // 1 day
    private static final long REFRESH_TTL = 604800_000L;  // 7 days

    public static String generate(String secret, Long userId, String username,
                                   String userType, boolean refresh) {
        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        return Jwts.builder()
            .claim("userId",   userId)
            .claim("username", username)
            .claim("userType", userType)
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + (refresh ? REFRESH_TTL : ACCESS_TTL)))
            .signWith(key)
            .compact();
    }

    public static Claims parse(String secret, String token) {
        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        return Jwts.parser().verifyWith(key).build()
                   .parseSignedClaims(token).getPayload();
    }

    public static boolean isExpired(Claims claims) {
        return claims.getExpiration().before(new Date());
    }
}
