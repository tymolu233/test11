package org.apache.shiro.session;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/StoppedSessionException.class */
public class StoppedSessionException extends InvalidSessionException {
    public StoppedSessionException() {
    }

    public StoppedSessionException(String message) {
        super(message);
    }

    public StoppedSessionException(Throwable cause) {
        super(cause);
    }

    public StoppedSessionException(String message, Throwable cause) {
        super(message, cause);
    }
}
