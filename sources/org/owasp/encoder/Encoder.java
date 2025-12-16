package org.owasp.encoder;

import java.nio.CharBuffer;
import java.nio.charset.CoderResult;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/Encoder.class */
public abstract class Encoder {
    static final char[] HEX = "0123456789abcdef".toCharArray();
    static final int HEX_SHIFT = 4;
    static final int HEX_MASK = 15;

    abstract int maxEncodedLength(int i);

    abstract int firstEncodedOffset(String str, int i, int i2);

    Encoder() {
    }

    public CoderResult encode(CharBuffer input, CharBuffer output, boolean endOfInput) {
        if (input.hasRemaining()) {
            if (input.hasArray() && output.hasArray()) {
                return encodeArrays(input, output, endOfInput);
            }
            return encodeBuffers(input, output, endOfInput);
        }
        return CoderResult.UNDERFLOW;
    }

    CoderResult encodeArrays(CharBuffer input, CharBuffer output, boolean endOfInput) {
        throw new UnsupportedOperationException();
    }

    CoderResult encodeBuffers(CharBuffer input, CharBuffer output, boolean endOfInput) throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }

    static CoderResult overflow(CharBuffer input, int i, CharBuffer output, int j) {
        input.position(i - input.arrayOffset());
        output.position(j - output.arrayOffset());
        return CoderResult.OVERFLOW;
    }

    static CoderResult underflow(CharBuffer input, int i, CharBuffer output, int j) {
        input.position(i - input.arrayOffset());
        output.position(j - output.arrayOffset());
        return CoderResult.UNDERFLOW;
    }
}
