package org.owasp.encoder;

import java.io.IOException;
import java.io.Writer;
import java.nio.CharBuffer;
import java.nio.charset.CoderResult;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/EncodedWriter.class */
public class EncodedWriter extends Writer {
    static final int BUFFER_SIZE = 1024;
    static final int LEFT_OVER_BUFFER = 16;
    private Writer _out;
    private Encoder _encoder;
    private CharBuffer _buffer;
    private boolean _hasLeftOver;
    private CharBuffer _leftOverBuffer;

    public EncodedWriter(Writer out, Encoder encoder) {
        super(out);
        this._buffer = CharBuffer.allocate(1024);
        if (encoder == null) {
            throw new NullPointerException("encoder must not be null");
        }
        this._out = out;
        this._encoder = encoder;
    }

    public EncodedWriter(Writer out, String contextName) throws UnsupportedContextException {
        this(out, Encoders.forName(contextName));
    }

    @Override // java.io.Writer
    public void write(char[] cbuf, int off, int len) throws IOException {
        synchronized (this.lock) {
            CharBuffer input = CharBuffer.wrap(cbuf);
            input.limit(off + len).position(off);
            flushLeftOver(input);
            while (true) {
                CoderResult cr = this._encoder.encode(input, this._buffer, false);
                if (cr.isUnderflow()) {
                    break;
                } else if (cr.isOverflow()) {
                    flushBufferToWriter();
                }
            }
            if (input.hasRemaining()) {
                if (this._leftOverBuffer == null) {
                    this._leftOverBuffer = CharBuffer.allocate(16);
                }
                this._leftOverBuffer.put(input);
                this._hasLeftOver = true;
            }
        }
    }

    private void flushBufferToWriter() throws IOException {
        this._out.write(this._buffer.array(), 0, this._buffer.position());
        this._buffer.clear();
    }

    private void flushLeftOver(CharBuffer input) throws IOException {
        if (!this._hasLeftOver) {
            return;
        }
        while (true) {
            if (input != null && input.hasRemaining()) {
                this._leftOverBuffer.put(input.get());
            }
            this._leftOverBuffer.flip();
            CoderResult cr = this._encoder.encode(this._leftOverBuffer, this._buffer, input == null);
            if (cr.isUnderflow()) {
                if (this._leftOverBuffer.hasRemaining()) {
                    this._leftOverBuffer.compact();
                } else {
                    this._hasLeftOver = false;
                    this._leftOverBuffer.clear();
                    return;
                }
            }
            if (cr.isOverflow()) {
                flushBufferToWriter();
            }
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        synchronized (this.lock) {
            flushBufferToWriter();
            this._out.flush();
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.lock) {
            flushLeftOver(null);
            flushBufferToWriter();
            this._out.close();
        }
    }
}
