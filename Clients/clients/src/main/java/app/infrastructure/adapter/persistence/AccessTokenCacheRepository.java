package app.infrastructure.adapter.persistence;

import app.infrastructure.adapter.persistence.base.BaseCacheAdapter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;

@Repository("accessTokenCache")
public class AccessTokenCacheRepository extends BaseCacheAdapter<String> {
    public AccessTokenCacheRepository(
            StringRedisTemplate redisTemplate,
            @Value("${JWT_ACCESS_EXPIRED_AT_MINUTES}") int ttl) {
        super(redisTemplate, Duration.ofMinutes(ttl));
    }
}
