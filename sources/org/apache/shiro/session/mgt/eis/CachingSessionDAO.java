package org.apache.shiro.session.mgt.eis;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import org.apache.shiro.cache.Cache;
import org.apache.shiro.cache.CacheException;
import org.apache.shiro.cache.CacheManager;
import org.apache.shiro.cache.CacheManagerAware;
import org.apache.shiro.session.Session;
import org.apache.shiro.session.UnknownSessionException;
import org.apache.shiro.session.mgt.ValidatingSession;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/mgt/eis/CachingSessionDAO.class */
public abstract class CachingSessionDAO extends AbstractSessionDAO implements CacheManagerAware {
    public static final String ACTIVE_SESSION_CACHE_NAME = "shiro-activeSessionCache";
    private CacheManager cacheManager;
    private Cache<Serializable, Session> activeSessions;
    private String activeSessionsCacheName = ACTIVE_SESSION_CACHE_NAME;

    protected abstract void doUpdate(Session session);

    protected abstract void doDelete(Session session);

    @Override // org.apache.shiro.cache.CacheManagerAware
    public void setCacheManager(CacheManager cacheManager) {
        this.cacheManager = cacheManager;
    }

    public CacheManager getCacheManager() {
        return this.cacheManager;
    }

    public String getActiveSessionsCacheName() {
        return this.activeSessionsCacheName;
    }

    public void setActiveSessionsCacheName(String activeSessionsCacheName) {
        this.activeSessionsCacheName = activeSessionsCacheName;
    }

    public Cache<Serializable, Session> getActiveSessionsCache() {
        return this.activeSessions;
    }

    public void setActiveSessionsCache(Cache<Serializable, Session> cache) {
        this.activeSessions = cache;
    }

    private Cache<Serializable, Session> getActiveSessionsCacheLazy() {
        if (this.activeSessions == null) {
            this.activeSessions = createActiveSessionsCache();
        }
        return this.activeSessions;
    }

    protected Cache<Serializable, Session> createActiveSessionsCache() throws CacheException {
        Cache<Serializable, Session> cache = null;
        CacheManager mgr = getCacheManager();
        if (mgr != null) {
            String name = getActiveSessionsCacheName();
            cache = mgr.getCache(name);
        }
        return cache;
    }

    @Override // org.apache.shiro.session.mgt.eis.AbstractSessionDAO, org.apache.shiro.session.mgt.eis.SessionDAO
    public Serializable create(Session session) throws CacheException {
        Serializable sessionId = super.create(session);
        cache(session, sessionId);
        return sessionId;
    }

    protected Session getCachedSession(Serializable sessionId) {
        Cache<Serializable, Session> cache;
        Session cached = null;
        if (sessionId != null && (cache = getActiveSessionsCacheLazy()) != null) {
            cached = getCachedSession(sessionId, cache);
        }
        return cached;
    }

    protected Session getCachedSession(Serializable sessionId, Cache<Serializable, Session> cache) {
        return cache.get(sessionId);
    }

    protected void cache(Session session, Serializable sessionId) throws CacheException {
        Cache<Serializable, Session> cache;
        if (session == null || sessionId == null || (cache = getActiveSessionsCacheLazy()) == null) {
            return;
        }
        cache(session, sessionId, cache);
    }

    protected void cache(Session session, Serializable sessionId, Cache<Serializable, Session> cache) throws CacheException {
        cache.put(sessionId, session);
    }

    @Override // org.apache.shiro.session.mgt.eis.AbstractSessionDAO, org.apache.shiro.session.mgt.eis.SessionDAO
    public Session readSession(Serializable sessionId) throws UnknownSessionException {
        Session s = getCachedSession(sessionId);
        if (s == null) {
            s = super.readSession(sessionId);
        }
        return s;
    }

    @Override // org.apache.shiro.session.mgt.eis.SessionDAO
    public void update(Session session) throws UnknownSessionException, CacheException {
        doUpdate(session);
        if (session instanceof ValidatingSession) {
            if (((ValidatingSession) session).isValid()) {
                cache(session, session.getId());
                return;
            } else {
                uncache(session);
                return;
            }
        }
        cache(session, session.getId());
    }

    @Override // org.apache.shiro.session.mgt.eis.SessionDAO
    public void delete(Session session) throws CacheException {
        uncache(session);
        doDelete(session);
    }

    protected void uncache(Session session) throws CacheException {
        Serializable id;
        Cache<Serializable, Session> cache;
        if (session != null && (id = session.getId()) != null && (cache = getActiveSessionsCacheLazy()) != null) {
            cache.remove(id);
        }
    }

    @Override // org.apache.shiro.session.mgt.eis.SessionDAO
    public Collection<Session> getActiveSessions() {
        Cache<Serializable, Session> cache = getActiveSessionsCacheLazy();
        if (cache != null) {
            return cache.values();
        }
        return Collections.emptySet();
    }
}
