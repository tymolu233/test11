package org.apache.shiro.web.session.mgt;

import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.apache.shiro.authz.AuthorizationException;
import org.apache.shiro.session.Session;
import org.apache.shiro.session.SessionException;
import org.apache.shiro.session.mgt.SessionContext;
import org.apache.shiro.session.mgt.SessionKey;
import org.apache.shiro.web.session.HttpServletSession;
import org.apache.shiro.web.util.WebUtils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/session/mgt/ServletContainerSessionManager.class */
public class ServletContainerSessionManager implements WebSessionManager {
    @Override // org.apache.shiro.session.mgt.SessionManager
    public Session start(SessionContext context) throws AuthorizationException {
        return createSession(context);
    }

    @Override // org.apache.shiro.session.mgt.SessionManager
    public Session getSession(SessionKey key) throws SessionException {
        if (!WebUtils.isHttp(key)) {
            throw new IllegalArgumentException("SessionKey must be an HTTP compatible implementation.");
        }
        HttpServletRequest request = WebUtils.getHttpRequest(key);
        Session session = null;
        HttpSession httpSession = request.getSession(false);
        if (httpSession != null) {
            session = createSession(httpSession, request.getRemoteHost());
        }
        return session;
    }

    private String getHost(SessionContext context) {
        ServletRequest request;
        String host = context.getHost();
        if (host == null && (request = WebUtils.getRequest(context)) != null) {
            host = request.getRemoteHost();
        }
        return host;
    }

    protected Session createSession(SessionContext sessionContext) throws AuthorizationException {
        if (!WebUtils.isHttp(sessionContext)) {
            throw new IllegalArgumentException("SessionContext must be an HTTP compatible implementation.");
        }
        HttpServletRequest request = WebUtils.getHttpRequest(sessionContext);
        HttpSession httpSession = request.getSession();
        String host = getHost(sessionContext);
        return createSession(httpSession, host);
    }

    protected Session createSession(HttpSession httpSession, String host) {
        return new HttpServletSession(httpSession, host);
    }

    @Override // org.apache.shiro.web.session.mgt.WebSessionManager
    public boolean isServletContainerSessions() {
        return true;
    }
}
