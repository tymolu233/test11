package org.apache.shiro.session.mgt;

import java.io.Serializable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/mgt/DefaultSessionKey.class */
public class DefaultSessionKey implements SessionKey, Serializable {
    private Serializable sessionId;

    public DefaultSessionKey() {
    }

    public DefaultSessionKey(Serializable sessionId) {
        this.sessionId = sessionId;
    }

    public void setSessionId(Serializable sessionId) {
        this.sessionId = sessionId;
    }

    @Override // org.apache.shiro.session.mgt.SessionKey
    public Serializable getSessionId() {
        return this.sessionId;
    }
}
