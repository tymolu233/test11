package org.owasp.encoder;

import java.nio.CharBuffer;
import java.nio.charset.CoderResult;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/XMLCommentEncoder.class */
class XMLCommentEncoder extends Encoder {
    static final char HYPHEN_REPLACEMENT = '~';

    XMLCommentEncoder() {
    }

    @Override // org.owasp.encoder.Encoder
    protected int maxEncodedLength(int n) {
        return n;
    }

    @Override // org.owasp.encoder.Encoder
    protected int firstEncodedOffset(String input, int off, int len) {
        int n = off + len;
        int i = off;
        while (i < n) {
            char ch2 = input.charAt(i);
            if (ch2 <= '~') {
                if (ch2 == '-') {
                    if (i + 1 < n) {
                        if (input.charAt(i + 1) == '-') {
                            return i;
                        }
                    } else {
                        return i;
                    }
                } else if (ch2 < ' ' && ch2 != '\n' && ch2 != '\r' && ch2 != '\t') {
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
            if (ch2 <= '~') {
                if (ch2 == '-') {
                    if (i + 1 < n) {
                        if (in[i + 1] == '-') {
                            if (j + 1 >= m) {
                                return overflow(input, i, output, j);
                            }
                            int i2 = j;
                            int j2 = j + 1;
                            out[i2] = '-';
                            j = j2 + 1;
                            out[j2] = '~';
                            i++;
                        } else {
                            if (j >= m) {
                                return overflow(input, i, output, j);
                            }
                            int i3 = j;
                            j++;
                            out[i3] = '-';
                        }
                    } else {
                        if (!endOfInput) {
                            break;
                        }
                        if (j >= m) {
                            return overflow(input, i, output, j);
                        }
                        int i4 = j;
                        j++;
                        out[i4] = '~';
                    }
                } else if (ch2 > ' ' || ch2 == '\n' || ch2 == '\r' || ch2 == '\t') {
                    if (j >= m) {
                        return overflow(input, i, output, j);
                    }
                    int i5 = j;
                    j++;
                    out[i5] = ch2;
                } else {
                    if (j >= m) {
                        return overflow(input, i, output, j);
                    }
                    int i6 = j;
                    j++;
                    out[i6] = ' ';
                }
                i++;
            } else {
                if (ch2 < 55296) {
                    if (j >= m) {
                        return overflow(input, i, output, j);
                    }
                    if (ch2 > 159 || ch2 == 133) {
                        int i7 = j;
                        j++;
                        out[i7] = ch2;
                    } else {
                        int i8 = j;
                        j++;
                        out[i8] = ' ';
                    }
                } else if (ch2 <= 56319) {
                    if (i + 1 < n) {
                        if (Character.isLowSurrogate(in[i + 1])) {
                            int cp = Character.toCodePoint(ch2, in[i + 1]);
                            if (Unicode.isNonCharacter(cp)) {
                                if (j >= m) {
                                    return overflow(input, i, output, j);
                                }
                                int i9 = j;
                                j++;
                                out[i9] = ' ';
                                i++;
                            } else {
                                if (j + 1 >= m) {
                                    return overflow(input, i, output, j);
                                }
                                int i10 = j;
                                int j3 = j + 1;
                                out[i10] = ch2;
                                j = j3 + 1;
                                i++;
                                out[j3] = in[i];
                            }
                        } else {
                            if (j >= m) {
                                return overflow(input, i, output, j);
                            }
                            int i11 = j;
                            j++;
                            out[i11] = ' ';
                        }
                    } else {
                        if (!endOfInput) {
                            break;
                        }
                        if (j >= m) {
                            return overflow(input, i, output, j);
                        }
                        int i12 = j;
                        j++;
                        out[i12] = ' ';
                    }
                } else if (ch2 <= 57343 || ch2 > 65533 || (64976 <= ch2 && ch2 <= 65007)) {
                    if (j >= m) {
                        return overflow(input, i, output, j);
                    }
                    int i13 = j;
                    j++;
                    out[i13] = ' ';
                } else {
                    if (j >= m) {
                        return overflow(input, i, output, j);
                    }
                    int i14 = j;
                    j++;
                    out[i14] = ch2;
                }
                i++;
            }
        }
        return underflow(input, i, output, j);
    }

    public String toString() {
        return "XMLCommentEncoder";
    }
}
