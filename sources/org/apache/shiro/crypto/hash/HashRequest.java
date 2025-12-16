package org.apache.shiro.crypto.hash;

import org.apache.shiro.util.ByteSource;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-hash-1.13.0.jar:org/apache/shiro/crypto/hash/HashRequest.class */
public interface HashRequest {
    ByteSource getSource();

    ByteSource getSalt();

    int getIterations();

    String getAlgorithmName();

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-hash-1.13.0.jar:org/apache/shiro/crypto/hash/HashRequest$Builder.class */
    public static class Builder {
        private ByteSource source;
        private ByteSource salt;
        private int iterations = 0;
        private String algorithmName;

        public Builder setSource(ByteSource source) {
            this.source = source;
            return this;
        }

        public Builder setSource(Object source) throws IllegalArgumentException {
            this.source = ByteSource.Util.bytes(source);
            return this;
        }

        public Builder setSalt(ByteSource salt) {
            this.salt = salt;
            return this;
        }

        public Builder setSalt(Object salt) throws IllegalArgumentException {
            this.salt = ByteSource.Util.bytes(salt);
            return this;
        }

        public Builder setIterations(int iterations) {
            this.iterations = iterations;
            return this;
        }

        public Builder setAlgorithmName(String algorithmName) {
            this.algorithmName = algorithmName;
            return this;
        }

        public HashRequest build() {
            return new SimpleHashRequest(this.algorithmName, this.source, this.salt, this.iterations);
        }
    }
}
