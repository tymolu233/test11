package org.apache.shiro.web.tags;

import javax.servlet.jsp.JspException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/tags/PermissionTag.class */
public abstract class PermissionTag extends SecureTag {
    private String name = null;

    protected abstract boolean showTagBody(String str);

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.servlet.jsp.JspException */
    @Override // org.apache.shiro.web.tags.SecureTag
    protected void verifyAttributes() throws JspException {
        String permission = getName();
        if (permission == null || permission.length() == 0) {
            throw new JspException("The 'name' tag attribute must be set.");
        }
    }

    @Override // org.apache.shiro.web.tags.SecureTag
    public int onDoStartTag() throws JspException {
        String p = getName();
        boolean show = showTagBody(p);
        if (show) {
            return 1;
        }
        return 0;
    }

    protected boolean isPermitted(String p) {
        return getSubject() != null && getSubject().isPermitted(p);
    }
}
