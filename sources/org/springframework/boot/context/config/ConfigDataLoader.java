package org.springframework.boot.context.config;

import java.io.IOException;
import org.springframework.boot.context.config.ConfigDataResource;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/context/config/ConfigDataLoader.class */
public interface ConfigDataLoader<R extends ConfigDataResource> {
    ConfigData load(ConfigDataLoaderContext context, R resource) throws IOException, ConfigDataResourceNotFoundException;

    default boolean isLoadable(ConfigDataLoaderContext context, R resource) {
        return true;
    }
}
