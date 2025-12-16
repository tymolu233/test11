package org.springframework.boot.web.client;

import java.nio.charset.Charset;
import org.springframework.http.HttpHeaders;
import org.springframework.util.Assert;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/web/client/BasicAuthentication.class */
class BasicAuthentication {
    private final String username;
    private final String password;
    private final Charset charset;

    BasicAuthentication(String username, String password, Charset charset) {
        Assert.notNull(username, "Username must not be null");
        Assert.notNull(password, "Password must not be null");
        this.username = username;
        this.password = password;
        this.charset = charset;
    }

    void applyTo(HttpHeaders headers) {
        if (!headers.containsKey("Authorization")) {
            headers.setBasicAuth(this.username, this.password, this.charset);
        }
    }
}
