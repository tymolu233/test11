package org.apache.shiro.cache;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-cache-1.13.0.jar:org/apache/shiro/cache/MapCache.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/cache/MapCache.class */
public class MapCache<K, V> implements Cache<K, V> {
    private final Map<K, V> map;
    private final String name;

    public MapCache(String name, Map<K, V> backingMap) {
        if (name == null) {
            throw new IllegalArgumentException("Cache name cannot be null.");
        }
        if (backingMap == null) {
            throw new IllegalArgumentException("Backing map cannot be null.");
        }
        this.name = name;
        this.map = backingMap;
    }

    @Override // org.apache.shiro.cache.Cache
    public V get(K key) throws CacheException {
        return this.map.get(key);
    }

    @Override // org.apache.shiro.cache.Cache
    public V put(K key, V value) throws CacheException {
        return this.map.put(key, value);
    }

    @Override // org.apache.shiro.cache.Cache
    public V remove(K key) throws CacheException {
        return this.map.remove(key);
    }

    @Override // org.apache.shiro.cache.Cache
    public void clear() throws CacheException {
        this.map.clear();
    }

    @Override // org.apache.shiro.cache.Cache
    public int size() {
        return this.map.size();
    }

    @Override // org.apache.shiro.cache.Cache
    public Set<K> keys() {
        Set<K> keys = this.map.keySet();
        if (!keys.isEmpty()) {
            return Collections.unmodifiableSet(keys);
        }
        return Collections.emptySet();
    }

    @Override // org.apache.shiro.cache.Cache
    public Collection<V> values() {
        Collection<V> values = this.map.values();
        if (!values.isEmpty()) {
            return Collections.unmodifiableCollection(values);
        }
        return Collections.emptyList();
    }

    public String toString() {
        return "MapCache '" + this.name + "' (" + this.map.size() + " entries)";
    }
}
