package org.owasp.encoder;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/CSSEncoder.class */
class CSSEncoder extends Encoder {
    static final int LONG_BITS = 64;
    static final int HEX_ENCODED_LENGTH = 4;
    static final char INVALID_REPLACEMENT_CHARACTER = '_';
    final long _lowMask;
    final long _highMask;
    final Mode _mode;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !CSSEncoder.class.desiredAssertionStatus();
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/CSSEncoder$Mode.class */
    enum Mode {
        STRING(new ASCIIBits().set(32, 126).clear("\"'<&/\\>")),
        URL(new ASCIIBits().set("!#$%").set(42, 91).set(93, 126).clear("/<>"));

        private final long _lowMask;
        private final long _highMask;

        Mode(ASCIIBits bits) {
            this._lowMask = bits._lowerMask;
            this._highMask = bits._upperMask;
        }

        long lowMask() {
            return this._lowMask;
        }

        long highMask() {
            return this._highMask;
        }
    }

    CSSEncoder(Mode mode) {
        this._mode = mode;
        this._lowMask = mode.lowMask();
        this._highMask = mode.highMask();
    }

    @Override // org.owasp.encoder.Encoder
    protected int maxEncodedLength(int n) {
        return 4 * n;
    }

    @Override // org.owasp.encoder.Encoder
    protected int firstEncodedOffset(String input, int off, int len) {
        int n = off + len;
        int i = off;
        while (i < n) {
            char ch2 = input.charAt(i);
            if (ch2 < 128) {
                if ((ch2 < '@' ? this._lowMask & (1 << ch2) : this._highMask & (1 << (ch2 - '@'))) != 0) {
                    i++;
                } else {
                    return i;
                }
            } else if ((ch2 > 159 && ch2 < 8232) || ch2 > 8233) {
                if (ch2 >= 55296 && ch2 <= 57343) {
                    if (ch2 <= 56319) {
                        if (i + 1 < n) {
                            if (Character.isLowSurrogate(input.charAt(i + 1))) {
                                i++;
                            } else {
                                return i;
                            }
                        } else {
                            return i;
                        }
                    } else {
                        return i;
                    }
                }
                i++;
            } else {
                return i;
            }
        }
        return n;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0210 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x021a  */
    @Override // org.owasp.encoder.Encoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.nio.charset.CoderResult encodeArrays(java.nio.CharBuffer r8, java.nio.CharBuffer r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.owasp.encoder.CSSEncoder.encodeArrays(java.nio.CharBuffer, java.nio.CharBuffer, boolean):java.nio.charset.CoderResult");
    }

    public String toString() {
        return "CSSEncoder(mode=" + this._mode + ")";
    }
}
