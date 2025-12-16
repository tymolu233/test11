package org.apache.shiro.authz.permission;

import java.util.Collection;
import org.apache.shiro.authz.Permission;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authz/permission/RolePermissionResolver.class */
public interface RolePermissionResolver {
    Collection<Permission> resolvePermissionsInRole(String str);
}
