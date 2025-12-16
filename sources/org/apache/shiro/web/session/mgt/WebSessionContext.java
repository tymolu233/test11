package org.apache.shiro.web.session.mgt;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import org.apache.shiro.session.mgt.SessionContext;
import org.apache.shiro.web.util.RequestPairSource;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/session/mgt/WebSessionContext.class */
public interface WebSessionContext extends SessionContext, RequestPairSource {
    @Override // org.apache.shiro.web.util.RequestPairSource
    ServletRequest getServletRequest();

    void setServletRequest(ServletRequest servletRequest);

    @Override // org.apache.shiro.web.util.RequestPairSource
    ServletResponse getServletResponse();

    void setServletResponse(ServletResponse servletResponse);
}
