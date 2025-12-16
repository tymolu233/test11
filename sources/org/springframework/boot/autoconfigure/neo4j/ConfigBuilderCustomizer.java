package org.springframework.boot.autoconfigure.neo4j;

import org.neo4j.driver.Config;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/neo4j/ConfigBuilderCustomizer.class */
public interface ConfigBuilderCustomizer {
    void customize(Config.ConfigBuilder configBuilder);
}
