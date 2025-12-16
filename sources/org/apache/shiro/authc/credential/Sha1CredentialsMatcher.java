package org.apache.shiro.authc.credential;

import org.apache.shiro.crypto.hash.Sha1Hash;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/credential/Sha1CredentialsMatcher.class */
public class Sha1CredentialsMatcher extends HashedCredentialsMatcher {
    public Sha1CredentialsMatcher() {
        setHashAlgorithmName(Sha1Hash.ALGORITHM_NAME);
    }
}
