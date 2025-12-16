package org.apache.shiro.authc;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/ConcurrentAccessException.class */
public class ConcurrentAccessException extends AccountException {
    public ConcurrentAccessException() {
    }

    public ConcurrentAccessException(String message) {
        super(message);
    }

    public ConcurrentAccessException(Throwable cause) {
        super(cause);
    }

    public ConcurrentAccessException(String message, Throwable cause) {
        super(message, cause);
    }
}
