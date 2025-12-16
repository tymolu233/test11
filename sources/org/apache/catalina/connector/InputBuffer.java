package org.apache.catalina.connector;

import java.io.IOException;
import java.io.Reader;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.servlet.ReadListener;
import org.apache.catalina.security.SecurityUtil;
import org.apache.coyote.ActionCode;
import org.apache.coyote.Constants;
import org.apache.juli.logging.Log;
import org.apache.juli.logging.LogFactory;
import org.apache.tomcat.util.buf.B2CConverter;
import org.apache.tomcat.util.buf.ByteChunk;
import org.apache.tomcat.util.collections.SynchronizedStack;
import org.apache.tomcat.util.net.ApplicationBufferHandler;
import org.apache.tomcat.util.res.StringManager;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/connector/InputBuffer.class */
public class InputBuffer extends Reader implements ByteChunk.ByteInputChannel, ApplicationBufferHandler {
    public static final int DEFAULT_BUFFER_SIZE = 8192;
    public final int INITIAL_STATE = 0;
    public final int CHAR_STATE = 1;
    public final int BYTE_STATE = 2;

    /* renamed from: bb */
    private ByteBuffer f79bb;

    /* renamed from: cb */
    private CharBuffer f80cb;
    private int state;
    private boolean closed;
    protected B2CConverter conv;
    private org.apache.coyote.Request coyoteRequest;
    private int markPos;
    private int readLimit;
    private final int size;

    /* renamed from: sm */
    protected static final StringManager f78sm = StringManager.getManager((Class<?>) InputBuffer.class);
    private static final Log log = LogFactory.getLog((Class<?>) InputBuffer.class);
    private static final Map<Charset, SynchronizedStack<B2CConverter>> encoders = new ConcurrentHashMap();

    public InputBuffer() {
        this(8192);
    }

    public InputBuffer(int size) {
        this.INITIAL_STATE = 0;
        this.CHAR_STATE = 1;
        this.BYTE_STATE = 2;
        this.state = 0;
        this.closed = false;
        this.markPos = -1;
        this.size = size;
        this.f79bb = ByteBuffer.allocate(size);
        clear(this.f79bb);
        this.f80cb = CharBuffer.allocate(size);
        clear(this.f80cb);
        this.readLimit = size;
    }

    public void setRequest(org.apache.coyote.Request coyoteRequest) {
        this.coyoteRequest = coyoteRequest;
    }

    public void recycle() {
        this.state = 0;
        if (this.f80cb.capacity() > this.size) {
            this.f80cb = CharBuffer.allocate(this.size);
            clear(this.f80cb);
        } else {
            clear(this.f80cb);
        }
        this.readLimit = this.size;
        this.markPos = -1;
        clear(this.f79bb);
        this.closed = false;
        if (this.conv != null) {
            this.conv.recycle();
            encoders.get(this.conv.getCharset()).push(this.conv);
            this.conv = null;
        }
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.closed = true;
    }

    public int available() {
        int available = availableInThisBuffer();
        if (available == 0) {
            this.coyoteRequest.action(ActionCode.AVAILABLE, Boolean.valueOf(this.coyoteRequest.getReadListener() != null));
            available = this.coyoteRequest.getAvailable() > 0 ? 1 : 0;
        }
        return available;
    }

    private int availableInThisBuffer() {
        int available = 0;
        if (this.state == 2) {
            available = this.f79bb.remaining();
        } else if (this.state == 1) {
            available = this.f80cb.remaining();
        }
        return available;
    }

    public void setReadListener(ReadListener listener) {
        this.coyoteRequest.setReadListener(listener);
    }

    public boolean isFinished() {
        int available = 0;
        if (this.state == 2) {
            available = this.f79bb.remaining();
        } else if (this.state == 1) {
            available = this.f80cb.remaining();
        }
        if (available > 0) {
            return false;
        }
        return this.coyoteRequest.isFinished();
    }

