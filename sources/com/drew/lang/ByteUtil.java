package com.drew.lang;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/lang/ByteUtil.class */
public class ByteUtil {
    public static int getInt16(byte[] buffer, int offset, boolean bigEndian) {
        if (bigEndian) {
            return ((buffer[offset] & 255) << 8) | (buffer[offset + 1] & 255);
        }
        return (buffer[offset] & 255) | ((buffer[offset + 1] & 255) << 8);
    }

    public static int getInt32(byte[] buffer, int offset, boolean bigEndian) {
        if (bigEndian) {
            return ((buffer[offset] & 255) << 24) | ((buffer[offset + 1] & 255) << 16) | ((buffer[offset + 2] & 255) << 8) | (buffer[offset + 3] & 255);
        }
        return (buffer[offset] & 255) | ((buffer[offset + 1] & 255) << 8) | ((buffer[offset + 2] & 255) << 16) | ((buffer[offset + 3] & 255) << 24);
    }

    public static long getLong64(byte[] buffer, int offset, boolean bigEndian) {
        if (bigEndian) {
            return ((buffer[offset] & 255) << 56) | ((buffer[offset + 1] & 255) << 48) | ((buffer[offset + 2] & 255) << 40) | ((buffer[offset + 3] & 255) << 32) | ((buffer[offset + 4] & 255) << 24) | ((buffer[offset + 5] & 255) << 16) | ((buffer[offset + 6] & 255) << 8) | (buffer[offset + 7] & 255);
        }
        return (buffer[offset] & 255) | ((buffer[offset + 1] & 255) << 8) | ((buffer[offset + 2] & 255) << 16) | ((buffer[offset + 3] & 255) << 24) | ((buffer[offset + 4] & 255) << 32) | ((buffer[offset + 5] & 255) << 40) | ((buffer[offset + 6] & 255) << 48) | ((buffer[offset + 7] & 255) << 56);
    }
}
