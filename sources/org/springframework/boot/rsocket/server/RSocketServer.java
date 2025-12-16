package org.springframework.boot.rsocket.server;

import java.net.InetSocketAddress;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/rsocket/server/RSocketServer.class */
public interface RSocketServer {

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/rsocket/server/RSocketServer$Transport.class */
    public enum Transport {
        TCP,
        WEBSOCKET
    }

    void start() throws RSocketServerException;

    void stop() throws RSocketServerException;

    InetSocketAddress address();
}