    public boolean isReady() {
        if (this.coyoteRequest.getReadListener() == null) {
            if (log.isDebugEnabled()) {
                log.debug(f78sm.getString("inputBuffer.requiresNonBlocking"));
                return false;
            }
            return false;
        }
        if (isFinished()) {
            if (!this.coyoteRequest.isRequestThread()) {
                this.coyoteRequest.action(ActionCode.DISPATCH_READ, null);
                this.coyoteRequest.action(ActionCode.DISPATCH_EXECUTE, null);
                return false;
            }
            return false;
        }
        if (availableInThisBuffer() > 0) {
            return true;
        }
        return this.coyoteRequest.isReady();
    }

    boolean isBlocking() {
        return this.coyoteRequest.getReadListener() == null;
    }

    @Override // org.apache.tomcat.util.buf.ByteChunk.ByteInputChannel
    public int realReadBytes() throws IOException {
        if (this.closed || this.coyoteRequest == null) {
            return -1;
        }
        if (this.state == 0) {
            this.state = 2;
        }
        try {
            return this.coyoteRequest.doRead(this);
        } catch (IOException ioe) {
            this.coyoteRequest.setErrorException(ioe);
            throw new ClientAbortException(ioe);
        }
    }

    public int readByte() throws IOException {
        throwIfClosed();
        if (checkByteBufferEof()) {
            return -1;
        }
        return this.f79bb.get() & 255;
    }

    public int read(byte[] b, int off, int len) throws IOException {
        throwIfClosed();
        if (checkByteBufferEof()) {
            return -1;
        }
        int n = Math.min(len, this.f79bb.remaining());
        this.f79bb.get(b, off, n);
        return n;
    }

    public int read(ByteBuffer to) throws IOException {
        throwIfClosed();
        if (checkByteBufferEof()) {
            return -1;
        }
        int n = Math.min(to.remaining(), this.f79bb.remaining());
        int orgLimit = this.f79bb.limit();
        this.f79bb.limit(this.f79bb.position() + n);
        to.put(this.f79bb);
        this.f79bb.limit(orgLimit);
        to.limit(to.position()).position(to.position() - n);
        return n;
    }

    public int realReadChars() throws IOException {
        checkConverter();
        boolean eof = false;
        if (this.f79bb.remaining() <= 0) {
            int nRead = realReadBytes();
            if (nRead < 0) {
                eof = true;
            }
        }
        if (this.markPos == -1) {
            clear(this.f80cb);
        } else {
            makeSpace(this.f79bb.remaining());
            if (this.f80cb.capacity() - this.f80cb.limit() == 0 && this.f79bb.remaining() != 0) {
                clear(this.f80cb);
                this.markPos = -1;
            }
        }
        this.state = 1;
        this.conv.convert(this.f79bb, this.f80cb, this, eof);
        if (this.f80cb.remaining() == 0 && eof) {
            return -1;
        }
        return this.f80cb.remaining();
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        throwIfClosed();
        if (checkCharBufferEof()) {
            return -1;
        }
        return this.f80cb.get();
    }

    @Override // java.io.Reader
    public int read(char[] cbuf) throws IOException {
        throwIfClosed();
        return read(cbuf, 0, cbuf.length);
    }

    @Override // java.io.Reader
    public int read(char[] cbuf, int off, int len) throws IOException {
        throwIfClosed();
        if (checkCharBufferEof()) {
            return -1;
        }
        int n = Math.min(len, this.f80cb.remaining());
        this.f80cb.get(cbuf, off, n);
        return n;
    }

    @Override // java.io.Reader
    public long skip(long n) throws IOException {
        throwIfClosed();
        if (n < 0) {
            throw new IllegalArgumentException();
        }
        long nRead = 0;
        while (nRead < n) {
            if (this.f80cb.remaining() >= n) {
                this.f80cb.position(this.f80cb.position() + ((int) n));
                nRead = n;
            } else {
                nRead += this.f80cb.remaining();
                this.f80cb.position(this.f80cb.limit());
                int nb = realReadChars();
                if (nb < 0) {
                    break;
                }
            }
        }
        return nRead;
    }

