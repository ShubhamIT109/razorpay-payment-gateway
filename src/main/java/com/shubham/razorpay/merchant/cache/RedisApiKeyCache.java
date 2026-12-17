package com.shubham.razorpay.merchant.cache;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.time.Duration;
import java.util.Optional;


@Component
@RequiredArgsConstructor
@Slf4j
public class RedisApiKeyCache implements  ApiKeyCache{

    private static final String PREFIX = "apikey:";
    private static final Duration TTL = Duration.ofMinutes(5);

    private final StringRedisTemplate stringRedisTemplate;
    private final ObjectMapper objectMapper;

    @Override
    public Optional<ApiKeyCacheEntry> get(String keyId) {
        try{
            String json = stringRedisTemplate.opsForValue().get(PREFIX + keyId);

            if(json == null){
                return Optional.empty();
            }
            return  Optional.of(objectMapper.readValue(json, ApiKeyCacheEntry.class));
        }
        catch (Exception e){
            log.error("Error occurred while fetching API key from cache, keyId: {}", keyId, e);
            return Optional.empty();
        }
    }

    @Override
    public void put(String keyId, ApiKeyCacheEntry entry) {
        try{
            stringRedisTemplate.opsForValue().set(PREFIX + keyId, objectMapper.writeValueAsString(entry),TTL);
        }catch (Exception e){
            log.error("Apikey cache put failed for keyId: {}", keyId);
        }

    }


    @Override
    public void evict(String keyId) {
        stringRedisTemplate.delete(PREFIX + keyId);

    }
}
