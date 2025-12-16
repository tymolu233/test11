package org.owasp.encoder;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/HTMLEncoder.class */
class HTMLEncoder extends Encoder {
    private static final int ENCODE_AFFIX_CHAR_COUNT = 3;
    private static final char[] TAB = "&#9;".toCharArray();
    private static final char[] AMP = "&amp;".toCharArray();

    /* renamed from: LT */
    private static final char[] f639LT = "&lt;".toCharArray();

    /* renamed from: GT */
    private static final char[] f640GT = "&gt;".toCharArray();

    HTMLEncoder() {
    }

    @Override // org.owasp.encoder.Encoder
    int maxEncodedLength(int n) {
        return n * 7;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0264  */
    @Override // org.owasp.encoder.Encoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    int firstEncodedOffset(java.lang.String r6, int r7, int r8) {
        /*
            r5 = this;
            r0 = r7
            r1 = r8
            int r0 = r0 + r1
            r9 = r0
            r0 = r7
            r10 = r0
        L8:
            r0 = r10
            r1 = r9
            if (r0 >= r1) goto L2a8
            r0 = r6
            r1 = r10
            char r0 = r0.charAt(r1)
            r11 = r0
            r0 = r11
            switch(r0) {
                case 9: goto L21c;
                case 10: goto L21c;
                case 11: goto L222;
                case 12: goto L21c;
                case 13: goto L21c;
                case 14: goto L222;
                case 15: goto L222;
                case 16: goto L222;
                case 17: goto L222;
                case 18: goto L222;
                case 19: goto L222;
                case 20: goto L222;
                case 21: goto L222;
                case 22: goto L222;
                case 23: goto L222;
                case 24: goto L222;
                case 25: goto L222;
                case 26: goto L222;
                case 27: goto L222;
                case 28: goto L222;
                case 29: goto L222;
                case 30: goto L222;
                case 31: goto L222;
                case 32: goto L21c;
                case 33: goto L21f;
                case 34: goto L21c;
                case 35: goto L21f;
                case 36: goto L21f;
                case 37: goto L21f;
                case 38: goto L21c;
                case 39: goto L21c;
                case 40: goto L21f;
                case 41: goto L21f;
                case 42: goto L21f;
                case 43: goto L21f;
                case 44: goto L21f;
                case 45: goto L21f;
                case 46: goto L21f;
                case 47: goto L21c;
                case 48: goto L21f;
                case 49: goto L21f;
                case 50: goto L21f;
                case 51: goto L21f;
                case 52: goto L21f;
                case 53: goto L21f;
                case 54: goto L21f;
                case 55: goto L21f;
                case 56: goto L21f;
                case 57: goto L21f;
                case 58: goto L21f;
                case 59: goto L21f;
                case 60: goto L21c;
                case 61: goto L21c;
                case 62: goto L21c;
                case 63: goto L21f;
                case 64: goto L21f;
                case 65: goto L21f;
                case 66: goto L21f;
                case 67: goto L21f;
                case 68: goto L21f;
                case 69: goto L21f;
                case 70: goto L21f;
                case 71: goto L21f;
                case 72: goto L21f;
                case 73: goto L21f;
                case 74: goto L21f;
                case 75: goto L21f;
                case 76: goto L21f;
                case 77: goto L21f;
                case 78: goto L21f;
                case 79: goto L21f;
                case 80: goto L21f;
                case 81: goto L21f;
                case 82: goto L21f;
                case 83: goto L21f;
                case 84: goto L21f;
                case 85: goto L21f;
                case 86: goto L21f;
                case 87: goto L21f;
                case 88: goto L21f;
                case 89: goto L21f;
                case 90: goto L21f;
                case 91: goto L21f;
                case 92: goto L21f;
                case 93: goto L21f;
                case 94: goto L21f;
                case 95: goto L21f;
                case 96: goto L21c;
                case 97: goto L21f;
                case 98: goto L21f;
                case 99: goto L21f;
                case 100: goto L21f;
                case 101: goto L21f;
                case 102: goto L21f;
                case 103: goto L21f;
                case 104: goto L21f;
                case 105: goto L21f;
                case 106: goto L21f;
                case 107: goto L21f;
                case 108: goto L21f;
                case 109: goto L21f;
                case 110: goto L21f;
                case 111: goto L21f;
                case 112: goto L21f;
                case 113: goto L21f;
                case 114: goto L21f;
                case 115: goto L21f;
                case 116: goto L21f;
                case 117: goto L21f;
                case 118: goto L21f;
                case 119: goto L21f;
                case 120: goto L21f;
                case 121: goto L21f;
                case 122: goto L21f;
                case 123: goto L21f;
                case 124: goto L21f;
                case 125: goto L21f;
                case 126: goto L21f;
                case 127: goto L222;
                case 128: goto L222;
                case 129: goto L222;
                case 130: goto L222;
                case 131: goto L222;
                case 132: goto L222;
                case 133: goto L21c;
                default: goto L222;
            }
        L21c:
            r0 = r10
            return r0
        L21f:
            goto L2a2
        L222:
            r0 = r11
            boolean r0 = java.lang.Character.isHighSurrogate(r0)
            if (r0 == 0) goto L264
            r0 = r10
            r1 = 1
            int r0 = r0 + r1
            r1 = r9
            if (r0 >= r1) goto L261
            r0 = r6
            r1 = r10
            r2 = 1
            int r1 = r1 + r2
            char r0 = r0.charAt(r1)
            boolean r0 = java.lang.Character.isLowSurrogate(r0)
            if (r0 == 0) goto L264
            r0 = r11
            r1 = r6
            r2 = r10
            r3 = 1
            int r2 = r2 + r3
            char r1 = r1.charAt(r2)
            int r0 = java.lang.Character.toCodePoint(r0, r1)
            r12 = r0
            r0 = r12
            boolean r0 = org.owasp.encoder.Unicode.isNonCharacter(r0)
            if (r0 == 0) goto L25b
            r0 = r10
            return r0
        L25b:
            int r10 = r10 + 1
            goto L2a2
        L261:
            r0 = r10
            return r0
        L264:
            r0 = r11
            r1 = 159(0x9f, float:2.23E-43)
            if (r0 <= r1) goto L29f
            r0 = 55296(0xd800, float:7.7486E-41)
            r1 = r11
            if (r0 > r1) goto L27a
            r0 = r11
            r1 = 57343(0xdfff, float:8.0355E-41)
            if (r0 <= r1) goto L29f
        L27a:
            r0 = r11
            r1 = 65533(0xfffd, float:9.1831E-41)
            if (r0 > r1) goto L29f
            r0 = 64976(0xfdd0, float:9.1051E-41)
            r1 = r11
            if (r0 > r1) goto L28f
            r0 = r11
            r1 = 65007(0xfdef, float:9.1094E-41)
            if (r0 <= r1) goto L29f
        L28f:
            r0 = r11
            r1 = 8232(0x2028, float:1.1535E-41)
            if (r0 == r1) goto L29f
            r0 = r11
            r1 = 8233(0x2029, float:1.1537E-41)
            if (r0 != r1) goto L2a2
        L29f:
            r0 = r10
            return r0
        L2a2:
            int r10 = r10 + 1
            goto L8
        L2a8:
            r0 = r9
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.owasp.encoder.HTMLEncoder.firstEncodedOffset(java.lang.String, int, int):int");
    }

    static int append(char[] src, char[] out, int j) {
        System.arraycopy(src, 0, out, j, src.length);
        return j + src.length;
    }

    static int encode(int codePoint, char[] out, int j) {
        int j2 = j + 1;
        out[j] = '&';
        int j3 = j2 + 1;
        out[j2] = '#';
        if (codePoint >= 1000) {
            j3++;
            out[j3] = (char) (((codePoint / 1000) % 10) + 48);
        }
        if (codePoint >= 100) {
            int i = j3;
            j3++;
            out[i] = (char) (((codePoint / 100) % 10) + 48);
        }
        if (codePoint >= 10) {
            int i2 = j3;
            j3++;
            out[i2] = (char) (((codePoint / 10) % 10) + 48);
        }
        int i3 = j3;
        int j4 = j3 + 1;
        out[i3] = (char) ((codePoint % 10) + 48);
        int j5 = j4 + 1;
        out[j4] = ';';
        return j5;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x03d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x03de  */
    @Override // org.owasp.encoder.Encoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    java.nio.charset.CoderResult encodeArrays(java.nio.CharBuffer r6, java.nio.CharBuffer r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 1122
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.owasp.encoder.HTMLEncoder.encodeArrays(java.nio.CharBuffer, java.nio.CharBuffer, boolean):java.nio.charset.CoderResult");
    }
}
