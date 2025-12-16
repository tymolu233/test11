package org.apache.shiro.crypto;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/crypto/UnknownAlgorithmException.class
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-cipher-1.13.0.jar:org/apache/shiro/crypto/UnknownAlgorithmException.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-core-1.13.0.jar:org/apache/shiro/crypto/UnknownAlgorithmException.class */
public class UnknownAlgorithmException extends CryptoException {
    public UnknownAlgorithmException(String message) {
        super(message);
    }

    public UnknownAlgorithmException(Throwable cause) {
        super(cause);
    }

    public UnknownAlgorithmException(String message, Throwable cause) {
        super(message, cause);
    }
}
