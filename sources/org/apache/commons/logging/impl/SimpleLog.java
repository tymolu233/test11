package org.apache.commons.logging.impl;

import java.security.PrivilegedAction;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-logging-1.2.jar:org/apache/commons/logging/impl/SimpleLog.class
 */
@Deprecated
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-jcl-5.3.23.jar:org/apache/commons/logging/impl/SimpleLog.class */
public class SimpleLog extends NoOpLog {
    public SimpleLog(String name) {
        super(name);
        System.out.println(SimpleLog.class.getName() + " is deprecated and equivalent to NoOpLog in spring-jcl. Use a standard LogFactory.getLog(Class/String) call instead.");
    }

    /* renamed from: org.apache.commons.logging.impl.SimpleLog$1 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-logging-1.2.jar:org/apache/commons/logging/impl/SimpleLog$1.class */
    static class C02261 implements PrivilegedAction {
        private final String val$name;

        C02261(String str) {
            this.val$name = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            ClassLoader threadCL = SimpleLog.access$000();
            if (threadCL != null) {
                return threadCL.getResourceAsStream(this.val$name);
            }
            return ClassLoader.getSystemResourceAsStream(this.val$name);
        }
    }
}
