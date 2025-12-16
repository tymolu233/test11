package org.apache.shiro.crypto;

import org.apache.shiro.ShiroException;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/crypto/CryptoException.class
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-cipher-1.13.0.jar:org/apache/shiro/crypto/CryptoException.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-core-1.13.0.jar:org/apache/shiro/crypto/CryptoException.class */
public class CryptoException extends ShiroException {
    public CryptoException(String message) {
        super(message);
    }

    public CryptoException(Throwable cause) {
        super(cause);
    }

    public CryptoException(String message, Throwable cause) {
        super(message, cause);
    }
}
