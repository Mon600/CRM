package app.infrastructure.adapter.persistence;

import app.infrastructure.adapter.persistence.base.BaseCacheAdapter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;

@Repository("resetTokenCache")
public class ResetTokenCacheRepository extends BaseCacheAdapter<String> {
    public ResetTokenCacheRepository(
            StringRedisTemplate stringRedisTemplate,
            @Value("${TTL_RESET_TOKEN_CACHE_AT_MINUTES}") int ttlMinutes
    ) {
        super(stringRedisTemplate, Duration.ofMinutes(ttlMinutes));
    }
}
