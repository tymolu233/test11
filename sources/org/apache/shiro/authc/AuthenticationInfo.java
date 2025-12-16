package org.apache.shiro.authc;

import java.io.Serializable;
import org.apache.shiro.subject.PrincipalCollection;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/AuthenticationInfo.class */
public interface AuthenticationInfo extends Serializable {
    PrincipalCollection getPrincipals();

    Object getCredentials();
}
