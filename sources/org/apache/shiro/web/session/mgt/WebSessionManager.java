package org.apache.shiro.web.session.mgt;

import org.apache.shiro.session.mgt.SessionManager;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/session/mgt/WebSessionManager.class */
public interface WebSessionManager extends SessionManager {
    boolean isServletContainerSessions();
}
