package org.apache.shiro.authc;

import org.apache.shiro.util.ByteSource;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/SaltedAuthenticationInfo.class */
public interface SaltedAuthenticationInfo extends AuthenticationInfo {
    ByteSource getCredentialsSalt();
}
