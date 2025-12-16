package org.apache.shiro.crypto;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/crypto/BlowfishCipherService.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-cipher-1.13.0.jar:org/apache/shiro/crypto/BlowfishCipherService.class */
public class BlowfishCipherService extends DefaultBlockCipherService {
    private static final String ALGORITHM_NAME = "Blowfish";
    private static final int BLOCK_SIZE = 64;

    public BlowfishCipherService() {
        super(ALGORITHM_NAME);
        setInitializationVectorSize(64);
    }
}
