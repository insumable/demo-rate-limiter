package factory;

import enums.RateLimitType;
import limiter.FixedWindowRateLimiter;
import limiter.RateLimiter;
import limiter.SlidingWindowLogRateLimiter;
import limiter.TokenBucketRateLimiter;
import model.RateLimitConfig;

public class RateLimiterFactory {

    public static RateLimiter createRateLimiter(
            RateLimitType algo,
            RateLimitConfig config) {

        switch (algo) {
            case TOKEN_BUCKET:
                return new TokenBucketRateLimiter(config);

            case FIXED_WINDOW:
                return new FixedWindowRateLimiter(config);

            case SLIDING_WINDOW_LOG:
                return new SlidingWindowLogRateLimiter(config);

            default:
                throw new IllegalArgumentException(
                        "Unknown algorithm: " + algo);
        }
    }
}