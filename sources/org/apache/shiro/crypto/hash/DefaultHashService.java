package org.apache.shiro.crypto.hash;

import org.apache.shiro.crypto.RandomNumberGenerator;
import org.apache.shiro.crypto.SecureRandomNumberGenerator;
import org.apache.shiro.util.ByteSource;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/crypto/hash/DefaultHashService.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-hash-1.13.0.jar:org/apache/shiro/crypto/hash/DefaultHashService.class */
public class DefaultHashService implements ConfigurableHashService {
    private ByteSource privateSalt;
    static final /* synthetic */ boolean $assertionsDisabled;
    private String algorithmName = Sha512Hash.ALGORITHM_NAME;
    private int iterations = 1;
    private boolean generatePublicSalt = false;
    private RandomNumberGenerator rng = new SecureRandomNumberGenerator();

    static {
        $assertionsDisabled = !DefaultHashService.class.desiredAssertionStatus();
    }

    @Override // org.apache.shiro.crypto.hash.HashService
    public Hash computeHash(HashRequest request) {
        if (request == null || request.getSource() == null || request.getSource().isEmpty()) {
            return null;
        }
        String algorithmName = getAlgorithmName(request);
        ByteSource source = request.getSource();
        int iterations = getIterations(request);
        ByteSource publicSalt = getPublicSalt(request);
        ByteSource privateSalt = getPrivateSalt();
        ByteSource salt = combine(privateSalt, publicSalt);
        Hash computed = new SimpleHash(algorithmName, source, salt, iterations);
        SimpleHash result = new SimpleHash(algorithmName);
        result.setBytes(computed.getBytes());
        result.setIterations(iterations);
        result.setSalt(publicSalt);
        return result;
    }

    protected String getAlgorithmName(HashRequest request) {
        String name = request.getAlgorithmName();
        if (name == null) {
            name = getHashAlgorithmName();
        }
        return name;
    }

    protected int getIterations(HashRequest request) {
        int iterations = Math.max(0, request.getIterations());
        if (iterations < 1) {
            iterations = Math.max(1, getHashIterations());
        }
        return iterations;
    }

    protected ByteSource getPublicSalt(HashRequest request) {
        ByteSource publicSalt = request.getSalt();
        if (publicSalt != null && !publicSalt.isEmpty()) {
            return publicSalt;
        }
        ByteSource publicSalt2 = null;
        ByteSource privateSalt = getPrivateSalt();
        boolean privateSaltExists = (privateSalt == null || privateSalt.isEmpty()) ? false : true;
        if (privateSaltExists || isGeneratePublicSalt()) {
            publicSalt2 = getRandomNumberGenerator().nextBytes();
        }
        return publicSalt2;
    }

    protected ByteSource combine(ByteSource privateSalt, ByteSource publicSalt) {
        byte[] privateSaltBytes = privateSalt != null ? privateSalt.getBytes() : null;
        int privateSaltLength = privateSaltBytes != null ? privateSaltBytes.length : 0;
        byte[] publicSaltBytes = publicSalt != null ? publicSalt.getBytes() : null;
        int extraBytesLength = publicSaltBytes != null ? publicSaltBytes.length : 0;
        int length = privateSaltLength + extraBytesLength;
        if (length <= 0) {
            return null;
        }
        byte[] combined = new byte[length];
        int i = 0;
        for (int j = 0; j < privateSaltLength; j++) {
            if (!$assertionsDisabled && privateSaltBytes == null) {
                throw new AssertionError();
            }
            int i2 = i;
            i++;
            combined[i2] = privateSaltBytes[j];
        }
        for (int j2 = 0; j2 < extraBytesLength; j2++) {
            if (!$assertionsDisabled && publicSaltBytes == null) {
                throw new AssertionError();
            }
            int i3 = i;
            i++;
            combined[i3] = publicSaltBytes[j2];
        }
        return ByteSource.Util.bytes(combined);
    }

    @Override // org.apache.shiro.crypto.hash.ConfigurableHashService
    public void setHashAlgorithmName(String name) {
        this.algorithmName = name;
    }

    public String getHashAlgorithmName() {
        return this.algorithmName;
    }

    @Override // org.apache.shiro.crypto.hash.ConfigurableHashService
    public void setPrivateSalt(ByteSource privateSalt) {
        this.privateSalt = privateSalt;
    }

    public ByteSource getPrivateSalt() {
        return this.privateSalt;
    }

    @Override // org.apache.shiro.crypto.hash.ConfigurableHashService
    public void setHashIterations(int count) {
        this.iterations = count;
    }

    public int getHashIterations() {
        return this.iterations;
    }

    @Override // org.apache.shiro.crypto.hash.ConfigurableHashService
    public void setRandomNumberGenerator(RandomNumberGenerator rng) {
        this.rng = rng;
    }

    public RandomNumberGenerator getRandomNumberGenerator() {
        return this.rng;
    }

    public boolean isGeneratePublicSalt() {
        return this.generatePublicSalt;
    }

    public void setGeneratePublicSalt(boolean generatePublicSalt) {
        this.generatePublicSalt = generatePublicSalt;
    }
}
