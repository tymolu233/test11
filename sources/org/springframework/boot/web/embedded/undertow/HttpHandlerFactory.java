package org.springframework.boot.web.embedded.undertow;

import io.undertow.server.HttpHandler;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/web/embedded/undertow/HttpHandlerFactory.class */
public interface HttpHandlerFactory {
    HttpHandler getHandler(HttpHandler next);
}
