package org.apache.shiro.session.mgt.eis;

import java.io.Serializable;
import java.util.UUID;
import org.apache.shiro.session.Session;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/mgt/eis/JavaUuidSessionIdGenerator.class */
public class JavaUuidSessionIdGenerator implements SessionIdGenerator {
    @Override // org.apache.shiro.session.mgt.eis.SessionIdGenerator
    public Serializable generateId(Session session) {
        return UUID.randomUUID().toString();
    }
}
