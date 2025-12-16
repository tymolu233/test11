package org.apache.shiro.authc.pam;

import org.apache.shiro.authc.AuthenticationException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/pam/ShortCircuitIterationException.class */
public class ShortCircuitIterationException extends AuthenticationException {
    public ShortCircuitIterationException() {
    }

    public ShortCircuitIterationException(String message) {
        super(message);
    }

    public ShortCircuitIterationException(Throwable cause) {
        super(cause);
    }

    public ShortCircuitIterationException(String message, Throwable cause) {
        super(message, cause);
    }
}
