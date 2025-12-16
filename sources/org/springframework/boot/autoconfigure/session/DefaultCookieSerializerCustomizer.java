package org.springframework.boot.autoconfigure.session;

import org.springframework.session.web.http.DefaultCookieSerializer;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/session/DefaultCookieSerializerCustomizer.class */
public interface DefaultCookieSerializerCustomizer {
    void customize(DefaultCookieSerializer cookieSerializer);
}
