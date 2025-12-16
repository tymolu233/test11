package org.springframework.boot.autoconfigure.couchbase;

import com.couchbase.client.java.env.ClusterEnvironment;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/couchbase/ClusterEnvironmentBuilderCustomizer.class */
public interface ClusterEnvironmentBuilderCustomizer {
    void customize(ClusterEnvironment.Builder builder);
}
