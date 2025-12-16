package org.apache.tomcat.util.security;

import java.security.PrivilegedAction;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/util/security/PrivilegedSetTccl.class */
public class PrivilegedSetTccl implements PrivilegedAction<Void> {

    /* renamed from: cl */
    private final ClassLoader f566cl;

    /* renamed from: t */
    private final Thread f567t;

    public PrivilegedSetTccl(ClassLoader cl) {
        this(Thread.currentThread(), cl);
    }

    public PrivilegedSetTccl(Thread t, ClassLoader cl) {
        this.f567t = t;
        this.f566cl = cl;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.security.PrivilegedAction
    public Void run() {
        this.f567t.setContextClassLoader(this.f566cl);
        return null;
    }
}
