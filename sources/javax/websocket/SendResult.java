package javax.websocket;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-websocket-9.0.68.jar:javax/websocket/SendResult.class */
public final class SendResult {
    private final Throwable exception;

    /* renamed from: ok */
    private final boolean f60ok;

    public SendResult(Throwable exception) {
        this.exception = exception;
        this.f60ok = exception == null;
    }

    public SendResult() {
        this(null);
    }

    public Throwable getException() {
        return this.exception;
    }

    public boolean isOK() {
        return this.f60ok;
    }
}
