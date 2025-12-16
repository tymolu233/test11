package org.apache.shiro.crypto;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/crypto/PaddingScheme.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-crypto-cipher-1.13.0.jar:org/apache/shiro/crypto/PaddingScheme.class */
public enum PaddingScheme {
    NONE("NoPadding"),
    ISO10126("ISO10126Padding"),
    OAEP("OAEPPadding"),
    OAEPWithMd5AndMgf1("OAEPWithMD5AndMGF1Padding"),
    OAEPWithSha1AndMgf1("OAEPWithSHA-1AndMGF1Padding"),
    OAEPWithSha256AndMgf1("OAEPWithSHA-256AndMGF1Padding"),
    OAEPWithSha384AndMgf1("OAEPWithSHA-384AndMGF1Padding"),
    OAEPWithSha512AndMgf1("OAEPWithSHA-512AndMGF1Padding"),
    PKCS1("PKCS1Padding"),
    PKCS5("PKCS5Padding"),
    SSL3("SSL3Padding");

    private final String transformationName;

    PaddingScheme(String transformationName) {
        this.transformationName = transformationName;
    }

    public String getTransformationName() {
        return this.transformationName;
    }
}
