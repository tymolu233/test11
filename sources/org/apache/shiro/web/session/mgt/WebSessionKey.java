package org.apache.shiro.web.session.mgt;

import java.io.Serializable;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import org.apache.shiro.session.mgt.DefaultSessionKey;
import org.apache.shiro.web.util.RequestPairSource;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/session/mgt/WebSessionKey.class */
public class WebSessionKey extends DefaultSessionKey implements RequestPairSource {
    private final ServletRequest servletRequest;
    private final ServletResponse servletResponse;

    public WebSessionKey(ServletRequest request, ServletResponse response) {
        if (request == null) {
            throw new NullPointerException("request argument cannot be null.");
        }
        if (response == null) {
            throw new NullPointerException("response argument cannot be null.");
        }
        this.servletRequest = request;
        this.servletResponse = response;
    }

    public WebSessionKey(Serializable sessionId, ServletRequest request, ServletResponse response) {
        this(request, response);
        setSessionId(sessionId);
    }

    @Override // org.apache.shiro.web.util.RequestPairSource
    public ServletRequest getServletRequest() {
        return this.servletRequest;
    }

    @Override // org.apache.shiro.web.util.RequestPairSource
    public ServletResponse getServletResponse() {
        return this.servletResponse;
    }
}
