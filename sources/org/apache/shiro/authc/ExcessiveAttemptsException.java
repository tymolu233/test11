package org.apache.shiro.authc;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/ExcessiveAttemptsException.class */
public class ExcessiveAttemptsException extends AccountException {
    public ExcessiveAttemptsException() {
    }

    public ExcessiveAttemptsException(String message) {
        super(message);
    }

    public ExcessiveAttemptsException(Throwable cause) {
        super(cause);
    }

    public ExcessiveAttemptsException(String message, Throwable cause) {
        super(message, cause);
    }
}
