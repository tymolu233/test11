package org.springframework.boot.web.embedded.tomcat;

import org.apache.coyote.ProtocolHandler;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/web/embedded/tomcat/TomcatProtocolHandlerCustomizer.class */
public interface TomcatProtocolHandlerCustomizer<T extends ProtocolHandler> {
    void customize(T protocolHandler);
}
