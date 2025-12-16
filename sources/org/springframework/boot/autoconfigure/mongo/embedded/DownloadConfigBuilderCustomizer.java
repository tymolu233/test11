package org.springframework.boot.autoconfigure.mongo.embedded;

import de.flapdoodle.embed.process.config.store.ImmutableDownloadConfig;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/mongo/embedded/DownloadConfigBuilderCustomizer.class */
public interface DownloadConfigBuilderCustomizer {
    void customize(ImmutableDownloadConfig.Builder downloadConfigBuilder);
}
