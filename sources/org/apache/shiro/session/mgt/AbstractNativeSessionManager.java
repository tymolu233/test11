package org.apache.shiro.session.mgt;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import org.apache.shiro.authz.AuthorizationException;
import org.apache.shiro.event.EventBus;
import org.apache.shiro.event.EventBusAware;
import org.apache.shiro.session.InvalidSessionException;
import org.apache.shiro.session.Session;
import org.apache.shiro.session.SessionException;
import org.apache.shiro.session.SessionListener;
import org.apache.shiro.session.UnknownSessionException;
import org.apache.shiro.util.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/mgt/AbstractNativeSessionManager.class */
public abstract class AbstractNativeSessionManager extends AbstractSessionManager implements NativeSessionManager, EventBusAware {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) AbstractSessionManager.class);
    private EventBus eventBus;
    private Collection<SessionListener> listeners = new ArrayList();

    protected abstract Session createSession(SessionContext sessionContext) throws AuthorizationException;

    protected abstract Session doGetSession(SessionKey sessionKey) throws InvalidSessionException;

    public void setSessionListeners(Collection<SessionListener> listeners) {
        this.listeners = listeners != null ? listeners : new ArrayList<>();
    }

    public Collection<SessionListener> getSessionListeners() {
        return this.listeners;
    }

    protected EventBus getEventBus() {
        return this.eventBus;
    }

    @Override // org.apache.shiro.event.EventBusAware
    public void setEventBus(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    protected void publishEvent(Object event) {
        if (this.eventBus != null) {
            this.eventBus.publish(event);
        }
    }

    @Override // org.apache.shiro.session.mgt.SessionManager
    public Session start(SessionContext context) throws AuthorizationException, InvalidSessionException {
        Session session = createSession(context);
        applyGlobalSessionTimeout(session);
        onStart(session, context);
        notifyStart(session);
        return createExposedSession(session, context);
    }

    protected void applyGlobalSessionTimeout(Session session) throws InvalidSessionException {
        session.setTimeout(getGlobalSessionTimeout());
        onChange(session);
    }

    protected void onStart(Session session, SessionContext context) {
    }

    @Override // org.apache.shiro.session.mgt.SessionManager
    public Session getSession(SessionKey key) throws SessionException {
        Session session = lookupSession(key);
        if (session != null) {
            return createExposedSession(session, key);
        }
        return null;
    }

    private Session lookupSession(SessionKey key) throws SessionException {
        if (key == null) {
            throw new NullPointerException("SessionKey argument cannot be null.");
        }
        return doGetSession(key);
    }

    private Session lookupRequiredSession(SessionKey key) throws SessionException {
        Session session = lookupSession(key);
        if (session == null) {
            String msg = "Unable to locate required Session instance based on SessionKey [" + key + "].";
            throw new UnknownSessionException(msg);
        }
        return session;
    }

    protected Session createExposedSession(Session session, SessionContext context) {
        return new DelegatingSession(this, new DefaultSessionKey(session.getId()));
    }

    protected Session createExposedSession(Session session, SessionKey key) {
        return new DelegatingSession(this, new DefaultSessionKey(session.getId()));
    }

    protected Session beforeInvalidNotification(Session session) {
        return new ImmutableProxiedSession(session);
    }

    protected void notifyStart(Session session) {
        for (SessionListener listener : this.listeners) {
            listener.onStart(session);
        }
    }

    protected void notifyStop(Session session) {
        Session forNotification = beforeInvalidNotification(session);
        for (SessionListener listener : this.listeners) {
            listener.onStop(forNotification);
        }
    }

    protected void notifyExpiration(Session session) {
        Session forNotification = beforeInvalidNotification(session);
        for (SessionListener listener : this.listeners) {
            listener.onExpiration(forNotification);
        }
    }

    @Override // org.apache.shiro.session.mgt.NativeSessionManager
    public Date getStartTimestamp(SessionKey key) {
        return lookupRequiredSession(key).getStartTimestamp();
    }

    @Override // org.apache.shiro.session.mgt.NativeSessionManager
    public Date getLastAccessTime(SessionKey key) {
        return lookupRequiredSession(key).getLastAccessTime();
    }

    @Override // org.apache.shiro.session.mgt.NativeSessionManager
    public long getTimeout(SessionKey key) throws InvalidSessionException {
        return lookupRequiredSession(key).getTimeout();
    }

    @Override // org.apache.shiro.session.mgt.NativeSessionManager
    public void setTimeout(SessionKey key, long maxIdleTimeInMillis) throws SessionException {
        Session s = lookupRequiredSession(key);
        s.setTimeout(maxIdleTimeInMillis);
        onChange(s);
    }

    @Override // org.apache.shiro.session.mgt.NativeSessionManager
    public void touch(SessionKey key) throws SessionException {
        Session s = lookupRequiredSession(key);
        s.touch();
        onChange(s);
    }

    @Override // org.apache.shiro.session.mgt.NativeSessionManager
    public String getHost(SessionKey key) {
        return lookupRequiredSession(key).getHost();
    }

    @Override // org.apache.shiro.session.mgt.NativeSessionManager
    public Collection<Object> getAttributeKeys(SessionKey key) throws InvalidSessionException {
        Collection<Object> c = lookupRequiredSession(key).getAttributeKeys();
        if (!CollectionUtils.isEmpty(c)) {
            return Collections.unmodifiableCollection(c);
        }
        return Collections.emptySet();
    }

    @Override // org.apache.shiro.session.mgt.NativeSessionManager
    public Object getAttribute(SessionKey sessionKey, Object attributeKey) throws InvalidSessionException {
        return lookupRequiredSession(sessionKey).getAttribute(attributeKey);
    }

    @Override // org.apache.shiro.session.mgt.NativeSessionManager
    public void setAttribute(SessionKey sessionKey, Object attributeKey, Object value) throws SessionException {
        if (value == null) {
            removeAttribute(sessionKey, attributeKey);
            return;
        }
        Session s = lookupRequiredSession(sessionKey);
        s.setAttribute(attributeKey, value);
        onChange(s);
    }

    @Override // org.apache.shiro.session.mgt.NativeSessionManager
    public Object removeAttribute(SessionKey sessionKey, Object attributeKey) throws SessionException {
        Session s = lookupRequiredSession(sessionKey);
        Object removed = s.removeAttribute(attributeKey);
        if (removed != null) {
            onChange(s);
        }
        return removed;
    }

    @Override // org.apache.shiro.session.mgt.NativeSessionManager
    public boolean isValid(SessionKey key) throws SessionException {
        try {
            checkValid(key);
            return true;
        } catch (InvalidSessionException e) {
            return false;
        }
    }

    @Override // org.apache.shiro.session.mgt.NativeSessionManager
    public void stop(SessionKey key) throws SessionException {
        Session session = lookupRequiredSession(key);
        try {
            if (log.isDebugEnabled()) {
                log.debug("Stopping session with id [" + session.getId() + "]");
            }
            session.stop();
            onStop(session, key);
            notifyStop(session);
        } finally {
            afterStopped(session);
        }
    }

    protected void onStop(Session session, SessionKey key) {
        onStop(session);
    }

    protected void onStop(Session session) {
        onChange(session);
    }

    protected void afterStopped(Session session) {
    }

    @Override // org.apache.shiro.session.mgt.NativeSessionManager
    public void checkValid(SessionKey key) throws SessionException {
        lookupRequiredSession(key);
    }

    protected void onChange(Session s) {
    }
}
