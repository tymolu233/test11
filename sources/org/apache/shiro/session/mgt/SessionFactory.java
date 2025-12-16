package org.apache.shiro.session.mgt;

import org.apache.shiro.session.Session;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/mgt/SessionFactory.class */
public interface SessionFactory {
    Session createSession(SessionContext sessionContext);
}
