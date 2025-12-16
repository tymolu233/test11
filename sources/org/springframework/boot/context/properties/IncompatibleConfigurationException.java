package org.springframework.boot.context.properties;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/context/properties/IncompatibleConfigurationException.class */
public class IncompatibleConfigurationException extends RuntimeException {
    private final List<String> incompatibleKeys;

    public IncompatibleConfigurationException(String... incompatibleKeys) {
        super("The following configuration properties have incompatible values: " + Arrays.toString(incompatibleKeys));
        this.incompatibleKeys = Arrays.asList(incompatibleKeys);
    }

    public Collection<String> getIncompatibleKeys() {
        return this.incompatibleKeys;
    }
}
