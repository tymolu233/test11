package org.springframework.boot.autoconfigure.jooq;

import org.jooq.impl.DefaultConfiguration;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/jooq/DefaultConfigurationCustomizer.class */
public interface DefaultConfigurationCustomizer {
    void customize(DefaultConfiguration configuration);
}
