package org.springframework.boot.autoconfigure.cassandra;

import com.datastax.oss.driver.api.core.config.ProgrammaticDriverConfigLoaderBuilder;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/cassandra/DriverConfigLoaderBuilderCustomizer.class */
public interface DriverConfigLoaderBuilderCustomizer {
    void customize(ProgrammaticDriverConfigLoaderBuilder builder);
}
