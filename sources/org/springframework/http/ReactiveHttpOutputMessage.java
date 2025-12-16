package org.springframework.http;

import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import org.springframework.core.p008io.buffer.DataBuffer;
import org.springframework.core.p008io.buffer.DataBufferFactory;
import reactor.core.publisher.Mono;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-web-5.3.23.jar:org/springframework/http/ReactiveHttpOutputMessage.class */
public interface ReactiveHttpOutputMessage extends HttpMessage {
    DataBufferFactory bufferFactory();

    void beforeCommit(Supplier<? extends Mono<Void>> action);

    boolean isCommitted();

    Mono<Void> writeWith(Publisher<? extends DataBuffer> body);

    Mono<Void> writeAndFlushWith(Publisher<? extends Publisher<? extends DataBuffer>> body);

    Mono<Void> setComplete();
}
