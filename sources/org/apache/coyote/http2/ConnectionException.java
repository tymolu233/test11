package org.apache.coyote.http2;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/coyote/http2/ConnectionException.class */
class ConnectionException extends Http2Exception {
    private static final long serialVersionUID = 1;

    ConnectionException(String msg, Http2Error error) {
        super(msg, error);
    }

    ConnectionException(String msg, Http2Error error, Throwable cause) {
        super(msg, error, cause);
    }
}
