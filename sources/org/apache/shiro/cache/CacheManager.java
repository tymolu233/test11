package org.apache.shiro.cache;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-cache-1.13.0.jar:org/apache/shiro/cache/CacheManager.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/cache/CacheManager.class */
public interface CacheManager {
    <K, V> Cache<K, V> getCache(String str) throws CacheException;
}
