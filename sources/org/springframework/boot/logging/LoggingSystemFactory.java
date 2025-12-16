package org.springframework.boot.logging;

import org.springframework.core.p008io.support.SpringFactoriesLoader;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/logging/LoggingSystemFactory.class */
public interface LoggingSystemFactory {
    LoggingSystem getLoggingSystem(ClassLoader classLoader);

    static LoggingSystemFactory fromSpringFactories() {
        return new DelegatingLoggingSystemFactory(classLoader -> {
            return SpringFactoriesLoader.loadFactories(LoggingSystemFactory.class, classLoader);
        });
    }
}
