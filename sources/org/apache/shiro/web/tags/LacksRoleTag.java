package org.apache.shiro.web.tags;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/tags/LacksRoleTag.class */
public class LacksRoleTag extends RoleTag {
    @Override // org.apache.shiro.web.tags.RoleTag
    protected boolean showTagBody(String roleName) {
        boolean hasRole = getSubject() != null && getSubject().hasRole(roleName);
        return !hasRole;
    }
}
