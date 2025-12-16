package org.apache.shiro.session.mgt.eis;

import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.shiro.cache.AbstractCacheManager;
import org.apache.shiro.cache.Cache;
import org.apache.shiro.cache.CacheException;
import org.apache.shiro.cache.MapCache;
import org.apache.shiro.session.Session;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/mgt/eis/EnterpriseCacheSessionDAO.class */
public class EnterpriseCacheSessionDAO extends CachingSessionDAO {
    public EnterpriseCacheSessionDAO() {
        setCacheManager(new AbstractCacheManager() { // from class: org.apache.shiro.session.mgt.eis.EnterpriseCacheSessionDAO.1
            @Override // org.apache.shiro.cache.AbstractCacheManager
            protected Cache<Serializable, Session> createCache(String name) throws CacheException {
                return new MapCache(name, new ConcurrentHashMap());
            }
        });
    }

    @Override // org.apache.shiro.session.mgt.eis.AbstractSessionDAO
    protected Serializable doCreate(Session session) {
        Serializable sessionId = generateSessionId(session);
        assignSessionId(session, sessionId);
        return sessionId;
    }

    @Override // org.apache.shiro.session.mgt.eis.AbstractSessionDAO
    protected Session doReadSession(Serializable sessionId) {
        return null;
    }

    @Override // org.apache.shiro.session.mgt.eis.CachingSessionDAO
    protected void doUpdate(Session session) {
    }

    @Override // org.apache.shiro.session.mgt.eis.CachingSessionDAO
    protected void doDelete(Session session) {
    }
}
