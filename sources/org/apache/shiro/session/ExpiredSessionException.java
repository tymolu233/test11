package org.apache.shiro.session;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/ExpiredSessionException.class */
public class ExpiredSessionException extends StoppedSessionException {
    public ExpiredSessionException() {
    }

    public ExpiredSessionException(String message) {
        super(message);
    }

    public ExpiredSessionException(Throwable cause) {
        super(cause);
    }

    public ExpiredSessionException(String message, Throwable cause) {
        super(message, cause);
    }
}
