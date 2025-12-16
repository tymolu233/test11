package org.apache.catalina.mbeans;

import org.apache.tomcat.util.modeler.ManagedBean;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/mbeans/MemoryUserDatabaseMBean.class */
public class MemoryUserDatabaseMBean extends SparseUserDatabaseMBean {
    protected final ManagedBean managed = this.registry.findManagedBean("MemoryUserDatabase");
}
