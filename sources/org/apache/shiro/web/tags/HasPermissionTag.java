package org.apache.shiro.web.tags;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/tags/HasPermissionTag.class */
public class HasPermissionTag extends PermissionTag {
    @Override // org.apache.shiro.web.tags.PermissionTag
    protected boolean showTagBody(String p) {
        return isPermitted(p);
    }
}
