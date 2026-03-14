package com.welwitz.demo.service;

import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.scripting.support.ResourceScriptSource;
import org.springframework.stereotype.Service;

import com.welwitz.demo.config.RateLimitConfig;

import jakarta.annotation.PostConstruct;
// import lombok.RequiredArgsConstructor;
import java.util.Collections;

@Service
// @RequiredArgsConstructor
public class RateLimiterService {

    private final StringRedisTemplate redisTemplate;
    private DefaultRedisScript<Long> script;
    private final RateLimitConfig rateLimitConfig;
    // private static final int LIMIT = 10; // Max requests
    // private static final int WINDOW_SECONDS = 60; // Per minute

    @PostConstruct
    public void init() {
        script = new DefaultRedisScript<>();
        script.setResultType(Long.class);
        script.setScriptSource(new ResourceScriptSource(new ClassPathResource("scripts/rate_limit.lua")));
    }
    public Long getRemainingLimit(String clientId, int dynamicLimit, int dynamicWindow) {
    if (!rateLimitConfig.isEnabled()) return (long) dynamicLimit;

    String limit = String.valueOf(dynamicLimit);
    String window = String.valueOf(dynamicWindow);
    
    try {
        return redisTemplate.execute(script, Collections.singletonList(clientId), limit, window);
    } catch (Exception e) {
        return 1L; 
    }

}

public Long getRemainingLimit(String clientId) {
    // This just calls the Master method using the Global Config values
    return getRemainingLimit(clientId, rateLimitConfig.getLimit(), rateLimitConfig.getWindow());
}
   
//create required args constructor for the above class
    public RateLimiterService(StringRedisTemplate redisTemplate, RateLimitConfig rateLimitConfig) {
        this.redisTemplate = redisTemplate;
        this.rateLimitConfig = rateLimitConfig;
    }

}