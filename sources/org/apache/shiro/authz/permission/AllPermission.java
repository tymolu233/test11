package org.apache.shiro.authz.permission;

import java.io.Serializable;
import org.apache.shiro.authz.Permission;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authz/permission/AllPermission.class */
public class AllPermission implements Permission, Serializable {
    @Override // org.apache.shiro.authz.Permission
    public boolean implies(Permission p) {
        return true;
    }
}
