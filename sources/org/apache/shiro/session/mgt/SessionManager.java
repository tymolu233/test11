package org.apache.shiro.session.mgt;

import org.apache.shiro.session.Session;
import org.apache.shiro.session.SessionException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/mgt/SessionManager.class */
public interface SessionManager {
    Session start(SessionContext sessionContext);

    Session getSession(SessionKey sessionKey) throws SessionException;
}
