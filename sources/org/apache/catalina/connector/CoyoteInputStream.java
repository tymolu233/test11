package org.apache.catalina.connector;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import javax.servlet.ReadListener;
import javax.servlet.ServletInputStream;
import org.apache.catalina.security.SecurityUtil;
import org.apache.tomcat.util.res.StringManager;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/connector/CoyoteInputStream.class */
public class CoyoteInputStream extends ServletInputStream {

    /* renamed from: sm */
    protected static final StringManager f71sm = StringManager.getManager((Class<?>) CoyoteInputStream.class);

    /* renamed from: ib */
    protected InputBuffer f72ib;

    protected CoyoteInputStream(InputBuffer ib) {
        this.f72ib = ib;
    }

    void clear() {
        this.f72ib = null;
    }

    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        checkNonBlockingRead();
        if (SecurityUtil.isPackageProtectionEnabled()) {
            try {
                Integer result = (Integer) AccessController.doPrivileged(new PrivilegedRead(this.f72ib));
                return result.intValue();
            } catch (PrivilegedActionException pae) {
                Exception e = pae.getException();
                if (e instanceof IOException) {
                    throw ((IOException) e);
                }
                throw new RuntimeException(e.getMessage(), e);
            }
        }
        return this.f72ib.readByte();
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (SecurityUtil.isPackageProtectionEnabled()) {
            try {
                Integer result = (Integer) AccessController.doPrivileged(new PrivilegedAvailable(this.f72ib));
                return result.intValue();
            } catch (PrivilegedActionException pae) {
                Exception e = pae.getException();
                if (e instanceof IOException) {
                    throw ((IOException) e);
                }
                throw new RuntimeException(e.getMessage(), e);
            }
        }
        return this.f72ib.available();
    }

    @Override // java.io.InputStream
    public int read(byte[] b) throws IOException {
        return read(b, 0, b.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] b, int off, int len) throws IOException {
        checkNonBlockingRead();
        if (SecurityUtil.isPackageProtectionEnabled()) {
            try {
                Integer result = (Integer) AccessController.doPrivileged(new PrivilegedReadArray(this.f72ib, b, off, len));
                return result.intValue();
            } catch (PrivilegedActionException pae) {
                Exception e = pae.getException();
                if (e instanceof IOException) {
                    throw ((IOException) e);
                }
                throw new RuntimeException(e.getMessage(), e);
            }
        }
        return this.f72ib.read(b, off, len);
    }

    public int read(ByteBuffer b) throws IOException {
        checkNonBlockingRead();
        if (SecurityUtil.isPackageProtectionEnabled()) {
            try {
                Integer result = (Integer) AccessController.doPrivileged(new PrivilegedReadBuffer(this.f72ib, b));
                return result.intValue();
            } catch (PrivilegedActionException pae) {
                Exception e = pae.getException();
                if (e instanceof IOException) {
                    throw ((IOException) e);
                }
                throw new RuntimeException(e.getMessage(), e);
            }
        }
        return this.f72ib.read(b);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws PrivilegedActionException, IOException {
        if (SecurityUtil.isPackageProtectionEnabled()) {
            try {
                AccessController.doPrivileged(new PrivilegedClose(this.f72ib));
                return;
            } catch (PrivilegedActionException pae) {
                Exception e = pae.getException();
                if (e instanceof IOException) {
                    throw ((IOException) e);
                }
                throw new RuntimeException(e.getMessage(), e);
            }
        }
        this.f72ib.close();
    }

    @Override // javax.servlet.ServletInputStream
    public boolean isFinished() {
        return this.f72ib.isFinished();
    }

    @Override // javax.servlet.ServletInputStream
    public boolean isReady() {
        if (this.f72ib == null) {
            throw new IllegalStateException(f71sm.getString("coyoteInputStream.null"));
        }
        return this.f72ib.isReady();
    }

    @Override // javax.servlet.ServletInputStream
    public void setReadListener(ReadListener listener) {
        this.f72ib.setReadListener(listener);
    }

    private void checkNonBlockingRead() {
        if (!this.f72ib.isBlocking() && !this.f72ib.isReady()) {
            throw new IllegalStateException(f71sm.getString("coyoteInputStream.nbNotready"));
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/connector/CoyoteInputStream$PrivilegedAvailable.class */
    private static class PrivilegedAvailable implements PrivilegedExceptionAction<Integer> {
        private final InputBuffer inputBuffer;

        public PrivilegedAvailable(InputBuffer inputBuffer) {
            this.inputBuffer = inputBuffer;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.security.PrivilegedExceptionAction
        public Integer run() throws IOException {
            return Integer.valueOf(this.inputBuffer.available());
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/connector/CoyoteInputStream$PrivilegedClose.class */
    private static class PrivilegedClose implements PrivilegedExceptionAction<Void> {
        private final InputBuffer inputBuffer;

        public PrivilegedClose(InputBuffer inputBuffer) {
            this.inputBuffer = inputBuffer;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.security.PrivilegedExceptionAction
        public Void run() throws IOException {
            this.inputBuffer.close();
            return null;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/connector/CoyoteInputStream$PrivilegedRead.class */
    private static class PrivilegedRead implements PrivilegedExceptionAction<Integer> {
        private final InputBuffer inputBuffer;

        public PrivilegedRead(InputBuffer inputBuffer) {
            this.inputBuffer = inputBuffer;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.security.PrivilegedExceptionAction
        public Integer run() throws IOException {
            Integer integer = Integer.valueOf(this.inputBuffer.readByte());
            return integer;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/connector/CoyoteInputStream$PrivilegedReadArray.class */
    private static class PrivilegedReadArray implements PrivilegedExceptionAction<Integer> {
        private final InputBuffer inputBuffer;
        private final byte[] buf;
        private final int off;
        private final int len;

        public PrivilegedReadArray(InputBuffer inputBuffer, byte[] buf, int off, int len) {
            this.inputBuffer = inputBuffer;
            this.buf = buf;
            this.off = off;
            this.len = len;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.security.PrivilegedExceptionAction
        public Integer run() throws IOException {
            Integer integer = Integer.valueOf(this.inputBuffer.read(this.buf, this.off, this.len));
            return integer;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/connector/CoyoteInputStream$PrivilegedReadBuffer.class */
    private static class PrivilegedReadBuffer implements PrivilegedExceptionAction<Integer> {
        private final InputBuffer inputBuffer;

        /* renamed from: bb */
        private final ByteBuffer f73bb;

        public PrivilegedReadBuffer(InputBuffer inputBuffer, ByteBuffer bb) {
            this.inputBuffer = inputBuffer;
            this.f73bb = bb;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.security.PrivilegedExceptionAction
        public Integer run() throws IOException {
            Integer integer = Integer.valueOf(this.inputBuffer.read(this.f73bb));
            return integer;
        }
    }
}
