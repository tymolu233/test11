package org.apache.shiro.crypto.hash;

import org.apache.shiro.util.ByteSource;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/crypto/hash/SimpleHashRequest.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-hash-1.13.0.jar:org/apache/shiro/crypto/hash/SimpleHashRequest.class */
public class SimpleHashRequest implements HashRequest {
    private final ByteSource source;
    private final ByteSource salt;
    private final int iterations;
    private final String algorithmName;

    public SimpleHashRequest(String algorithmName, ByteSource source, ByteSource salt, int iterations) {
        if (source == null) {
            throw new NullPointerException("source argument cannot be null");
        }
        this.source = source;
        this.salt = salt;
        this.algorithmName = algorithmName;
        this.iterations = Math.max(0, iterations);
    }

    @Override // org.apache.shiro.crypto.hash.HashRequest
    public ByteSource getSource() {
        return this.source;
    }

    @Override // org.apache.shiro.crypto.hash.HashRequest
    public ByteSource getSalt() {
        return this.salt;
    }

    @Override // org.apache.shiro.crypto.hash.HashRequest
    public int getIterations() {
        return this.iterations;
    }

    @Override // org.apache.shiro.crypto.hash.HashRequest
    public String getAlgorithmName() {
        return this.algorithmName;
    }
}
