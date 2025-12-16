package org.springframework.web.servlet.resource;

import org.springframework.lang.Nullable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-webmvc-5.3.23.jar:org/springframework/web/servlet/resource/VersionPathStrategy.class */
public interface VersionPathStrategy {
    @Nullable
    String extractVersion(String requestPath);

    String removeVersion(String requestPath, String version);

    String addVersion(String requestPath, String version);
}
