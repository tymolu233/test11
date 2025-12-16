package org.apache.tomcat.util.net;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import org.apache.tomcat.util.net.NioEndpoint;
import org.apache.tomcat.util.res.StringManager;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/util/net/NioChannel.class */
public class NioChannel implements ByteChannel, ScatteringByteChannel, GatheringByteChannel {
    protected final SocketBufferHandler bufHandler;

    /* renamed from: sc */
    protected SocketChannel f532sc = null;
    protected NioEndpoint.NioSocketWrapper socketWrapper = null;
    private ApplicationBufferHandler appReadBufHandler;

    /* renamed from: sm */
    protected static final StringManager f531sm = StringManager.getManager((Class<?>) NioChannel.class);
    protected static final ByteBuffer emptyBuf = ByteBuffer.allocate(0);
    static final NioChannel CLOSED_NIO_CHANNEL = new NioChannel(SocketBufferHandler.EMPTY) { // from class: org.apache.tomcat.util.net.NioChannel.1
        C03931(SocketBufferHandler bufHandler) {
            super(bufHandler);
        }

        @Override // org.apache.tomcat.util.net.NioChannel, java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // org.apache.tomcat.util.net.NioChannel, java.nio.channels.Channel
        public boolean isOpen() {
            return false;
        }

        @Override // org.apache.tomcat.util.net.NioChannel
        public void reset(SocketChannel channel, NioEndpoint.NioSocketWrapper socketWrapper) throws IOException {
        }

        @Override // org.apache.tomcat.util.net.NioChannel
        public void free() {
        }

        @Override // org.apache.tomcat.util.net.NioChannel
        protected ApplicationBufferHandler getAppReadBufHandler() {
            return ApplicationBufferHandler.EMPTY;
        }

        @Override // org.apache.tomcat.util.net.NioChannel
        public void setAppReadBufHandler(ApplicationBufferHandler handler) {
        }

        @Override // org.apache.tomcat.util.net.NioChannel, java.nio.channels.ReadableByteChannel
        public int read(ByteBuffer dst) throws IOException {
            return -1;
        }

        @Override // org.apache.tomcat.util.net.NioChannel, java.nio.channels.ScatteringByteChannel
        public long read(ByteBuffer[] dsts, int offset, int length) throws IOException {
            return -1L;
        }

        @Override // org.apache.tomcat.util.net.NioChannel, java.nio.channels.WritableByteChannel
        public int write(ByteBuffer src) throws IOException {
            checkInterruptStatus();
            return -1;
        }

        @Override // org.apache.tomcat.util.net.NioChannel, java.nio.channels.GatheringByteChannel
        public long write(ByteBuffer[] srcs, int offset, int length) throws IOException {
            return -1L;
        }

        @Override // org.apache.tomcat.util.net.NioChannel
        public String toString() {
            return "Closed NioChannel";
        }
    };

    public NioChannel(SocketBufferHandler bufHandler) {
        this.bufHandler = bufHandler;
    }

    public void reset(SocketChannel channel, NioEndpoint.NioSocketWrapper socketWrapper) throws IOException {
        this.f532sc = channel;
        this.socketWrapper = socketWrapper;
        this.bufHandler.reset();
    }

    NioEndpoint.NioSocketWrapper getSocketWrapper() {
        return this.socketWrapper;
    }

    public void free() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.bufHandler.free();
    }

    public boolean flush(boolean block, Selector s, long timeout) throws IOException {
        return true;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f532sc.close();
    }

    public void close(boolean force) throws IOException {
        if (isOpen() || force) {
            close();
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f532sc.isOpen();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer src) throws IOException {
        checkInterruptStatus();
        return this.f532sc.write(src);
    }

    @Override // java.nio.channels.GatheringByteChannel
    public long write(ByteBuffer[] srcs) throws IOException {
        return write(srcs, 0, srcs.length);
    }

    @Override // java.nio.channels.GatheringByteChannel
    public long write(ByteBuffer[] srcs, int offset, int length) throws IOException {
        checkInterruptStatus();
        return this.f532sc.write(srcs, offset, length);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer dst) throws IOException {
        return this.f532sc.read(dst);
    }

    @Override // java.nio.channels.ScatteringByteChannel
    public long read(ByteBuffer[] dsts) throws IOException {
        return read(dsts, 0, dsts.length);
    }

    @Override // java.nio.channels.ScatteringByteChannel
    public long read(ByteBuffer[] dsts, int offset, int length) throws IOException {
        return this.f532sc.read(dsts, offset, length);
    }

    public SocketBufferHandler getBufHandler() {
        return this.bufHandler;
    }

    public SocketChannel getIOChannel() {
        return this.f532sc;
    }

    public boolean isClosing() {
        return false;
    }

    public boolean isHandshakeComplete() {
        return true;
    }

    public int handshake(boolean read, boolean write) throws IOException {
        return 0;
    }

    public String toString() {
        return super.toString() + ":" + this.f532sc.toString();
    }

    public int getOutboundRemaining() {
        return 0;
    }

    public boolean flushOutbound() throws IOException {
        return false;
    }

    protected void checkInterruptStatus() throws IOException {
        if (Thread.interrupted()) {
            throw new IOException(f531sm.getString("channel.nio.interrupted"));
        }
    }

    public void setAppReadBufHandler(ApplicationBufferHandler handler) {
        this.appReadBufHandler = handler;
    }

    protected ApplicationBufferHandler getAppReadBufHandler() {
        return this.appReadBufHandler;
    }

    /* renamed from: org.apache.tomcat.util.net.NioChannel$1 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/util/net/NioChannel$1.class */
    class C03931 extends NioChannel {
        C03931(SocketBufferHandler bufHandler) {
            super(bufHandler);
        }

        @Override // org.apache.tomcat.util.net.NioChannel, java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // org.apache.tomcat.util.net.NioChannel, java.nio.channels.Channel
        public boolean isOpen() {
            return false;
        }

        @Override // org.apache.tomcat.util.net.NioChannel
        public void reset(SocketChannel channel, NioEndpoint.NioSocketWrapper socketWrapper) throws IOException {
        }

        @Override // org.apache.tomcat.util.net.NioChannel
        public void free() {
        }

        @Override // org.apache.tomcat.util.net.NioChannel
        protected ApplicationBufferHandler getAppReadBufHandler() {
            return ApplicationBufferHandler.EMPTY;
        }

        @Override // org.apache.tomcat.util.net.NioChannel
        public void setAppReadBufHandler(ApplicationBufferHandler handler) {
        }

        @Override // org.apache.tomcat.util.net.NioChannel, java.nio.channels.ReadableByteChannel
        public int read(ByteBuffer dst) throws IOException {
            return -1;
        }

        @Override // org.apache.tomcat.util.net.NioChannel, java.nio.channels.ScatteringByteChannel
        public long read(ByteBuffer[] dsts, int offset, int length) throws IOException {
            return -1L;
        }

        @Override // org.apache.tomcat.util.net.NioChannel, java.nio.channels.WritableByteChannel
        public int write(ByteBuffer src) throws IOException {
            checkInterruptStatus();
            return -1;
        }

        @Override // org.apache.tomcat.util.net.NioChannel, java.nio.channels.GatheringByteChannel
        public long write(ByteBuffer[] srcs, int offset, int length) throws IOException {
            return -1L;
        }

        @Override // org.apache.tomcat.util.net.NioChannel
        public String toString() {
            return "Closed NioChannel";
        }
    }
}
