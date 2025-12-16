package org.springframework.boot.rsocket.server;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/rsocket/server/RSocketServerCustomizer.class */
public interface RSocketServerCustomizer {
    void customize(io.rsocket.core.RSocketServer rSocketServer);
}
