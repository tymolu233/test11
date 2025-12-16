package org.apache.shiro.session.mgt;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import org.apache.shiro.cache.CacheManager;
import org.apache.shiro.cache.CacheManagerAware;
import org.apache.shiro.session.Session;
import org.apache.shiro.session.UnknownSessionException;
import org.apache.shiro.session.mgt.eis.MemorySessionDAO;
import org.apache.shiro.session.mgt.eis.SessionDAO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/mgt/DefaultSessionManager.class */
public class DefaultSessionManager extends AbstractValidatingSessionManager implements CacheManagerAware {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) DefaultSessionManager.class);
    private CacheManager cacheManager;
    private boolean deleteInvalidSessions = true;
    private SessionFactory sessionFactory = new SimpleSessionFactory();
    protected SessionDAO sessionDAO = new MemorySessionDAO();

    public void setSessionDAO(SessionDAO sessionDAO) {
        this.sessionDAO = sessionDAO;
        applyCacheManagerToSessionDAO();
    }

    public SessionDAO getSessionDAO() {
        return this.sessionDAO;
    }

    public SessionFactory getSessionFactory() {
        return this.sessionFactory;
    }

    public void setSessionFactory(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public boolean isDeleteInvalidSessions() {
        return this.deleteInvalidSessions;
    }

    public void setDeleteInvalidSessions(boolean deleteInvalidSessions) {
        this.deleteInvalidSessions = deleteInvalidSessions;
    }

    @Override // org.apache.shiro.cache.CacheManagerAware
    public void setCacheManager(CacheManager cacheManager) {
        this.cacheManager = cacheManager;
        applyCacheManagerToSessionDAO();
    }

    private void applyCacheManagerToSessionDAO() {
        if (this.cacheManager != null && this.sessionDAO != null && (this.sessionDAO instanceof CacheManagerAware)) {
            ((CacheManagerAware) this.sessionDAO).setCacheManager(this.cacheManager);
        }
    }

    @Override // org.apache.shiro.session.mgt.AbstractValidatingSessionManager
    protected Session doCreateSession(SessionContext context) {
        Session s = newSessionInstance(context);
        if (log.isTraceEnabled()) {
            log.trace("Creating session for host {}", s.getHost());
        }
        create(s);
        return s;
    }

    protected Session newSessionInstance(SessionContext context) {
        return getSessionFactory().createSession(context);
    }

    protected void create(Session session) {
        if (log.isDebugEnabled()) {
            log.debug("Creating new EIS record for new session instance [" + session + "]");
        }
        this.sessionDAO.create(session);
    }

    @Override // org.apache.shiro.session.mgt.AbstractNativeSessionManager
    protected void onStop(Session session) throws UnknownSessionException {
        if (session instanceof SimpleSession) {
            SimpleSession ss = (SimpleSession) session;
            Date stopTs = ss.getStopTimestamp();
            ss.setLastAccessTime(stopTs);
        }
        onChange(session);
    }

    @Override // org.apache.shiro.session.mgt.AbstractNativeSessionManager
    protected void afterStopped(Session session) {
        if (isDeleteInvalidSessions()) {
            delete(session);
        }
    }

    @Override // org.apache.shiro.session.mgt.AbstractValidatingSessionManager
    protected void onExpiration(Session session) throws UnknownSessionException {
        if (session instanceof SimpleSession) {
            ((SimpleSession) session).setExpired(true);
        }
        onChange(session);
    }

    @Override // org.apache.shiro.session.mgt.AbstractValidatingSessionManager
    protected void afterExpired(Session session) {
        if (isDeleteInvalidSessions()) {
            delete(session);
        }
    }

    @Override // org.apache.shiro.session.mgt.AbstractNativeSessionManager
    protected void onChange(Session session) throws UnknownSessionException {
        this.sessionDAO.update(session);
    }

    @Override // org.apache.shiro.session.mgt.AbstractValidatingSessionManager
    protected Session retrieveSession(SessionKey sessionKey) throws UnknownSessionException {
        Serializable sessionId = getSessionId(sessionKey);
        if (sessionId == null) {
            log.debug("Unable to resolve session ID from SessionKey [{}].  Returning null to indicate a session could not be found.", sessionKey);
            return null;
        }
        Session s = retrieveSessionFromDataSource(sessionId);
        if (s == null) {
            String msg = "Could not find session with ID [" + sessionId + "]";
            throw new UnknownSessionException(msg);
        }
        return s;
    }

    protected Serializable getSessionId(SessionKey sessionKey) {
        return sessionKey.getSessionId();
    }

    protected Session retrieveSessionFromDataSource(Serializable sessionId) throws UnknownSessionException {
        return this.sessionDAO.readSession(sessionId);
    }

    protected void delete(Session session) {
        this.sessionDAO.delete(session);
    }

    @Override // org.apache.shiro.session.mgt.AbstractValidatingSessionManager
    protected Collection<Session> getActiveSessions() {
        Collection<Session> active = this.sessionDAO.getActiveSessions();
        return active != null ? active : Collections.emptySet();
    }
}
