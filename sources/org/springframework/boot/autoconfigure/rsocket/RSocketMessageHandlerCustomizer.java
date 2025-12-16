package org.springframework.boot.autoconfigure.rsocket;

import org.springframework.messaging.rsocket.annotation.support.RSocketMessageHandler;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/rsocket/RSocketMessageHandlerCustomizer.class */
public interface RSocketMessageHandlerCustomizer {
    void customize(RSocketMessageHandler messageHandler);
}
