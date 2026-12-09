    package app.infrastructure.adapter.persistence.base;

    import app.domain.repository.base.BaseCacheRepository;
    import org.springframework.data.redis.core.RedisTemplate;


    import java.time.Duration;


    public abstract class BaseCacheAdapter<T> implements BaseCacheRepository<T> {
        private final RedisTemplate<String, T> redisTemplate;
        private final Duration ttl;

        public BaseCacheAdapter(RedisTemplate<String, T> redisTemplate, Duration ttl) {
            this.redisTemplate = redisTemplate;
            this.ttl = ttl;
        }

        public T getByKey(String key) {
            return redisTemplate.opsForValue().get(key);
        }

        public void putCache(String key, T value) {
            redisTemplate.opsForValue().set(key, value, ttl);
        }

        public void removeCache(String key) {
            redisTemplate.delete(key);
        }
    }
