package org.springframework.boot.rsocket.server;

import io.rsocket.SocketAcceptor;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/rsocket/server/RSocketServerFactory.class */
public interface RSocketServerFactory {
    RSocketServer create(SocketAcceptor socketAcceptor);
}
