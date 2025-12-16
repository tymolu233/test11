package org.springframework.web.servlet.resource;

import org.springframework.core.p008io.Resource;
import org.springframework.http.HttpHeaders;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-webmvc-5.3.23.jar:org/springframework/web/servlet/resource/HttpResource.class */
public interface HttpResource extends Resource {
    HttpHeaders getResponseHeaders();
}
