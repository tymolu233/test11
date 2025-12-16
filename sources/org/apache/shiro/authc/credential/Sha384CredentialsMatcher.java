package org.apache.shiro.authc.credential;

import org.apache.shiro.crypto.hash.Sha384Hash;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/credential/Sha384CredentialsMatcher.class */
public class Sha384CredentialsMatcher extends HashedCredentialsMatcher {
    public Sha384CredentialsMatcher() {
        setHashAlgorithmName(Sha384Hash.ALGORITHM_NAME);
    }
}
