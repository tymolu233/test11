package org.apache.shiro.session.mgt;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import org.apache.shiro.session.InvalidSessionException;
import org.apache.shiro.session.Session;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/mgt/DelegatingSession.class */
public class DelegatingSession implements Session, Serializable {
    private final SessionKey key;
    private Date startTimestamp = null;
    private String host = null;
    private final transient NativeSessionManager sessionManager;

    public DelegatingSession(NativeSessionManager sessionManager, SessionKey key) {
        if (sessionManager == null) {
            throw new IllegalArgumentException("sessionManager argument cannot be null.");
        }
        if (key == null) {
            throw new IllegalArgumentException("sessionKey argument cannot be null.");
        }
        if (key.getSessionId() == null) {
            String msg = "The " + DelegatingSession.class.getName() + " implementation requires that the SessionKey argument returns a non-null sessionId to support the Session.getId() invocations.";
            throw new IllegalArgumentException(msg);
        }
        this.sessionManager = sessionManager;
        this.key = key;
    }

    @Override // org.apache.shiro.session.Session
    public Serializable getId() {
        return this.key.getSessionId();
    }

    @Override // org.apache.shiro.session.Session
    public Date getStartTimestamp() {
        if (this.startTimestamp == null) {
            this.startTimestamp = this.sessionManager.getStartTimestamp(this.key);
        }
        return this.startTimestamp;
    }

    @Override // org.apache.shiro.session.Session
    public Date getLastAccessTime() {
        return this.sessionManager.getLastAccessTime(this.key);
    }

    @Override // org.apache.shiro.session.Session
    public long getTimeout() throws InvalidSessionException {
        return this.sessionManager.getTimeout(this.key);
    }

    @Override // org.apache.shiro.session.Session
    public void setTimeout(long maxIdleTimeInMillis) throws InvalidSessionException {
        this.sessionManager.setTimeout(this.key, maxIdleTimeInMillis);
    }

    @Override // org.apache.shiro.session.Session
    public String getHost() {
        if (this.host == null) {
            this.host = this.sessionManager.getHost(this.key);
        }
        return this.host;
    }

    @Override // org.apache.shiro.session.Session
    public void touch() throws InvalidSessionException {
        this.sessionManager.touch(this.key);
    }

    @Override // org.apache.shiro.session.Session
    public void stop() throws InvalidSessionException {
        this.sessionManager.stop(this.key);
    }

    @Override // org.apache.shiro.session.Session
    public Collection<Object> getAttributeKeys() throws InvalidSessionException {
        return this.sessionManager.getAttributeKeys(this.key);
    }

    @Override // org.apache.shiro.session.Session
    public Object getAttribute(Object attributeKey) throws InvalidSessionException {
        return this.sessionManager.getAttribute(this.key, attributeKey);
    }

    @Override // org.apache.shiro.session.Session
    public void setAttribute(Object attributeKey, Object value) throws InvalidSessionException {
        if (value == null) {
            removeAttribute(attributeKey);
        } else {
            this.sessionManager.setAttribute(this.key, attributeKey, value);
        }
    }

    @Override // org.apache.shiro.session.Session
    public Object removeAttribute(Object attributeKey) throws InvalidSessionException {
        return this.sessionManager.removeAttribute(this.key, attributeKey);
    }
}
