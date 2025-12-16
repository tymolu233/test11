package org.owasp.encoder;

import java.nio.CharBuffer;
import java.nio.charset.CoderResult;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/URIEncoder.class */
class URIEncoder extends Encoder {
    static final int CHARS_0_TO_9 = 10;
    static final int CHARS_A_TO_Z = 26;
    static final int LONG_BITS = 64;
    static final int MAX_ENCODED_CHAR_LENGTH = 9;
    static final int PERCENT_ENCODED_LENGTH = 3;
    static final int MAX_UTF8_2_BYTE = 2047;
    static final int UTF8_2_BYTE_FIRST_MSB = 192;
    static final int UTF8_3_BYTE_FIRST_MSB = 224;
    static final int UTF8_4_BYTE_FIRST_MSB = 240;
    static final int UTF8_BYTE_MSB = 128;
    static final int UTF8_SHIFT = 6;
    static final int UTF8_MASK = 63;
    static final char INVALID_REPLACEMENT_CHARACTER = '-';
    static final char[] UHEX = "0123456789ABCDEF".toCharArray();
    static final long UNRESERVED_MASK_LOW = 288054454291267584L;
    static final long UNRESERVED_MASK_HIGH = 5188146764422578174L;
    static final long RESERVED_MASK_LOW = -6052662140534259712L;
    static final long RESERVED_MASK_HIGH = 671088641;
    private final long _lowMask;
    private final long _highMask;
    private final Mode _mode;

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/URIEncoder$Mode.class */
    public enum Mode {
        COMPONENT(URIEncoder.UNRESERVED_MASK_LOW, URIEncoder.UNRESERVED_MASK_HIGH),
        FULL_URI(-5764607686242992128L, 5188146765093666815L);

        final long _lowMask;
        final long _highMask;

        Mode(long low, long high) {
            this._lowMask = low;
            this._highMask = high;
        }

        long lowMask() {
            return this._lowMask;
        }

        long highMask() {
            return this._highMask;
        }
    }

    URIEncoder() {
        this(Mode.FULL_URI);
    }

    URIEncoder(Mode mode) {
        this._mode = mode;
        this._lowMask = mode.lowMask();
        this._highMask = mode.highMask();
    }

    @Override // org.owasp.encoder.Encoder
    protected int maxEncodedLength(int n) {
        return n * 9;
    }

    @Override // org.owasp.encoder.Encoder
    protected int firstEncodedOffset(String input, int off, int len) {
        int n = off + len;
        for (int i = off; i < n; i++) {
            char ch2 = input.charAt(i);
            if (ch2 <= 127) {
                if (ch2 < '@') {
                    if ((this._lowMask & (1 << ch2)) == 0) {
                        return i;
                    }
                } else {
                    if ((this._highMask & (1 << (ch2 - '@'))) == 0) {
                        return i;
                    }
                }
            } else {
                return i;
            }
        }
        return n;
    }

