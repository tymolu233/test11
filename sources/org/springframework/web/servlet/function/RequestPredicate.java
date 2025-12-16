package org.springframework.web.servlet.function;

import java.util.Optional;
import org.springframework.web.servlet.function.RequestPredicates;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-webmvc-5.3.23.jar:org/springframework/web/servlet/function/RequestPredicate.class */
public interface RequestPredicate {
    boolean test(ServerRequest request);

    default RequestPredicate and(RequestPredicate other) {
        return new RequestPredicates.AndRequestPredicate(this, other);
    }

    default RequestPredicate negate() {
        return new RequestPredicates.NegateRequestPredicate(this);
    }

    /* renamed from: or */
    default RequestPredicate m94or(RequestPredicate other) {
        return new RequestPredicates.OrRequestPredicate(this, other);
    }

    default Optional<ServerRequest> nest(ServerRequest request) {
        return test(request) ? Optional.of(request) : Optional.empty();
    }

    default void accept(RequestPredicates.Visitor visitor) {
        visitor.unknown(this);
    }
}
