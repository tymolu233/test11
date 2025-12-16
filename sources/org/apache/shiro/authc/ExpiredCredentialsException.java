package org.apache.shiro.authc;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/ExpiredCredentialsException.class */
public class ExpiredCredentialsException extends CredentialsException {
    public ExpiredCredentialsException() {
    }

    public ExpiredCredentialsException(String message) {
        super(message);
    }

    public ExpiredCredentialsException(Throwable cause) {
        super(cause);
    }

    public ExpiredCredentialsException(String message, Throwable cause) {
        super(message, cause);
    }
}