    @Override // org.owasp.encoder.Encoder
    protected CoderResult encodeArrays(CharBuffer input, CharBuffer output, boolean endOfInput) {
        char[] in = input.array();
        char[] out = output.array();
        int i = input.arrayOffset() + input.position();
        int n = input.arrayOffset() + input.limit();
        int j = output.arrayOffset() + output.position();
        int m = output.arrayOffset() + output.limit();
        while (i < n) {
            char ch2 = in[i];
            if (ch2 <= 127) {
                if (ch2 >= '@' ? (this._highMask & (1 << (ch2 - '@'))) != 0 : (this._lowMask & (1 << ch2)) != 0) {
                    if (j >= m) {
                        return overflow(input, i, output, j);
                    }
                    int i2 = j;
                    j++;
                    out[i2] = ch2;
                } else {
                    if (j + 3 > m) {
                        return overflow(input, i, output, j);
                    }
                    int i3 = j;
                    int j2 = j + 1;
                    out[i3] = '%';
                    int j3 = j2 + 1;
                    out[j2] = UHEX[ch2 >>> 4];
                    j = j3 + 1;
                    out[j3] = UHEX[ch2 & 15];
                }
            } else if (ch2 <= MAX_UTF8_2_BYTE) {
                if (j + 6 > m) {
                    return overflow(input, i, output, j);
                }
                int b1 = 192 | (ch2 >>> 6);
                int i4 = j;
                int j4 = j + 1;
                out[i4] = '%';
                int j5 = j4 + 1;
                out[j4] = UHEX[b1 >>> 4];
                int j6 = j5 + 1;
                out[j5] = UHEX[b1 & 15];
                int b2 = 128 | (ch2 & '?');
                int j7 = j6 + 1;
                out[j6] = '%';
                int j8 = j7 + 1;
                out[j7] = UHEX[b2 >>> 4];
                j = j8 + 1;
                out[j8] = UHEX[b2 & 15];
            } else if (ch2 < 55296 || ch2 > 57343) {
                if (j + 9 > m) {
                    return overflow(input, i, output, j);
                }
                int b12 = 224 | (ch2 >>> '\f');
                int i5 = j;
                int j9 = j + 1;
                out[i5] = '%';
                int j10 = j9 + 1;
                out[j9] = UHEX[b12 >>> 4];
                int j11 = j10 + 1;
                out[j10] = UHEX[b12 & 15];
                int b22 = 128 | ((ch2 >>> 6) & 63);
                int j12 = j11 + 1;
                out[j11] = '%';
                int j13 = j12 + 1;
                out[j12] = UHEX[b22 >>> 4];
                int j14 = j13 + 1;
                out[j13] = UHEX[b22 & 15];
                int b3 = 128 | (ch2 & '?');
                int j15 = j14 + 1;
                out[j14] = '%';
                int j16 = j15 + 1;
                out[j15] = UHEX[b3 >>> 4];
                j = j16 + 1;
                out[j16] = UHEX[b3 & 15];
            } else if (ch2 <= 56319) {
                if (i + 1 < n) {
                    if (Character.isLowSurrogate(in[i + 1])) {
                        if (j + 12 > m) {
                            return overflow(input, i, output, j);
                        }
                        i++;
                        int cp = Character.toCodePoint(ch2, in[i]);
                        int b13 = UTF8_4_BYTE_FIRST_MSB | (cp >>> 18);
                        int i6 = j;
                        int j17 = j + 1;
                        out[i6] = '%';
                        int j18 = j17 + 1;
                        out[j17] = UHEX[b13 >>> 4];
                        int j19 = j18 + 1;
                        out[j18] = UHEX[b13 & 15];
                        int b23 = 128 | ((cp >>> 12) & 63);
                        int j20 = j19 + 1;
                        out[j19] = '%';
                        int j21 = j20 + 1;
                        out[j20] = UHEX[b23 >>> 4];
                        int j22 = j21 + 1;
                        out[j21] = UHEX[b23 & 15];
                        int b32 = 128 | ((cp >>> 6) & 63);
                        int j23 = j22 + 1;
                        out[j22] = '%';
                        int j24 = j23 + 1;
                        out[j23] = UHEX[b32 >>> 4];
                        int j25 = j24 + 1;
                        out[j24] = UHEX[b32 & 15];
                        int b4 = 128 | (cp & 63);
                        int j26 = j25 + 1;
                        out[j25] = '%';
                        int j27 = j26 + 1;
                        out[j26] = UHEX[b4 >>> 4];
                        j = j27 + 1;
                        out[j27] = UHEX[b4 & 15];
                    } else {
                        if (j >= m) {
                            return overflow(input, i, output, j);
                        }
                        int i7 = j;
                        j++;
                        out[i7] = '-';
                    }
                } else {
                    if (!endOfInput) {
                        break;
                    }
                    if (j >= m) {
                        return overflow(input, i, output, j);
                    }
                    int i8 = j;
                    j++;
                    out[i8] = '-';
                }
            } else {
                if (j >= m) {
                    return overflow(input, i, output, j);
                }
                int i9 = j;
                j++;
                out[i9] = '-';
            }
            i++;
        }
        return underflow(input, i, output, j);
    }

    public String toString() {
        return "URIEncoder(mode=" + this._mode + ")";
    }
}
