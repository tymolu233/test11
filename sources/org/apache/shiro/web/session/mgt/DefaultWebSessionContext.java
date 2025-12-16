package org.apache.shiro.web.session.mgt;

import java.util.Map;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import org.apache.shiro.session.mgt.DefaultSessionContext;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/session/mgt/DefaultWebSessionContext.class */
public class DefaultWebSessionContext extends DefaultSessionContext implements WebSessionContext {
    private static final long serialVersionUID = -3974604687792523072L;
    private static final String SERVLET_REQUEST = DefaultWebSessionContext.class.getName() + ".SERVLET_REQUEST";
    private static final String SERVLET_RESPONSE = DefaultWebSessionContext.class.getName() + ".SERVLET_RESPONSE";

    public DefaultWebSessionContext() {
    }

    public DefaultWebSessionContext(Map<String, Object> map) {
        super(map);
    }

    @Override // org.apache.shiro.web.session.mgt.WebSessionContext
    public void setServletRequest(ServletRequest request) {
        if (request != null) {
            put(SERVLET_REQUEST, (Object) request);
        }
    }

    @Override // org.apache.shiro.web.session.mgt.WebSessionContext, org.apache.shiro.web.util.RequestPairSource
    public ServletRequest getServletRequest() {
        return (ServletRequest) getTypedValue(SERVLET_REQUEST, ServletRequest.class);
    }

    @Override // org.apache.shiro.web.session.mgt.WebSessionContext
    public void setServletResponse(ServletResponse response) {
        if (response != null) {
            put(SERVLET_RESPONSE, (Object) response);
        }
    }

    @Override // org.apache.shiro.web.session.mgt.WebSessionContext, org.apache.shiro.web.util.RequestPairSource
    public ServletResponse getServletResponse() {
        return (ServletResponse) getTypedValue(SERVLET_RESPONSE, ServletResponse.class);
    }
}
