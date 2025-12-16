package org.apache.shiro.authc;

import java.io.Serializable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/AuthenticationToken.class */
public interface AuthenticationToken extends Serializable {
    Object getPrincipal();

    Object getCredentials();
}
