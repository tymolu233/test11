package org.apache.shiro.web.tags;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/tags/HasRoleTag.class */
public class HasRoleTag extends RoleTag {
    @Override // org.apache.shiro.web.tags.RoleTag
    protected boolean showTagBody(String roleName) {
        return getSubject() != null && getSubject().hasRole(roleName);
    }
}
