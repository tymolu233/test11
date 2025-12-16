package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/encryption/RC4Cipher.class */
class RC4Cipher {
    private final int[] salt = new int[256];

    /* renamed from: b */
    private int f447b;

    /* renamed from: c */
    private int f448c;

    RC4Cipher() {
    }

    public void setKey(byte[] key) {
        this.f447b = 0;
        this.f448c = 0;
        if (key.length < 1 || key.length > 32) {
            throw new IllegalArgumentException("number of bytes must be between 1 and 32");
        }
        for (int i = 0; i < this.salt.length; i++) {
            this.salt[i] = i;
        }
        int keyIndex = 0;
        int saltIndex = 0;
        for (int i2 = 0; i2 < this.salt.length; i2++) {
            saltIndex = ((fixByte(key[keyIndex]) + this.salt[i2]) + saltIndex) % 256;
            swap(this.salt, i2, saltIndex);
            keyIndex = (keyIndex + 1) % key.length;
        }
    }

    private static int fixByte(byte aByte) {
        return aByte < 0 ? 256 + aByte : aByte;
    }

    private static void swap(int[] data, int firstIndex, int secondIndex) {
        int tmp = data[firstIndex];
        data[firstIndex] = data[secondIndex];
        data[secondIndex] = tmp;
    }

    public void write(byte aByte, OutputStream output) throws IOException {
        this.f447b = (this.f447b + 1) % 256;
        this.f448c = (this.salt[this.f447b] + this.f448c) % 256;
        swap(this.salt, this.f447b, this.f448c);
        int saltIndex = (this.salt[this.f447b] + this.salt[this.f448c]) % 256;
        output.write(aByte ^ ((byte) this.salt[saltIndex]));
    }

    public void write(byte[] data, OutputStream output) throws IOException {
        for (byte aData : data) {
            write(aData, output);
        }
    }

    public void write(InputStream data, OutputStream output) throws IOException {
        byte[] buffer = new byte[1024];
        while (true) {
            int amountRead = data.read(buffer);
            if (amountRead != -1) {
                write(buffer, 0, amountRead, output);
            } else {
                return;
            }
        }
    }

    public void write(byte[] data, int offset, int len, OutputStream output) throws IOException {
        for (int i = offset; i < offset + len; i++) {
            write(data[i], output);
        }
    }
}
