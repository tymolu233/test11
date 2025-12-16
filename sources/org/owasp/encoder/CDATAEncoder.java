package org.owasp.encoder;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/CDATAEncoder.class */
class CDATAEncoder extends Encoder {
    private static final char[] CDATA_END_ENCODED = "]]]]><![CDATA[>".toCharArray();
    private static final int CDATA_END_ENCODED_LENGTH = 15;
    private static final int CDATA_END_LENGTH = 3;

    CDATAEncoder() {
    }

    @Override // org.owasp.encoder.Encoder
    protected int maxEncodedLength(int n) {
        int worstCase = n / 3;
        int remainder = n % 3;
        return (worstCase * 15) + remainder;
    }

    @Override // org.owasp.encoder.Encoder
    protected int firstEncodedOffset(String input, int off, int len) {
        int n = off + len;
        int i = off;
        while (i < n) {
            char ch2 = input.charAt(i);
            if (ch2 <= '~') {
                if (ch2 != ']') {
                    if (ch2 < ' ' && ch2 != '\n' && ch2 != '\r' && ch2 != '\t') {
                        return i;
                    }
                } else if (i + 1 < n) {
                    if (input.charAt(i + 1) != ']') {
                        continue;
                    } else {
                        while (i + 2 < n && input.charAt(i + 2) == ']') {
                            i++;
                        }
                        if (i + 2 < n) {
                            if (input.charAt(i + 2) == '>') {
                                return i;
                            }
                        } else {
                            return n;
                        }
                    }
                } else {
                    return n;
                }
            } else if (ch2 < 55296) {
                if (ch2 <= 159 && ch2 != 133) {
                    return i;
                }
            } else if (ch2 <= 56319) {
                if (i + 1 < n) {
                    if (Character.isLowSurrogate(input.charAt(i + 1))) {
                        int cp = Character.toCodePoint(ch2, input.charAt(i + 1));
                        if (Unicode.isNonCharacter(cp)) {
                            return i;
                        }
                        i++;
                    } else {
                        return i;
                    }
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

    /* JADX WARN: Code restructure failed: missing block: B:136:0x0333, code lost:
    
        return underflow(r7, r12, r8, r14);
     */
    @Override // org.owasp.encoder.Encoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.nio.charset.CoderResult encodeArrays(java.nio.CharBuffer r7, java.nio.CharBuffer r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 820
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.owasp.encoder.CDATAEncoder.encodeArrays(java.nio.CharBuffer, java.nio.CharBuffer, boolean):java.nio.charset.CoderResult");
    }

    public String toString() {
        return "CDATAEncoder";
    }
}
