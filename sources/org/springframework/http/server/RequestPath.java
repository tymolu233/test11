package org.springframework.http.server;

import java.net.URI;
import org.springframework.lang.Nullable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-web-5.3.23.jar:org/springframework/http/server/RequestPath.class */
public interface RequestPath extends PathContainer {
    PathContainer contextPath();

    PathContainer pathWithinApplication();

    RequestPath modifyContextPath(String contextPath);

    static RequestPath parse(URI uri, @Nullable String contextPath) {
        return parse(uri.getRawPath(), contextPath);
    }

    static RequestPath parse(String rawPath, @Nullable String contextPath) {
        return new DefaultRequestPath(rawPath, contextPath);
    }
}
