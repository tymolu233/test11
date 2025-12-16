package org.apache.commons.collections.functors;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.apache.commons.collections.Factory;
import org.apache.commons.collections.FunctorException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/PrototypeFactory.class */
public class PrototypeFactory {

    /* renamed from: class$org$apache$commons$collections$functors$PrototypeFactory$PrototypeCloneFactory */
    static Class f208xfff14dc2;

    /* renamed from: class$org$apache$commons$collections$functors$PrototypeFactory$PrototypeSerializationFactory */
    static Class f209xbf39ecf;

    /* renamed from: org.apache.commons.collections.functors.PrototypeFactory$1 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/PrototypeFactory$1.class */
    static class C02091 {
    }

    public static Factory getInstance(Object prototype) throws NoSuchMethodException, SecurityException {
        if (prototype == null) {
            return ConstantFactory.NULL_INSTANCE;
        }
        try {
            Method method = prototype.getClass().getMethod("clone", (Class[]) null);
            return new PrototypeCloneFactory(prototype, method, null);
        } catch (NoSuchMethodException e) {
            try {
                prototype.getClass().getConstructor(prototype.getClass());
                return new InstantiateFactory(prototype.getClass(), new Class[]{prototype.getClass()}, new Object[]{prototype});
            } catch (NoSuchMethodException e2) {
                if (prototype instanceof Serializable) {
                    return new PrototypeSerializationFactory((Serializable) prototype, null);
                }
                throw new IllegalArgumentException("The prototype must be cloneable via a public clone method");
            }
        }
    }

