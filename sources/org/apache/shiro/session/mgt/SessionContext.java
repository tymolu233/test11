package org.apache.shiro.session.mgt;

import java.io.Serializable;
import java.util.Map;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/mgt/SessionContext.class */
public interface SessionContext extends Map<String, Object> {
    void setHost(String str);

    String getHost();

    Serializable getSessionId();

    void setSessionId(Serializable serializable);
}
