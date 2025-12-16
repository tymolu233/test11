package org.owasp.encoder;

import java.nio.CharBuffer;
import java.nio.charset.CoderResult;
import org.springframework.beans.factory.xml.BeanDefinitionParserDelegate;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/ChainedEncoder.class */
class ChainedEncoder extends Encoder {
    final Encoder _first;
    final Encoder _last;
    final CharBuffer _buffer = CharBuffer.allocate(1024);
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !ChainedEncoder.class.desiredAssertionStatus();
    }

    ChainedEncoder(Encoder first, Encoder last) {
        this._first = first;
        this._last = last;
    }

    public String encode(String str) {
        if (str == null) {
            str = BeanDefinitionParserDelegate.NULL_ELEMENT;
        }
        int n = str.length();
        int j = this._first.firstEncodedOffset(str, 0, n);
        if (j == n) {
            return Encode.encode(this._last, str);
        }
        int remaining = n - j;
        int m = j + this._first.maxEncodedLength(n);
        CharBuffer input = CharBuffer.allocate(m);
        str.getChars(0, j, input.array(), 0);
        str.getChars(j, n, input.array(), m - remaining);
        input.limit(m).position(m - remaining);
        CharBuffer tmp = input.duplicate();
        tmp.position(j);
        CoderResult cr = this._first.encode(input, tmp, true);
        if (!$assertionsDisabled && !cr.isUnderflow()) {
            throw new AssertionError("maxEncodedLength was incorrect");
        }
        CharBuffer output = CharBuffer.allocate(this._last.maxEncodedLength(tmp.position()));
        tmp.flip();
        CoderResult cr2 = this._last.encode(tmp, output, true);
        if ($assertionsDisabled || cr2.isUnderflow()) {
            return new String(output.array(), 0, output.position());
        }
        throw new AssertionError("maxEncodedLength was incorrect");
    }

    @Override // org.owasp.encoder.Encoder
    protected int firstEncodedOffset(String input, int off, int len) {
        int i = this._first.firstEncodedOffset(input, off, len);
        return this._last.firstEncodedOffset(input, off, i - off);
    }

    @Override // org.owasp.encoder.Encoder
    protected int maxEncodedLength(int n) {
        return this._last.maxEncodedLength(this._first.maxEncodedLength(n));
    }

    @Override // org.owasp.encoder.Encoder
    public CoderResult encode(CharBuffer input, CharBuffer output, boolean endOfInput) {
        CoderResult cr1;
        CoderResult cr2;
        do {
            cr1 = this._first.encode(input, this._buffer, endOfInput);
            this._buffer.flip();
            cr2 = this._last.encode(this._buffer, output, endOfInput && cr1.isUnderflow());
            this._buffer.compact();
            if (cr2.isOverflow()) {
                return cr2;
            }
        } while (!cr1.isUnderflow());
        return cr2;
    }

    @Override // org.owasp.encoder.Encoder
    protected CoderResult encodeArrays(CharBuffer input, CharBuffer output, boolean endOfInput) {
        return encode(input, output, endOfInput);
    }

    public String toString() {
        return "[" + this._first + "," + this._last + "]";
    }
}
