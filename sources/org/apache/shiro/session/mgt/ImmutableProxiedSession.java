package org.apache.shiro.session.mgt;

import org.apache.shiro.session.InvalidSessionException;
import org.apache.shiro.session.ProxiedSession;
import org.apache.shiro.session.Session;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/mgt/ImmutableProxiedSession.class */
public class ImmutableProxiedSession extends ProxiedSession {
    public ImmutableProxiedSession(Session target) {
        super(target);
    }

    protected void throwImmutableException() throws InvalidSessionException {
        throw new InvalidSessionException("This session is immutable and read-only - it cannot be altered.  This is usually because the session has been stopped or expired already.");
    }

    @Override // org.apache.shiro.session.ProxiedSession, org.apache.shiro.session.Session
    public void setTimeout(long maxIdleTimeInMillis) throws InvalidSessionException {
        throwImmutableException();
    }

    @Override // org.apache.shiro.session.ProxiedSession, org.apache.shiro.session.Session
    public void touch() throws InvalidSessionException {
        throwImmutableException();
    }

    @Override // org.apache.shiro.session.ProxiedSession, org.apache.shiro.session.Session
    public void stop() throws InvalidSessionException {
        throwImmutableException();
    }

    @Override // org.apache.shiro.session.ProxiedSession, org.apache.shiro.session.Session
    public void setAttribute(Object key, Object value) throws InvalidSessionException {
        throwImmutableException();
    }

    @Override // org.apache.shiro.session.ProxiedSession, org.apache.shiro.session.Session
    public Object removeAttribute(Object key) throws InvalidSessionException {
        throwImmutableException();
        throw new InternalError("This code should never execute - please report this as a bug!");
    }
}
