package org.apache.shiro.cache;

import org.apache.shiro.util.SoftHashMap;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-cache-1.13.0.jar:org/apache/shiro/cache/MemoryConstrainedCacheManager.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/cache/MemoryConstrainedCacheManager.class */
public class MemoryConstrainedCacheManager extends AbstractCacheManager {
    @Override // org.apache.shiro.cache.AbstractCacheManager
    protected Cache createCache(String name) {
        return new MapCache(name, new SoftHashMap());
    }
}
