package org.springframework.boot.autoconfigure.data.redis;

import io.lettuce.core.resource.ClientResources;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/data/redis/ClientResourcesBuilderCustomizer.class */
public interface ClientResourcesBuilderCustomizer {
    void customize(ClientResources.Builder clientResourcesBuilder);
}
