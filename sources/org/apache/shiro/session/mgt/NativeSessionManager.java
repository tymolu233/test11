package org.apache.shiro.session.mgt;

import java.util.Collection;
import java.util.Date;
import org.apache.shiro.session.InvalidSessionException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/mgt/NativeSessionManager.class */
public interface NativeSessionManager extends SessionManager {
    Date getStartTimestamp(SessionKey sessionKey);

    Date getLastAccessTime(SessionKey sessionKey);

    boolean isValid(SessionKey sessionKey);

    void checkValid(SessionKey sessionKey) throws InvalidSessionException;

    long getTimeout(SessionKey sessionKey) throws InvalidSessionException;

    void setTimeout(SessionKey sessionKey, long j) throws InvalidSessionException;

    void touch(SessionKey sessionKey) throws InvalidSessionException;

    String getHost(SessionKey sessionKey);

    void stop(SessionKey sessionKey) throws InvalidSessionException;

    Collection<Object> getAttributeKeys(SessionKey sessionKey);

    Object getAttribute(SessionKey sessionKey, Object obj) throws InvalidSessionException;

    void setAttribute(SessionKey sessionKey, Object obj, Object obj2) throws InvalidSessionException;

    Object removeAttribute(SessionKey sessionKey, Object obj) throws InvalidSessionException;
}
