package org.apache.shiro.authc.credential;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/credential/PasswordService.class */
public interface PasswordService {
    String encryptPassword(Object obj) throws IllegalArgumentException;

    boolean passwordsMatch(Object obj, String str);
}
