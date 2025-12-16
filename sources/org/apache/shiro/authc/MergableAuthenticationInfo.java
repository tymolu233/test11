package org.apache.shiro.authc;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/MergableAuthenticationInfo.class */
public interface MergableAuthenticationInfo extends AuthenticationInfo {
    void merge(AuthenticationInfo authenticationInfo);
}
