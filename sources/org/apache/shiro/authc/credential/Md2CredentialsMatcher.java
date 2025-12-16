package org.apache.shiro.authc.credential;

import org.apache.shiro.crypto.hash.Md2Hash;

@Deprecated
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/credential/Md2CredentialsMatcher.class */
public class Md2CredentialsMatcher extends HashedCredentialsMatcher {
    public Md2CredentialsMatcher() {
        setHashAlgorithmName(Md2Hash.ALGORITHM_NAME);
    }
}
