package com.aula.redis_app.services;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class RateLimiterService {
    private final StringRedisTemplate redisTemplate;

    private static final int MAX_REQUESTS = 100;
    private static final Duration WINDOW = Duration.ofSeconds(60);


    public RateLimiterService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public boolean isAllowed(String key){
        String redisKey = "rate:"+key;
        Long count = redisTemplate.opsForValue().increment(redisKey);

        if(count == 1){
            redisTemplate.expire(redisKey, WINDOW);
        }

        return count <= MAX_REQUESTS;
    }


}
