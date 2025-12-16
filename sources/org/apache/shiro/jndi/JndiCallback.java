package org.apache.shiro.jndi;

import javax.naming.Context;
import javax.naming.NamingException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/jndi/JndiCallback.class */
public interface JndiCallback {
    Object doInContext(Context context) throws NamingException;
}
