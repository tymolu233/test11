package org.apache.shiro.authc.credential;

import org.apache.shiro.crypto.hash.Sha512Hash;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/credential/Sha512CredentialsMatcher.class */
public class Sha512CredentialsMatcher extends HashedCredentialsMatcher {
    public Sha512CredentialsMatcher() {
        setHashAlgorithmName(Sha512Hash.ALGORITHM_NAME);
    }
}
