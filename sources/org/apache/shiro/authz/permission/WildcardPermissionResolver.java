package org.apache.shiro.authz.permission;

import org.apache.shiro.authz.Permission;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authz/permission/WildcardPermissionResolver.class */
public class WildcardPermissionResolver implements PermissionResolver {
    boolean caseSensitive;

    public WildcardPermissionResolver(boolean caseSensitive) {
        this.caseSensitive = caseSensitive;
    }

    public WildcardPermissionResolver() {
        this(false);
    }

    public void setCaseSensitive(boolean state) {
        this.caseSensitive = state;
    }

    public boolean isCaseSensitive() {
        return this.caseSensitive;
    }

    @Override // org.apache.shiro.authz.permission.PermissionResolver
    public Permission resolvePermission(String permissionString) {
        return new WildcardPermission(permissionString, this.caseSensitive);
    }
}
