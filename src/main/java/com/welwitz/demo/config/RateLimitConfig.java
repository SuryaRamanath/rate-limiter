package com.welwitz.demo.config;


// import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "sentinel.ratelimit")
// @Data // Generates getters and setters
public class RateLimitConfig {
    private int limit = 10;      // Default value
    private int window = 60;     // Default value (seconds)
    private boolean enabled = true;

    //create constructors, getters and setters without using lombok
    public RateLimitConfig() {
    }

    public RateLimitConfig(int limit, int window, boolean enabled) {
        this.limit = limit;
        this.window = window;
        this.enabled = enabled;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getWindow() {
        return window;
    }

    public void setWindow(int window) {
        this.window = window;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
