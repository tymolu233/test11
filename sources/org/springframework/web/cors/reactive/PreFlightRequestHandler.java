package org.springframework.web.cors.reactive;

import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-web-5.3.23.jar:org/springframework/web/cors/reactive/PreFlightRequestHandler.class */
public interface PreFlightRequestHandler {
    Mono<Void> handlePreFlight(ServerWebExchange exchange);
}
