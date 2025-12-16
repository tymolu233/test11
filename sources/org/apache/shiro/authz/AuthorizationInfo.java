package org.apache.shiro.authz;

import java.io.Serializable;
import java.util.Collection;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authz/AuthorizationInfo.class */
public interface AuthorizationInfo extends Serializable {
    Collection<String> getRoles();

    Collection<String> getStringPermissions();

    Collection<Permission> getObjectPermissions();
}
