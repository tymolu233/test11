package org.apache.tomcat.util.security;

import java.lang.reflect.Field;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedAction;
import org.apache.juli.logging.Log;
import org.apache.juli.logging.LogFactory;
import org.apache.tomcat.util.res.StringManager;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/util/security/PrivilegedSetAccessControlContext.class */
public class PrivilegedSetAccessControlContext implements PrivilegedAction<Void> {
    private static final Log log = LogFactory.getLog((Class<?>) PrivilegedSetAccessControlContext.class);

    /* renamed from: sm */
    private static final StringManager f564sm = StringManager.getManager((Class<?>) PrivilegedSetAccessControlContext.class);
    private static final AccessControlContext acc = AccessController.getContext();
    private static final Field field;

    /* renamed from: t */
    private final Thread f565t;

    static {
        Field f = null;
        try {
            f = Thread.class.getDeclaredField("inheritedAccessControlContext");
            f.setAccessible(true);
        } catch (NoSuchFieldException | SecurityException e) {
            log.warn(f564sm.getString("privilegedSetAccessControlContext.lookupFailed"), e);
        }
        field = f;
    }

    public PrivilegedSetAccessControlContext(Thread t) {
        this.f565t = t;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.security.PrivilegedAction
    public Void run() throws IllegalAccessException, IllegalArgumentException {
        try {
            if (field != null) {
                field.set(this.f565t, acc);
            }
            return null;
        } catch (IllegalAccessException | IllegalArgumentException e) {
            log.warn(f564sm.getString("privilegedSetAccessControlContext.setFailed"), e);
            return null;
        }
    }
}
