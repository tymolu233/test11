package org.owasp.encoder;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/JavaScriptEncoder.class */
class JavaScriptEncoder extends Encoder {
    private final Mode _mode;
    private final boolean _hexEncodeQuotes;
    private final int[] _validMasks;
    private final boolean _asciiOnly;

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/JavaScriptEncoder$Mode.class */
    enum Mode {
        SOURCE,
        ATTRIBUTE,
        BLOCK,
        HTML
    }

    JavaScriptEncoder(Mode mode, boolean asciiOnly) {
        this._mode = mode;
        int[] iArr = new int[4];
        iArr[0] = 0;
        iArr[1] = -133;
        iArr[2] = -268435457;
        iArr[3] = asciiOnly ? Integer.MAX_VALUE : -1;
        this._validMasks = iArr;
        if (mode == Mode.BLOCK || mode == Mode.HTML) {
            int[] iArr2 = this._validMasks;
            iArr2[1] = iArr2[1] & (-40961);
        }
        if (mode != Mode.SOURCE) {
            int[] iArr3 = this._validMasks;
            iArr3[1] = iArr3[1] & (-65);
        }
        this._asciiOnly = asciiOnly;
        this._hexEncodeQuotes = mode == Mode.ATTRIBUTE || mode == Mode.HTML;
    }

    @Override // org.owasp.encoder.Encoder
    int maxEncodedLength(int n) {
        return n * 6;
    }

    @Override // org.owasp.encoder.Encoder
    int firstEncodedOffset(String input, int off, int len) {
        int n = off + len;
        int[] validMasks = this._validMasks;
        for (int i = off; i < n; i++) {
            char ch2 = input.charAt(i);
            if (ch2 < 128) {
                if ((validMasks[ch2 >>> 5] & (1 << ch2)) == 0) {
                    return i;
                }
            } else if (this._asciiOnly || ch2 == 8232 || ch2 == 8233) {
                return i;
            }
        }
        return n;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x027e  */
    @Override // org.owasp.encoder.Encoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.nio.charset.CoderResult encodeArrays(java.nio.CharBuffer r7, java.nio.CharBuffer r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 726
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.owasp.encoder.JavaScriptEncoder.encodeArrays(java.nio.CharBuffer, java.nio.CharBuffer, boolean):java.nio.charset.CoderResult");
    }

    public String toString() {
        return "JavaScriptEncoder(mode=" + this._mode + "," + (this._asciiOnly ? "ASCII" : "UNICODE") + ")";
    }
}
