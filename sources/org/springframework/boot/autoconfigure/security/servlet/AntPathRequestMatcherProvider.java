package org.springframework.boot.autoconfigure.security.servlet;

import java.util.function.Function;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/security/servlet/AntPathRequestMatcherProvider.class */
public class AntPathRequestMatcherProvider implements RequestMatcherProvider {
    private final Function<String, String> pathFactory;

    public AntPathRequestMatcherProvider(Function<String, String> pathFactory) {
        this.pathFactory = pathFactory;
    }

    @Override // org.springframework.boot.autoconfigure.security.servlet.RequestMatcherProvider
    public RequestMatcher getRequestMatcher(String pattern) {
        return new AntPathRequestMatcher(this.pathFactory.apply(pattern));
    }
}
