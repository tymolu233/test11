package com.fasterxml.jackson.databind.util;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/jackson-databind-2.13.4.2.jar:com/fasterxml/jackson/databind/util/ByteBufferBackedOutputStream.class */
public class ByteBufferBackedOutputStream extends OutputStream {

    /* renamed from: _b */
    protected final ByteBuffer f55_b;

    public ByteBufferBackedOutputStream(ByteBuffer buf) {
        this.f55_b = buf;
    }

    @Override // java.io.OutputStream
    public void write(int b) throws IOException {
        this.f55_b.put((byte) b);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bytes, int off, int len) throws IOException {
        this.f55_b.put(bytes, off, len);
    }
}
