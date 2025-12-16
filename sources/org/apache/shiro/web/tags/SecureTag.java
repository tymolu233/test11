package org.apache.shiro.web.tags;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.tagext.TagSupport;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/tags/SecureTag.class */
public abstract class SecureTag extends TagSupport {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) SecureTag.class);

    public abstract int onDoStartTag() throws JspException;

    protected Subject getSubject() {
        return SecurityUtils.getSubject();
    }

    protected void verifyAttributes() throws JspException {
    }

    public int doStartTag() throws JspException {
        verifyAttributes();
        return onDoStartTag();
    }
}
