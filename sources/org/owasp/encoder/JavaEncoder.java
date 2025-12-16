package org.owasp.encoder;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/JavaEncoder.class */
class JavaEncoder extends Encoder {
    static final int U_ESCAPE_LENGTH = 6;
    static final int OCT_ESCAPE_LENGTH = 4;
    static final int OCT_SHIFT = 3;
    static final int OCT_MASK = 7;

    JavaEncoder() {
    }

    @Override // org.owasp.encoder.Encoder
    protected int maxEncodedLength(int n) {
        return n * 6;
    }

    @Override // org.owasp.encoder.Encoder
    protected int firstEncodedOffset(String input, int off, int len) {
        int n = off + len;
        for (int i = off; i < n; i++) {
            char ch2 = input.charAt(i);
            if (ch2 >= ' ' && ch2 <= '~') {
                if (ch2 == '\\' || ch2 == '\'' || ch2 == '\"') {
                    return i;
                }
            } else {
                return i;
            }
        }
        return n;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x025c  */
    @Override // org.owasp.encoder.Encoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.nio.charset.CoderResult encodeArrays(java.nio.CharBuffer r7, java.nio.CharBuffer r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 818
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.owasp.encoder.JavaEncoder.encodeArrays(java.nio.CharBuffer, java.nio.CharBuffer, boolean):java.nio.charset.CoderResult");
    }
}
