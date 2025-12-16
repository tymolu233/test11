package org.owasp.encoder;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/ASCIIBits.class */
class ASCIIBits {
    long _lowerMask;
    long _upperMask;

    ASCIIBits() {
    }

    ASCIIBits set(String chars) {
        int n = chars.length();
        for (int i = 0; i < n; i++) {
            char ch2 = chars.charAt(i);
            if (ch2 < '@') {
                this._lowerMask |= 1 << ch2;
            } else {
                this._upperMask |= 1 << ch2;
            }
        }
        return this;
    }

    ASCIIBits clear(String chars) {
        int n = chars.length();
        for (int i = 0; i < n; i++) {
            char ch2 = chars.charAt(i);
            if (ch2 < '@') {
                this._lowerMask &= (1 << ch2) ^ (-1);
            } else {
                this._upperMask &= (1 << ch2) ^ (-1);
            }
        }
        return this;
    }

    ASCIIBits set(int min, int max) {
        int i = min;
        int n = Math.min(max, 63);
        while (i <= n) {
            this._lowerMask |= 1 << i;
            i++;
        }
        while (i <= max) {
            this._upperMask |= 1 << i;
            i++;
        }
        return this;
    }

    ASCIIBits clear(char min, char max) {
        int i = min;
        int n = Math.min((int) max, 63);
        while (i <= n) {
            this._lowerMask &= (1 << i) ^ (-1);
            i++;
        }
        while (i <= max) {
            this._upperMask &= (1 << i) ^ (-1);
            i++;
        }
        return this;
    }
}
