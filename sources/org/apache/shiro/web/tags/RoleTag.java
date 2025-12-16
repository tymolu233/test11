package org.apache.shiro.web.tags;

import javax.servlet.jsp.JspException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/tags/RoleTag.class */
public abstract class RoleTag extends SecureTag {
    private String name = null;

    protected abstract boolean showTagBody(String str);

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // org.apache.shiro.web.tags.SecureTag
    public int onDoStartTag() throws JspException {
        boolean show = showTagBody(getName());
        if (show) {
            return 1;
        }
        return 0;
    }
}
