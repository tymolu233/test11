package org.apache.shiro.session.mgt;

import org.apache.shiro.session.Session;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/mgt/SimpleSessionFactory.class */
public class SimpleSessionFactory implements SessionFactory {
    @Override // org.apache.shiro.session.mgt.SessionFactory
    public Session createSession(SessionContext initData) {
        String host;
        if (initData != null && (host = initData.getHost()) != null) {
            return new SimpleSession(host);
        }
        return new SimpleSession();
    }
}
