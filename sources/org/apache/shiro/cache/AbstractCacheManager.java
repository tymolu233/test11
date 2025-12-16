package org.apache.shiro.cache;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.apache.shiro.util.Destroyable;
import org.apache.shiro.util.LifecycleUtils;
import org.apache.shiro.util.StringUtils;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-cache-1.13.0.jar:org/apache/shiro/cache/AbstractCacheManager.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/cache/AbstractCacheManager.class */
public abstract class AbstractCacheManager implements CacheManager, Destroyable {
    private final ConcurrentMap<String, Cache> caches = new ConcurrentHashMap();

    protected abstract Cache createCache(String str) throws CacheException;

    @Override // org.apache.shiro.cache.CacheManager
    public <K, V> Cache<K, V> getCache(String name) throws CacheException, IllegalArgumentException {
        if (!StringUtils.hasText(name)) {
            throw new IllegalArgumentException("Cache name cannot be null or empty.");
        }
        Cache cache = this.caches.get(name);
        if (cache == null) {
            cache = createCache(name);
            Cache existing = this.caches.putIfAbsent(name, cache);
            if (existing != null) {
                cache = existing;
            }
        }
        return cache;
    }

    @Override // org.apache.shiro.util.Destroyable
    public void destroy() throws Exception {
        while (!this.caches.isEmpty()) {
            for (Cache cache : this.caches.values()) {
                LifecycleUtils.destroy(cache);
            }
            this.caches.clear();
        }
    }

    public String toString() {
        Collection<Cache> values = this.caches.values();
        StringBuilder sb = new StringBuilder(getClass().getSimpleName()).append(" with ").append(this.caches.size()).append(" cache(s)): [");
        int i = 0;
        for (Cache cache : values) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(cache.toString());
            i++;
        }
        sb.append("]");
        return sb.toString();
    }
}
