package app.domain.port.cache.base;


public interface BaseCacheRepository <V> {
    V getByKey(String key);

    void putCache(String key, V value);

    void removeCache(String key);
}