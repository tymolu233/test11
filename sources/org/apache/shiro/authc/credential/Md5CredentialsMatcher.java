package org.apache.shiro.authc.credential;

import org.apache.shiro.crypto.hash.Md5Hash;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/credential/Md5CredentialsMatcher.class */
public class Md5CredentialsMatcher extends HashedCredentialsMatcher {
    public Md5CredentialsMatcher() {
        setHashAlgorithmName(Md5Hash.ALGORITHM_NAME);
    }
}
