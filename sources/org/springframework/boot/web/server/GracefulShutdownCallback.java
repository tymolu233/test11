package org.springframework.boot.web.server;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/web/server/GracefulShutdownCallback.class */
public interface GracefulShutdownCallback {
    void shutdownComplete(GracefulShutdownResult result);
}
