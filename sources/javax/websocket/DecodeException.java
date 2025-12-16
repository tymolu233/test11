package javax.websocket;

import java.nio.ByteBuffer;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-websocket-9.0.68.jar:javax/websocket/DecodeException.class */
public class DecodeException extends Exception {
    private static final long serialVersionUID = 1;

    /* renamed from: bb */
    private ByteBuffer f59bb;
    private String encodedString;

    public DecodeException(ByteBuffer bb, String message, Throwable cause) {
        super(message, cause);
        this.f59bb = bb;
    }

    public DecodeException(String encodedString, String message, Throwable cause) {
        super(message, cause);
        this.encodedString = encodedString;
    }

    public DecodeException(ByteBuffer bb, String message) {
        super(message);
        this.f59bb = bb;
    }

    public DecodeException(String encodedString, String message) {
        super(message);
        this.encodedString = encodedString;
    }

    public ByteBuffer getBytes() {
        return this.f59bb;
    }

    public String getText() {
        return this.encodedString;
    }
}
