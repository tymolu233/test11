package com.adobe.internal.xmp.impl;

import com.adobe.internal.xmp.XMPException;

/* compiled from: ISO8601Converter.java */
/* renamed from: com.adobe.internal.xmp.impl.ParseState, reason: use source file name */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/xmpcore-6.1.11.jar:com/adobe/internal/xmp/impl/ParseState.class */
class ISO8601Converter2 {
    private String str;
    private int pos = 0;

    public ISO8601Converter2(String str) {
        this.str = str;
    }

    public int length() {
        return this.str.length();
    }

    public boolean hasNext() {
        return this.pos < this.str.length();
    }

    /* renamed from: ch */
    public char m8ch(int index) {
        if (index < this.str.length()) {
            return this.str.charAt(index);
        }
        return (char) 0;
    }

    /* renamed from: ch */
    public char m9ch() {
        if (this.pos < this.str.length()) {
            return this.str.charAt(this.pos);
        }
        return (char) 0;
    }

    public void skip() {
        this.pos++;
    }

    public int pos() {
        return this.pos;
    }

    public int gatherInt(String errorMsg, int maxValue) throws XMPException {
        int value = 0;
        boolean success = false;
        char cM8ch = m8ch(this.pos);
        while (true) {
            char ch2 = cM8ch;
            if ('0' > ch2 || ch2 > '9') {
                break;
            }
            value = (value * 10) + (ch2 - '0');
            success = true;
            this.pos++;
            cM8ch = m8ch(this.pos);
        }
        if (success) {
            if (value > maxValue) {
                return maxValue;
            }
            if (value < 0) {
                return 0;
            }
            return value;
        }
        throw new XMPException(errorMsg, 5);
    }
}