    private PrototypeFactory() {
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/PrototypeFactory$PrototypeCloneFactory.class */
    static class PrototypeCloneFactory implements Factory, Serializable {
        private static final long serialVersionUID = 5604271422565175555L;
        private final Object iPrototype;
        private transient Method iCloneMethod;

        PrototypeCloneFactory(Object x0, Method x1, C02091 x2) {
            this(x0, x1);
        }

        private PrototypeCloneFactory(Object prototype, Method method) {
            this.iPrototype = prototype;
            this.iCloneMethod = method;
        }

        private void findCloneMethod() {
            try {
                this.iCloneMethod = this.iPrototype.getClass().getMethod("clone", (Class[]) null);
            } catch (NoSuchMethodException e) {
                throw new IllegalArgumentException("PrototypeCloneFactory: The clone method must exist and be public ");
            }
        }

        @Override // org.apache.commons.collections.Factory
        public Object create() {
            if (this.iCloneMethod == null) {
                findCloneMethod();
            }
            try {
                return this.iCloneMethod.invoke(this.iPrototype, (Object[]) null);
            } catch (IllegalAccessException ex) {
                throw new FunctorException("PrototypeCloneFactory: Clone method must be public", ex);
            } catch (InvocationTargetException ex2) {
                throw new FunctorException("PrototypeCloneFactory: Clone method threw an exception", ex2);
            }
        }

        private void writeObject(ObjectOutputStream os) throws IOException {
            Class clsClass$;
            if (PrototypeFactory.f208xfff14dc2 == null) {
                clsClass$ = PrototypeFactory.class$("org.apache.commons.collections.functors.PrototypeFactory$PrototypeCloneFactory");
                PrototypeFactory.f208xfff14dc2 = clsClass$;
            } else {
                clsClass$ = PrototypeFactory.f208xfff14dc2;
            }
            FunctorUtils.checkUnsafeSerialization(clsClass$);
            os.defaultWriteObject();
        }

        private void readObject(ObjectInputStream is) throws ClassNotFoundException, IOException {
            Class clsClass$;
            if (PrototypeFactory.f208xfff14dc2 == null) {
                clsClass$ = PrototypeFactory.class$("org.apache.commons.collections.functors.PrototypeFactory$PrototypeCloneFactory");
                PrototypeFactory.f208xfff14dc2 = clsClass$;
            } else {
                clsClass$ = PrototypeFactory.f208xfff14dc2;
            }
            FunctorUtils.checkUnsafeSerialization(clsClass$);
            is.defaultReadObject();
        }
    }

    static Class class$(String x0) {
        try {
            return Class.forName(x0);
        } catch (ClassNotFoundException x1) {
            throw new NoClassDefFoundError(x1.getMessage());
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/PrototypeFactory$PrototypeSerializationFactory.class */
    static class PrototypeSerializationFactory implements Factory, Serializable {
        private static final long serialVersionUID = -8704966966139178833L;
        private final Serializable iPrototype;

        PrototypeSerializationFactory(Serializable x0, C02091 x1) {
            this(x0);
        }

        private PrototypeSerializationFactory(Serializable prototype) {
            this.iPrototype = prototype;
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // org.apache.commons.collections.Factory
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object create() throws java.io.IOException {
            /*
                r4 = this;
                java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
                r1 = r0
                r2 = 512(0x200, float:7.17E-43)
                r1.<init>(r2)
                r5 = r0
                r0 = 0
                r6 = r0
                java.io.ObjectOutputStream r0 = new java.io.ObjectOutputStream     // Catch: java.lang.ClassNotFoundException -> L58 java.io.IOException -> L62 java.lang.Throwable -> L6c
                r1 = r0
                r2 = r5
                r1.<init>(r2)     // Catch: java.lang.ClassNotFoundException -> L58 java.io.IOException -> L62 java.lang.Throwable -> L6c
                r7 = r0
                r0 = r7
                r1 = r4
                java.io.Serializable r1 = r1.iPrototype     // Catch: java.lang.ClassNotFoundException -> L58 java.io.IOException -> L62 java.lang.Throwable -> L6c
                r0.writeObject(r1)     // Catch: java.lang.ClassNotFoundException -> L58 java.io.IOException -> L62 java.lang.Throwable -> L6c
                java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream     // Catch: java.lang.ClassNotFoundException -> L58 java.io.IOException -> L62 java.lang.Throwable -> L6c
                r1 = r0
                r2 = r5
                byte[] r2 = r2.toByteArray()     // Catch: java.lang.ClassNotFoundException -> L58 java.io.IOException -> L62 java.lang.Throwable -> L6c
                r1.<init>(r2)     // Catch: java.lang.ClassNotFoundException -> L58 java.io.IOException -> L62 java.lang.Throwable -> L6c
                r6 = r0
                java.io.ObjectInputStream r0 = new java.io.ObjectInputStream     // Catch: java.lang.ClassNotFoundException -> L58 java.io.IOException -> L62 java.lang.Throwable -> L6c
                r1 = r0
                r2 = r6
                r1.<init>(r2)     // Catch: java.lang.ClassNotFoundException -> L58 java.io.IOException -> L62 java.lang.Throwable -> L6c
                r8 = r0
                r0 = r8
                java.lang.Object r0 = r0.readObject()     // Catch: java.lang.ClassNotFoundException -> L58 java.io.IOException -> L62 java.lang.Throwable -> L6c
                r9 = r0
                r0 = r6
                if (r0 == 0) goto L43
                r0 = r6
                r0.close()     // Catch: java.io.IOException -> L46
            L43:
                goto L48
            L46:
                r10 = move-exception
            L48:
                r0 = r5
                if (r0 == 0) goto L50
                r0 = r5
                r0.close()     // Catch: java.io.IOException -> L53
            L50:
                goto L55
            L53:
                r10 = move-exception
            L55:
                r0 = r9
                return r0
            L58:
                r7 = move-exception
                org.apache.commons.collections.FunctorException r0 = new org.apache.commons.collections.FunctorException     // Catch: java.lang.Throwable -> L6c
                r1 = r0
                r2 = r7
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L6c
                throw r0     // Catch: java.lang.Throwable -> L6c
            L62:
                r7 = move-exception
                org.apache.commons.collections.FunctorException r0 = new org.apache.commons.collections.FunctorException     // Catch: java.lang.Throwable -> L6c
                r1 = r0
                r2 = r7
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L6c
                throw r0     // Catch: java.lang.Throwable -> L6c
            L6c:
                r11 = move-exception
                r0 = r6
                if (r0 == 0) goto L76
                r0 = r6
                r0.close()     // Catch: java.io.IOException -> L79
            L76:
                goto L7b
            L79:
                r12 = move-exception
            L7b:
                r0 = r5
                if (r0 == 0) goto L83
                r0 = r5
                r0.close()     // Catch: java.io.IOException -> L86
            L83:
                goto L88
            L86:
                r12 = move-exception
            L88:
                r0 = r11
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections.functors.PrototypeFactory.PrototypeSerializationFactory.create():java.lang.Object");
        }

        private void writeObject(ObjectOutputStream os) throws IOException {
            Class clsClass$;
            if (PrototypeFactory.f209xbf39ecf == null) {
                clsClass$ = PrototypeFactory.class$("org.apache.commons.collections.functors.PrototypeFactory$PrototypeSerializationFactory");
                PrototypeFactory.f209xbf39ecf = clsClass$;
            } else {
                clsClass$ = PrototypeFactory.f209xbf39ecf;
            }
            FunctorUtils.checkUnsafeSerialization(clsClass$);
            os.defaultWriteObject();
        }

        private void readObject(ObjectInputStream is) throws ClassNotFoundException, IOException {
            Class clsClass$;
            if (PrototypeFactory.f209xbf39ecf == null) {
                clsClass$ = PrototypeFactory.class$("org.apache.commons.collections.functors.PrototypeFactory$PrototypeSerializationFactory");
                PrototypeFactory.f209xbf39ecf = clsClass$;
            } else {
                clsClass$ = PrototypeFactory.f209xbf39ecf;
            }
            FunctorUtils.checkUnsafeSerialization(clsClass$);
            is.defaultReadObject();
        }
    }
}
