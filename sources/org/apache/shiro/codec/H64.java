package org.apache.shiro.codec;

import java.io.IOException;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/codec/H64.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-lang-1.13.0.jar:org/apache/shiro/codec/H64.class */
public class H64 {
    private static final char[] itoa64 = "./0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray();

    private static short toShort(byte b) {
        return (short) (b & 255);
    }

    private static int toInt(byte[] bytes, int offset, int numBytes) {
        if (numBytes < 1 || numBytes > 4) {
            throw new IllegalArgumentException("numBytes must be between 1 and 4.");
        }
        int val = toShort(bytes[offset]);
        for (int i = 1; i < numBytes; i++) {
            short s = toShort(bytes[offset + i]);
            switch (i) {
                case 1:
                    val |= s << 8;
                    break;
                case 2:
                    val |= s << 16;
                    break;
                case 3:
                    val |= s << 24;
                    break;
            }
        }
        return val;
    }

    private static void append(Appendable buf, char c) throws IOException {
        try {
            buf.append(c);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to append character to internal buffer.", e);
        }
    }

    private static void encodeAndAppend(int value, Appendable buf, int numChars) throws IOException {
        for (int i = 0; i < numChars; i++) {
            append(buf, itoa64[value & 63]);
            value >>= 6;
        }
    }

    public static String encodeToString(byte[] bytes) throws IOException {
        if (bytes == null || bytes.length == 0) {
            return null;
        }
        StringBuilder buf = new StringBuilder();
        int length = bytes.length;
        int remainder = length % 3;
        int i = 0;
        int last3ByteIndex = length - remainder;
        while (i < last3ByteIndex) {
            int twentyFourBit = toInt(bytes, i, 3);
            encodeAndAppend(twentyFourBit, buf, 4);
            i += 3;
        }
        if (remainder > 0) {
            int a = toInt(bytes, i, remainder);
            encodeAndAppend(a, buf, remainder + 1);
        }
        return buf.toString();
    }
}
