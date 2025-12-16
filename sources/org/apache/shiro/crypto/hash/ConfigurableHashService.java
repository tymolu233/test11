package org.apache.shiro.crypto.hash;

import org.apache.shiro.crypto.RandomNumberGenerator;
import org.apache.shiro.util.ByteSource;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/crypto/hash/ConfigurableHashService.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-hash-1.13.0.jar:org/apache/shiro/crypto/hash/ConfigurableHashService.class */
public interface ConfigurableHashService extends HashService {
    void setPrivateSalt(ByteSource byteSource);

    void setHashIterations(int i);

    void setHashAlgorithmName(String str);

    void setRandomNumberGenerator(RandomNumberGenerator randomNumberGenerator);
}
