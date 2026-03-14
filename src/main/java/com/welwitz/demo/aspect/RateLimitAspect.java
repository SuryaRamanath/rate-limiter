package com.welwitz.demo.aspect;

import com.welwitz.demo.Exception.RateLimitExceededException;
import com.welwitz.demo.annotation.RateLimit;
import com.welwitz.demo.service.RateLimiterService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class RateLimitAspect {

    private final RateLimiterService rateLimiterService;
    private final HttpServletRequest request;
    private final HttpServletResponse response;

    @Around("@annotation(rateLimit)")
    public Object applyRateLimit(ProceedingJoinPoint joinPoint, RateLimit rateLimit) throws Throwable {

        String clientIp = extractClientIp();
        String endpoint = request.getRequestURI();

        // For now using IP. Later we can replace with UserId from JWT
        String key = "rate:jobapp:" + clientIp + ":" + endpoint;

        Long currentCount = rateLimiterService.getRemainingLimit(
                key,
                rateLimit.limit(),
                rateLimit.window());

        response.setHeader("X-RateLimit-Limit", String.valueOf(rateLimit.limit()));

        if (currentCount == null || currentCount == 0) {

            response.setHeader("X-RateLimit-Remaining", "0");
            response.setHeader("Retry-After", String.valueOf(rateLimit.window()));

            throw new RateLimitExceededException(
                    "You have exhausted your API quota. Please try again later.");
        }

        long remaining = rateLimit.limit() - currentCount;

        response.setHeader("X-RateLimit-Remaining", String.valueOf(Math.max(remaining, 0)));

        return joinPoint.proceed();
    }

    private String extractClientIp() {

        String clientIp = request.getHeader("X-Forwarded-For");

        if (clientIp == null || clientIp.isEmpty()) {
            clientIp = request.getRemoteAddr();
        } else {
            clientIp = clientIp.split(",")[0].trim();
        }

        return clientIp;
    }

    // i want to avoid lombok. create code for it below for @RequiredArgsConstructor replacement
    public RateLimitAspect(RateLimiterService rateLimiterService, HttpServletRequest request, HttpServletResponse response) {
        this.rateLimiterService = rateLimiterService;
        this.request = request;
        this.response = response;
    }
}