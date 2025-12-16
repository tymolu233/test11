package org.springframework.http.client;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-web-5.3.23.jar:org/springframework/http/client/ClientHttpRequestInitializer.class */
public interface ClientHttpRequestInitializer {
    void initialize(ClientHttpRequest request);
}
