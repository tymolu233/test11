package org.apache.shiro.authz;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authz/HostUnauthorizedException.class */
public class HostUnauthorizedException extends UnauthorizedException {
    private String host;

    public HostUnauthorizedException() {
    }

    public HostUnauthorizedException(String message) {
        super(message);
    }

    public HostUnauthorizedException(Throwable cause) {
        super(cause);
    }

    public HostUnauthorizedException(String message, Throwable cause) {
        super(message, cause);
    }

    public String getHost() {
        return this.host;
    }

    public void setHostAddress(String host) {
        this.host = host;
    }
}
