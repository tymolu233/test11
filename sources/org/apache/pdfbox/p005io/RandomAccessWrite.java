package org.apache.pdfbox.p005io;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/io/RandomAccessWrite.class */
public interface RandomAccessWrite extends Closeable {
    void write(int i) throws IOException;

    void write(byte[] bArr) throws IOException;

    void write(byte[] bArr, int i, int i2) throws IOException;

    void clear() throws IOException;
}
