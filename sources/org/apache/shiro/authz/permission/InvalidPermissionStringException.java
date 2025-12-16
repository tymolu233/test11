package org.apache.shiro.authz.permission;

import org.apache.shiro.ShiroException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authz/permission/InvalidPermissionStringException.class */
public class InvalidPermissionStringException extends ShiroException {
    private String permissionString;

    public InvalidPermissionStringException(String message, String permissionString) {
        super(message);
        this.permissionString = permissionString;
    }

    public String getPermissionString() {
        return this.permissionString;
    }
}
