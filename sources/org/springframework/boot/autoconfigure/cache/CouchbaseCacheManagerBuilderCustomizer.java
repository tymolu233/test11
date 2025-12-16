package org.springframework.boot.autoconfigure.cache;

import org.springframework.data.couchbase.cache.CouchbaseCacheManager;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/cache/CouchbaseCacheManagerBuilderCustomizer.class */
public interface CouchbaseCacheManagerBuilderCustomizer {
    void customize(CouchbaseCacheManager.CouchbaseCacheManagerBuilder builder);
}
