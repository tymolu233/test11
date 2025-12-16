package org.apache.shiro.cache;

import java.util.Collection;
import java.util.Set;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-cache-1.13.0.jar:org/apache/shiro/cache/Cache.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/cache/Cache.class */
public interface Cache<K, V> {
    V get(K k) throws CacheException;

    V put(K k, V v) throws CacheException;

    V remove(K k) throws CacheException;

    void clear() throws CacheException;

    int size();

    Set<K> keys();

    Collection<V> values();
}
