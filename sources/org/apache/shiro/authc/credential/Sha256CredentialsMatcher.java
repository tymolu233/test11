package org.apache.shiro.authc.credential;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/credential/Sha256CredentialsMatcher.class */
public class Sha256CredentialsMatcher extends HashedCredentialsMatcher {
    public Sha256CredentialsMatcher() {
        setHashAlgorithmName("SHA-256");
    }
}
