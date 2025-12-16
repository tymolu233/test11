package org.springframework.boot.context.config;

import org.springframework.boot.origin.OriginProvider;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/context/config/ConfigDataNotFoundException.class */
public abstract class ConfigDataNotFoundException extends ConfigDataException implements OriginProvider {
    public abstract String getReferenceDescription();

    ConfigDataNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
