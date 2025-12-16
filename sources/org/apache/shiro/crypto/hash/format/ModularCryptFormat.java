package org.apache.shiro.crypto.hash.format;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/crypto/hash/format/ModularCryptFormat.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-hash-1.13.0.jar:org/apache/shiro/crypto/hash/format/ModularCryptFormat.class */
public interface ModularCryptFormat extends HashFormat {
    public static final String TOKEN_DELIMITER = "$";

    String getId();
}
