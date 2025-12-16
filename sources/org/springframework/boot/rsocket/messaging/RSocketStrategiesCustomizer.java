package org.springframework.boot.rsocket.messaging;

import org.springframework.messaging.rsocket.RSocketStrategies;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/rsocket/messaging/RSocketStrategiesCustomizer.class */
public interface RSocketStrategiesCustomizer {
    void customize(RSocketStrategies.Builder strategies);
}
