package org.apache.shiro.crypto;

import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.KeyGenerator;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/crypto/AbstractSymmetricCipherService.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-cipher-1.13.0.jar:org/apache/shiro/crypto/AbstractSymmetricCipherService.class */
public abstract class AbstractSymmetricCipherService extends JcaCipherService {
    protected AbstractSymmetricCipherService(String algorithmName) {
        super(algorithmName);
    }

    public Key generateNewKey() {
        return generateNewKey(getKeySize());
    }

    public Key generateNewKey(int keyBitSize) throws NoSuchAlgorithmException {
        try {
            KeyGenerator kg = KeyGenerator.getInstance(getAlgorithmName());
            kg.init(keyBitSize);
            return kg.generateKey();
        } catch (NoSuchAlgorithmException e) {
            String msg = "Unable to acquire " + getAlgorithmName() + " algorithm.  This is required to function.";
            throw new IllegalStateException(msg, e);
        }
    }
}
