package org.apache.shiro.session;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/ProxiedSession.class */
public class ProxiedSession implements Session {
    protected final Session delegate;

    public ProxiedSession(Session target) {
        if (target == null) {
            throw new IllegalArgumentException("Target session to proxy cannot be null.");
        }
        this.delegate = target;
    }

    @Override // org.apache.shiro.session.Session
    public Serializable getId() {
        return this.delegate.getId();
    }

    @Override // org.apache.shiro.session.Session
    public Date getStartTimestamp() {
        return this.delegate.getStartTimestamp();
    }

    @Override // org.apache.shiro.session.Session
    public Date getLastAccessTime() {
        return this.delegate.getLastAccessTime();
    }

    @Override // org.apache.shiro.session.Session
    public long getTimeout() throws InvalidSessionException {
        return this.delegate.getTimeout();
    }

    @Override // org.apache.shiro.session.Session
    public void setTimeout(long maxIdleTimeInMillis) throws InvalidSessionException {
        this.delegate.setTimeout(maxIdleTimeInMillis);
    }

    @Override // org.apache.shiro.session.Session
    public String getHost() {
        return this.delegate.getHost();
    }

    @Override // org.apache.shiro.session.Session
    public void touch() throws InvalidSessionException {
        this.delegate.touch();
    }

    @Override // org.apache.shiro.session.Session
    public void stop() throws InvalidSessionException {
        this.delegate.stop();
    }

    @Override // org.apache.shiro.session.Session
    public Collection<Object> getAttributeKeys() throws InvalidSessionException {
        return this.delegate.getAttributeKeys();
    }

    @Override // org.apache.shiro.session.Session
    public Object getAttribute(Object key) throws InvalidSessionException {
        return this.delegate.getAttribute(key);
    }

    @Override // org.apache.shiro.session.Session
    public void setAttribute(Object key, Object value) throws InvalidSessionException {
        this.delegate.setAttribute(key, value);
    }

    @Override // org.apache.shiro.session.Session
    public Object removeAttribute(Object key) throws InvalidSessionException {
        return this.delegate.removeAttribute(key);
    }
}
