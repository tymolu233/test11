package org.apache.shiro.authz.aop;

import java.lang.annotation.Annotation;
import org.apache.shiro.authz.AuthorizationException;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.apache.shiro.subject.Subject;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authz/aop/PermissionAnnotationHandler.class */
public class PermissionAnnotationHandler extends AuthorizingAnnotationHandler {
    public PermissionAnnotationHandler() {
        super(RequiresPermissions.class);
    }

    protected String[] getAnnotationValue(Annotation a) {
        RequiresPermissions rpAnnotation = (RequiresPermissions) a;
        return rpAnnotation.value();
    }

    @Override // org.apache.shiro.authz.aop.AuthorizingAnnotationHandler
    public void assertAuthorized(Annotation a) throws AuthorizationException {
        if (a instanceof RequiresPermissions) {
            RequiresPermissions rpAnnotation = (RequiresPermissions) a;
            String[] perms = getAnnotationValue(a);
            Subject subject = getSubject();
            if (perms.length == 1) {
                subject.checkPermission(perms[0]);
                return;
            }
            if (Logical.AND.equals(rpAnnotation.logical())) {
                getSubject().checkPermissions(perms);
                return;
            }
            if (Logical.OR.equals(rpAnnotation.logical())) {
                boolean hasAtLeastOnePermission = false;
                for (String permission : perms) {
                    if (getSubject().isPermitted(permission)) {
                        hasAtLeastOnePermission = true;
                    }
                }
                if (!hasAtLeastOnePermission) {
                    getSubject().checkPermission(perms[0]);
                }
            }
        }
    }
}
