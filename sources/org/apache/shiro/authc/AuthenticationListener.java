package org.apache.shiro.authc;

import org.apache.shiro.subject.PrincipalCollection;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/AuthenticationListener.class */
public interface AuthenticationListener {
    void onSuccess(AuthenticationToken authenticationToken, AuthenticationInfo authenticationInfo);

    void onFailure(AuthenticationToken authenticationToken, AuthenticationException authenticationException);

    void onLogout(PrincipalCollection principalCollection);
}
