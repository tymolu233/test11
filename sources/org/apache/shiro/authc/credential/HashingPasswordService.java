package org.apache.shiro.authc.credential;

import org.apache.shiro.crypto.hash.Hash;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/credential/HashingPasswordService.class */
public interface HashingPasswordService extends PasswordService {
    Hash hashPassword(Object obj) throws IllegalArgumentException;

    boolean passwordsMatch(Object obj, Hash hash);
}
