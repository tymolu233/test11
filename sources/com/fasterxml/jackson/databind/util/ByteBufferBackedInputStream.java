package com.fasterxml.jackson.databind.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/jackson-databind-2.13.4.2.jar:com/fasterxml/jackson/databind/util/ByteBufferBackedInputStream.class */
public class ByteBufferBackedInputStream extends InputStream {

    /* renamed from: _b */
    protected final ByteBuffer f54_b;

    public ByteBufferBackedInputStream(ByteBuffer buf) {
        this.f54_b = buf;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f54_b.remaining();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f54_b.hasRemaining()) {
            return this.f54_b.get() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bytes, int off, int len) throws IOException {
        if (!this.f54_b.hasRemaining()) {
            return -1;
        }
        int len2 = Math.min(len, this.f54_b.remaining());
        this.f54_b.get(bytes, off, len2);
        return len2;
    }
}
