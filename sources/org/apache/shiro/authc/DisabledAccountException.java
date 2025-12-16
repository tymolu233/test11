package org.apache.shiro.authc;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/DisabledAccountException.class */
public class DisabledAccountException extends AccountException {
    public DisabledAccountException() {
    }

    public DisabledAccountException(String message) {
        super(message);
    }

    public DisabledAccountException(Throwable cause) {
        super(cause);
    }

    public DisabledAccountException(String message, Throwable cause) {
        super(message, cause);
    }
}
