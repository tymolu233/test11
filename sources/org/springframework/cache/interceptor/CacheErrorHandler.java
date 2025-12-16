package org.springframework.cache.interceptor;

import org.springframework.cache.Cache;
import org.springframework.lang.Nullable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-context-5.3.23.jar:org/springframework/cache/interceptor/CacheErrorHandler.class */
public interface CacheErrorHandler {
    void handleCacheGetError(RuntimeException exception, Cache cache, Object key);

    void handleCachePutError(RuntimeException exception, Cache cache, Object key, @Nullable Object value);

    void handleCacheEvictError(RuntimeException exception, Cache cache, Object key);

    void handleCacheClearError(RuntimeException exception, Cache cache);
}
