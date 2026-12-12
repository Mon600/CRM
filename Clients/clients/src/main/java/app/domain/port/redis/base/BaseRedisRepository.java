package app.domain.port.redis.base;


public interface BaseRedisRepository<V> {
    V getByKey(String key);
    V getByKeyAndDelete(String key);
    void putCache(String key, V value);
}