package org.springframework.http;

import java.net.URI;
import org.springframework.lang.Nullable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-web-5.3.23.jar:org/springframework/http/HttpRequest.class */
public interface HttpRequest extends HttpMessage {
    String getMethodValue();

    URI getURI();

    @Nullable
    default HttpMethod getMethod() {
        return HttpMethod.resolve(getMethodValue());
    }
}
