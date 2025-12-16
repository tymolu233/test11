package org.apache.catalina.connector;

import java.io.IOException;
import java.nio.ByteBuffer;
import javax.servlet.ServletOutputStream;
import javax.servlet.WriteListener;
import org.apache.tomcat.util.res.StringManager;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/connector/CoyoteOutputStream.class */
public class CoyoteOutputStream extends ServletOutputStream {

    /* renamed from: sm */
    protected static final StringManager f74sm = StringManager.getManager((Class<?>) CoyoteOutputStream.class);

    /* renamed from: ob */
    protected OutputBuffer f75ob;

    protected CoyoteOutputStream(OutputBuffer ob) {
        this.f75ob = ob;
    }

    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException();
    }

    void clear() {
        this.f75ob = null;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        boolean nonBlocking = checkNonBlockingWrite();
        this.f75ob.writeByte(i);
        if (nonBlocking) {
            checkRegisterForWrite();
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] b) throws IOException {
        write(b, 0, b.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] b, int off, int len) throws IOException {
        boolean nonBlocking = checkNonBlockingWrite();
        this.f75ob.write(b, off, len);
        if (nonBlocking) {
            checkRegisterForWrite();
        }
    }

    public void write(ByteBuffer from) throws IOException {
        boolean nonBlocking = checkNonBlockingWrite();
        this.f75ob.write(from);
        if (nonBlocking) {
            checkRegisterForWrite();
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        boolean nonBlocking = checkNonBlockingWrite();
        this.f75ob.flush();
        if (nonBlocking) {
            checkRegisterForWrite();
        }
    }

    private boolean checkNonBlockingWrite() {
        boolean nonBlocking = !this.f75ob.isBlocking();
        if (nonBlocking && !this.f75ob.isReady()) {
            throw new IllegalStateException(f74sm.getString("coyoteOutputStream.nbNotready"));
        }
        return nonBlocking;
    }

    private void checkRegisterForWrite() {
        this.f75ob.checkRegisterForWrite();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f75ob.close();
    }

    @Override // javax.servlet.ServletOutputStream
    public boolean isReady() {
        if (this.f75ob == null) {
            throw new IllegalStateException(f74sm.getString("coyoteOutputStream.null"));
        }
        return this.f75ob.isReady();
    }

    @Override // javax.servlet.ServletOutputStream
    public void setWriteListener(WriteListener listener) {
        this.f75ob.setWriteListener(listener);
    }
}
