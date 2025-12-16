package org.apache.shiro.session;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/SessionListener.class */
public interface SessionListener {
    void onStart(Session session);

    void onStop(Session session);

    void onExpiration(Session session);
}
