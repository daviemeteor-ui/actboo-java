package com.actboo.gateway.filter;

import com.actboo.common.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import java.nio.charset.StandardCharsets;

@Component
public class AuthGlobalFilter implements GlobalFilter, Ordered {

    private static final Logger log = LoggerFactory.getLogger(AuthGlobalFilter.class);
    private static final String BLACKLIST_PREFIX = "actboo:token:blacklist:";

    private final StringRedisTemplate redis;

    @Value("${actboo.jwt.secret}")
    private String secret;

    @Value("${actboo.gateway.white-list}")
    private String whiteListStr;

    public AuthGlobalFilter(StringRedisTemplate redis) { this.redis = redis; }

    private boolean isWhiteListed(String path) {
        for (String w : whiteListStr.split(",")) {
            if (path.startsWith(w.trim())) return true;
        }
        return false;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getPath().value();
        if (isWhiteListed(path)) return chain.filter(exchange);

        String auth  = exchange.getRequest().getHeaders().getFirst("Authorization");
        String token = (auth != null && auth.startsWith("Bearer ")) ? auth.substring(7) : null;
        if (token == null) return reject(exchange, 401, "请先登录");
        if (Boolean.TRUE.equals(redis.hasKey(BLACKLIST_PREFIX + token))) return reject(exchange, 401, "token已失效");

        try {
            Claims claims = JwtUtil.parse(secret, token);
            ServerHttpRequest mutatedReq = exchange.getRequest().mutate()
                .header("X-User-Id",   claims.get("userId",   Long.class).toString())
                .header("X-User-Type", claims.get("userType", String.class))
                .header("X-Username",  claims.get("username", String.class))
                .build();
            return chain.filter(exchange.mutate().request(mutatedReq).build());
        } catch (Exception e) {
            log.warn("Gateway auth error: {}", e.getMessage());
            return reject(exchange, 401, "token无效或已过期");
        }
    }

    private Mono<Void> reject(ServerWebExchange exchange, int status, String msg) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(HttpStatus.valueOf(status));
        response.getHeaders().add("Content-Type", "application/json;charset=UTF-8");
        String body = String.format("{\"code\":%d,\"msg\":\"%s\",\"data\":null}", status, msg);
        DataBuffer buf = response.bufferFactory().wrap(body.getBytes(StandardCharsets.UTF_8));
        return response.writeWith(Mono.just(buf));
    }

    @Override public int getOrder() { return -100; }
}
