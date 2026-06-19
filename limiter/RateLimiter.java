package limiter;

import enums.RateLimitType;
import model.RateLimitConfig;

public abstract class RateLimiter {

    protected final RateLimitConfig config;
    protected final RateLimitType type;

    public RateLimiter(RateLimitConfig config, RateLimitType type) {
        this.config = config;
        this.type = type;
    }

    public RateLimitConfig getConfig() {
        return config;
    }

    public RateLimitType getType() {
        return type;
    }

    public abstract boolean allowRequest(String userId);
}