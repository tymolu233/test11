package org.apache.shiro.crypto;

import java.io.InputStream;
import java.io.OutputStream;
import org.apache.shiro.util.ByteSource;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/crypto/CipherService.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-cipher-1.13.0.jar:org/apache/shiro/crypto/CipherService.class */
public interface CipherService {
    ByteSource decrypt(byte[] bArr, byte[] bArr2) throws CryptoException;

    void decrypt(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws CryptoException;

    ByteSource encrypt(byte[] bArr, byte[] bArr2) throws CryptoException;

    void encrypt(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws CryptoException;
}
