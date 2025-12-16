package org.apache.commons.collections.functors;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.apache.commons.collections.Factory;
import org.apache.commons.collections.FunctorException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/InstantiateFactory.class */
public class InstantiateFactory implements Factory, Serializable {
    private static final long serialVersionUID = -7732226881069447957L;
    private final Class iClassToInstantiate;
    private final Class[] iParamTypes;
    private final Object[] iArgs;
    private transient Constructor iConstructor;
    static Class class$org$apache$commons$collections$functors$InstantiateFactory;

    public static Factory getInstance(Class classToInstantiate, Class[] paramTypes, Object[] args) {
        if (classToInstantiate == null) {
            throw new IllegalArgumentException("Class to instantiate must not be null");
        }
        if ((paramTypes == null && args != null) || ((paramTypes != null && args == null) || (paramTypes != null && args != null && paramTypes.length != args.length))) {
            throw new IllegalArgumentException("Parameter types must match the arguments");
        }
        if (paramTypes == null || paramTypes.length == 0) {
            return new InstantiateFactory(classToInstantiate);
        }
        return new InstantiateFactory(classToInstantiate, (Class[]) paramTypes.clone(), (Object[]) args.clone());
    }

    public InstantiateFactory(Class classToInstantiate) {
        this.iConstructor = null;
        this.iClassToInstantiate = classToInstantiate;
        this.iParamTypes = null;
        this.iArgs = null;
        findConstructor();
    }

    public InstantiateFactory(Class classToInstantiate, Class[] paramTypes, Object[] args) {
        this.iConstructor = null;
        this.iClassToInstantiate = classToInstantiate;
        this.iParamTypes = paramTypes;
        this.iArgs = args;
        findConstructor();
    }

    private void findConstructor() {
        try {
            this.iConstructor = this.iClassToInstantiate.getConstructor(this.iParamTypes);
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("InstantiateFactory: The constructor must exist and be public ");
        }
    }

    @Override // org.apache.commons.collections.Factory
    public Object create() {
        if (this.iConstructor == null) {
            findConstructor();
        }
        try {
            return this.iConstructor.newInstance(this.iArgs);
        } catch (IllegalAccessException ex) {
            throw new FunctorException("InstantiateFactory: Constructor must be public", ex);
        } catch (InstantiationException ex2) {
            throw new FunctorException("InstantiateFactory: InstantiationException", ex2);
        } catch (InvocationTargetException ex3) {
            throw new FunctorException("InstantiateFactory: Constructor threw an exception", ex3);
        }
    }

    private void writeObject(ObjectOutputStream os) throws IOException {
        Class clsClass$;
        if (class$org$apache$commons$collections$functors$InstantiateFactory == null) {
            clsClass$ = class$("org.apache.commons.collections.functors.InstantiateFactory");
            class$org$apache$commons$collections$functors$InstantiateFactory = clsClass$;
        } else {
            clsClass$ = class$org$apache$commons$collections$functors$InstantiateFactory;
        }
        FunctorUtils.checkUnsafeSerialization(clsClass$);
        os.defaultWriteObject();
    }

    static Class class$(String x0) {
        try {
            return Class.forName(x0);
        } catch (ClassNotFoundException x1) {
            throw new NoClassDefFoundError(x1.getMessage());
        }
    }

    private void readObject(ObjectInputStream is) throws ClassNotFoundException, IOException {
        Class clsClass$;
        if (class$org$apache$commons$collections$functors$InstantiateFactory == null) {
            clsClass$ = class$("org.apache.commons.collections.functors.InstantiateFactory");
            class$org$apache$commons$collections$functors$InstantiateFactory = clsClass$;
        } else {
            clsClass$ = class$org$apache$commons$collections$functors$InstantiateFactory;
        }
        FunctorUtils.checkUnsafeSerialization(clsClass$);
        is.defaultReadObject();
    }
}
