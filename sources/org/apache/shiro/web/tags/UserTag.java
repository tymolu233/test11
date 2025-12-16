package org.apache.shiro.web.tags;

import javax.servlet.jsp.JspException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/tags/UserTag.class */
public class UserTag extends SecureTag {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) UserTag.class);

    @Override // org.apache.shiro.web.tags.SecureTag
    public int onDoStartTag() throws JspException {
        if (getSubject() != null && getSubject().getPrincipal() != null) {
            if (log.isTraceEnabled()) {
                log.trace("Subject has known identity (aka 'principal').  Tag body will be evaluated.");
                return 1;
            }
            return 1;
        }
        if (log.isTraceEnabled()) {
            log.trace("Subject does not exist or have a known identity (aka 'principal').  Tag body will not be evaluated.");
            return 0;
        }
        return 0;
    }
}
