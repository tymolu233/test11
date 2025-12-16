package org.owasp.encoder;

import java.nio.CharBuffer;
import java.nio.charset.CoderResult;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/XMLEncoder.class */
class XMLEncoder extends Encoder {
    private static final long BASE_VALID_MASK = 9728;
    static final int MAX_ENCODED_CHAR_LENGTH = 5;
    static final int AMP_LENGTH = 5;
    static final int LT_LENGTH = 4;
    static final int GT_LENGTH = 4;
    static final int APOS_LENGTH = 5;
    static final int QUOT_LENGTH = 5;
    static final char INVALID_CHARACTER_REPLACEMENT = ' ';
    private final long _validMask;
    private final Mode _mode;

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/XMLEncoder$Mode.class */
    enum Mode {
        ALL("&<>'\""),
        CONTENT("&<>"),
        ATTRIBUTE("&<'\""),
        SINGLE_QUOTED_ATTRIBUTE("&<'"),
        DOUBLE_QUOTED_ATTRIBUTE("&<\"");

        private final long _validMask;

        Mode(String encodedChars) {
            long encodeMask = 0;
            int n = encodedChars.length();
            for (int i = 0; i < n; i++) {
                encodeMask |= 1 << encodedChars.charAt(i);
            }
            this._validMask = XMLEncoder.BASE_VALID_MASK | ((-4294967296L) & (encodeMask ^ (-1)));
        }

        long validMask() {
            return this._validMask;
        }
    }

    XMLEncoder() {
        this(Mode.ALL);
    }

    XMLEncoder(Mode mode) {
        this._mode = mode;
        this._validMask = mode.validMask();
    }

    @Override // org.owasp.encoder.Encoder
    public int maxEncodedLength(int n) {
        return n * 5;
    }

    @Override // org.owasp.encoder.Encoder
    public int firstEncodedOffset(String input, int off, int len) {
        int n = off + len;
        int i = off;
        while (i < n) {
            char ch2 = input.charAt(i);
            if (ch2 < 127) {
                if (ch2 <= '>' && (this._validMask & (1 << ch2)) == 0) {
                    return i;
                }
            } else if (ch2 < 55296) {
                if (ch2 <= 159 && ch2 != 133) {
                    return i;
                }
            } else if (ch2 <= 56319) {
                if (i + 1 < n && Character.isLowSurrogate(input.charAt(i + 1))) {
                    int cp = Character.toCodePoint(ch2, input.charAt(i + 1));
                    if (Unicode.isNonCharacter(cp)) {
                        return i;
                    }
                    i++;
                } else {
                    return i;
                }
            } else if (ch2 <= 57343 || ch2 > 65533 || (64976 <= ch2 && ch2 <= 65007)) {
                return i;
            }
            i++;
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
            if (ch2 < 127) {
                if (ch2 > '>' || (this._validMask & (1 << ch2)) != 0) {
                    if (j >= m) {
                        return overflow(input, i, output, j);
                    }
                    int i2 = j;
                    j++;
                    out[i2] = ch2;
                } else {
                    switch (ch2) {
                        case '\"':
                            if (j + 5 > m) {
                                return overflow(input, i, output, j);
                            }
                            int i3 = j;
                            int j2 = j + 1;
                            out[i3] = '&';
                            int j3 = j2 + 1;
                            out[j2] = '#';
                            int j4 = j3 + 1;
                            out[j3] = '3';
                            int j5 = j4 + 1;
                            out[j4] = '4';
                            j = j5 + 1;
                            out[j5] = ';';
                            break;
                        case '&':
                            if (j + 5 > m) {
                                return overflow(input, i, output, j);
                            }
                            int i4 = j;
                            int j6 = j + 1;
                            out[i4] = '&';
                            int j7 = j6 + 1;
                            out[j6] = 'a';
                            int j8 = j7 + 1;
                            out[j7] = 'm';
                            int j9 = j8 + 1;
                            out[j8] = 'p';
                            j = j9 + 1;
                            out[j9] = ';';
                            break;
                        case '\'':
                            if (j + 5 > m) {
                                return overflow(input, i, output, j);
                            }
                            int i5 = j;
                            int j10 = j + 1;
                            out[i5] = '&';
                            int j11 = j10 + 1;
                            out[j10] = '#';
                            int j12 = j11 + 1;
                            out[j11] = '3';
                            int j13 = j12 + 1;
                            out[j12] = '9';
                            j = j13 + 1;
                            out[j13] = ';';
                            break;
                        case '<':
                            if (j + 4 > m) {
                                return overflow(input, i, output, j);
                            }
                            int i6 = j;
                            int j14 = j + 1;
                            out[i6] = '&';
                            int j15 = j14 + 1;
                            out[j14] = 'l';
                            int j16 = j15 + 1;
                            out[j15] = 't';
                            j = j16 + 1;
                            out[j16] = ';';
                            break;
                        case '>':
                            if (j + 4 > m) {
                                return overflow(input, i, output, j);
                            }
                            int i7 = j;
                            int j17 = j + 1;
                            out[i7] = '&';
                            int j18 = j17 + 1;
                            out[j17] = 'g';
                            int j19 = j18 + 1;
                            out[j18] = 't';
                            j = j19 + 1;
                            out[j19] = ';';
                            break;
                        default:
                            if (j >= m) {
                                return overflow(input, i, output, j);
                            }
                            int i8 = j;
                            j++;
                            out[i8] = ' ';
                            break;
                    }
                }
            } else if (ch2 < 55296) {
                if (j >= m) {
                    return overflow(input, i, output, j);
                }
                if (ch2 > 159 || ch2 == 133) {
                    int i9 = j;
                    j++;
                    out[i9] = ch2;
                } else {
                    int i10 = j;
                    j++;
                    out[i10] = ' ';
                }
            } else if (ch2 <= 56319) {
                if (i + 1 < n) {
                    if (Character.isLowSurrogate(in[i + 1])) {
                        int cp = Character.toCodePoint(ch2, in[i + 1]);
                        if (Unicode.isNonCharacter(cp)) {
                            if (j >= m) {
                                return overflow(input, i, output, j);
                            }
                            int i11 = j;
                            j++;
                            out[i11] = ' ';
                            i++;
                        } else {
                            if (j + 1 >= m) {
                                return overflow(input, i, output, j);
                            }
                            int i12 = j;
                            int j20 = j + 1;
                            out[i12] = ch2;
                            j = j20 + 1;
                            i++;
                            out[j20] = in[i];
                        }
                    } else {
                        if (j >= m) {
                            return overflow(input, i, output, j);
                        }
                        int i13 = j;
                        j++;
                        out[i13] = ' ';
                    }
                } else if (endOfInput) {
                    if (j >= m) {
                        return overflow(input, i, output, j);
                    }
                    int i14 = j;
                    j++;
                    out[i14] = ' ';
                } else {
                    return underflow(input, i, output, j);
                }
            } else if (ch2 <= 57343 || ch2 > 65533 || (64976 <= ch2 && ch2 <= 65007)) {
                if (j >= m) {
                    return overflow(input, i, output, j);
                }
                int i15 = j;
                j++;
                out[i15] = ' ';
            } else {
                if (j >= m) {
                    return overflow(input, i, output, j);
                }
                int i16 = j;
                j++;
                out[i16] = ch2;
            }
            i++;
        }
        return underflow(input, i, output, j);
    }

    public String toString() {
        return "XMLEncoder(" + this._mode + ")";
    }
}
