package org.apache.pdfbox.p005io;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/io/RandomAccessOutputStream.class */
public class RandomAccessOutputStream extends OutputStream {
    private final RandomAccessWrite writer;

    public RandomAccessOutputStream(RandomAccessWrite writer) {
        this.writer = writer;
    }

    @Override // java.io.OutputStream
    public void write(byte[] b, int offset, int length) throws IOException {
        this.writer.write(b, offset, length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] b) throws IOException {
        this.writer.write(b);
    }

    @Override // java.io.OutputStream
    public void write(int b) throws IOException {
        this.writer.write(b);
    }
}