    @Override // java.io.Reader
    public boolean ready() throws IOException {
        throwIfClosed();
        if (this.state == 0) {
            this.state = 1;
        }
        return available() > 0;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader
    public void mark(int readAheadLimit) throws IOException {
        throwIfClosed();
        if (this.f80cb.remaining() <= 0) {
            clear(this.f80cb);
        } else if (this.f80cb.capacity() > 2 * this.size && this.f80cb.remaining() < this.f80cb.position()) {
            this.f80cb.compact();
            this.f80cb.flip();
        }
        this.readLimit = this.f80cb.position() + readAheadLimit + this.size;
        this.markPos = this.f80cb.position();
    }

    @Override // java.io.Reader
    public void reset() throws IOException {
        throwIfClosed();
        if (this.state == 1) {
            if (this.markPos < 0) {
                clear(this.f80cb);
                this.markPos = -1;
                IOException ioe = new IOException();
                this.coyoteRequest.setErrorException(ioe);
                throw ioe;
            }
            this.f80cb.position(this.markPos);
            return;
        }
        clear(this.f79bb);
    }

    private void throwIfClosed() throws IOException {
        if (this.closed) {
            IOException ioe = new IOException(f78sm.getString("inputBuffer.streamClosed"));
            this.coyoteRequest.setErrorException(ioe);
            throw ioe;
        }
    }

    public void checkConverter() throws IOException {
        if (this.conv != null) {
            return;
        }
        Charset charset = null;
        if (this.coyoteRequest != null) {
            charset = this.coyoteRequest.getCharset();
        }
        if (charset == null) {
            charset = Constants.DEFAULT_BODY_CHARSET;
        }
        SynchronizedStack<B2CConverter> stack = encoders.get(charset);
        if (stack == null) {
            encoders.putIfAbsent(charset, new SynchronizedStack<>());
            stack = encoders.get(charset);
        }
        this.conv = stack.pop();
        if (this.conv == null) {
            this.conv = createConverter(charset);
        }
    }

    private static B2CConverter createConverter(Charset charset) throws IOException {
        if (SecurityUtil.isPackageProtectionEnabled()) {
            try {
                return (B2CConverter) AccessController.doPrivileged(new PrivilegedCreateConverter(charset));
            } catch (PrivilegedActionException ex) {
                Exception e = ex.getException();
                if (e instanceof IOException) {
                    throw ((IOException) e);
                }
                throw new IOException(e);
            }
        }
        return new B2CConverter(charset);
    }

    @Override // org.apache.tomcat.util.net.ApplicationBufferHandler
    public void setByteBuffer(ByteBuffer buffer) {
        this.f79bb = buffer;
    }

    @Override // org.apache.tomcat.util.net.ApplicationBufferHandler
    public ByteBuffer getByteBuffer() {
        return this.f79bb;
    }

    @Override // org.apache.tomcat.util.net.ApplicationBufferHandler
    public void expand(int size) {
    }

    private boolean checkByteBufferEof() throws IOException {
        if (this.f79bb.remaining() == 0) {
            int n = realReadBytes();
            if (n < 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean checkCharBufferEof() throws IOException {
        if (this.f80cb.remaining() == 0) {
            int n = realReadChars();
            if (n < 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    private void clear(Buffer buffer) {
        buffer.rewind().limit(0);
    }

    private void makeSpace(int count) {
        int desiredSize = this.f80cb.limit() + count;
        if (desiredSize > this.readLimit) {
            desiredSize = this.readLimit;
        }
        if (desiredSize <= this.f80cb.capacity()) {
            return;
        }
        int newSize = 2 * this.f80cb.capacity();
        if (desiredSize >= newSize) {
            newSize = (2 * this.f80cb.capacity()) + count;
        }
        if (newSize > this.readLimit) {
            newSize = this.readLimit;
        }
        CharBuffer tmp = CharBuffer.allocate(newSize);
        int oldPosition = this.f80cb.position();
        this.f80cb.position(0);
        tmp.put(this.f80cb);
        tmp.flip();
        tmp.position(oldPosition);
        this.f80cb = tmp;
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/connector/InputBuffer$PrivilegedCreateConverter.class */
    private static class PrivilegedCreateConverter implements PrivilegedExceptionAction<B2CConverter> {
        private final Charset charset;

        public PrivilegedCreateConverter(Charset charset) {
            this.charset = charset;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.security.PrivilegedExceptionAction
        public B2CConverter run() throws IOException {
            return new B2CConverter(this.charset);
        }
    }
}
