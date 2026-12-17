package com.shubham.razorpay.common.ratelimit;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
@ConditionalOnProperty(name = "app.rate-limit.method", havingValue = "fixed")
public class FixedWindowRateLimiter implements  RateLimiter{

    private final StringRedisTemplate stringRedisTemplate;

    @Override
    public RateLimitResult check(String key, int maxRequestAllowed, long windowSeconds) {
        // Implementation for fixed window rate limiting

        String redisKey = "ratelimit:fixed:"+ key;
        Long count = stringRedisTemplate.opsForValue().increment(redisKey);

        if(count == null) return RateLimitResult.allowed(maxRequestAllowed);

        if(count == 1){
            stringRedisTemplate.expire(redisKey, Duration.ofSeconds(windowSeconds));
        }

        if(count > maxRequestAllowed) {
            Long ttl = stringRedisTemplate.getExpire(redisKey, TimeUnit.SECONDS);

            int retryAfter = (ttl != null & ttl > 0) ? ttl.intValue(): (int) windowSeconds;
            return RateLimitResult.denied(retryAfter);
        }

        return RateLimitResult.allowed((int)(maxRequestAllowed-count));
    }
}
