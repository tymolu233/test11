package org.apache.shiro.authz;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authz/Permission.class */
public interface Permission {
    boolean implies(Permission permission);
}
