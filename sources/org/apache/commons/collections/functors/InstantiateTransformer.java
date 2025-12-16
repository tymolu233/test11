package org.apache.commons.collections.functors;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.apache.commons.collections.FunctorException;
import org.apache.commons.collections.Transformer;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/InstantiateTransformer.class */
public class InstantiateTransformer implements Transformer, Serializable {
    private static final long serialVersionUID = 3786388740793356347L;
    public static final Transformer NO_ARG_INSTANCE = new InstantiateTransformer();
    private final Class[] iParamTypes;
    private final Object[] iArgs;

    /* renamed from: class$org$apache$commons$collections$functors$InstantiateTransformer */
    static Class f207xfbee869e;

    public static Transformer getInstance(Class[] paramTypes, Object[] args) {
        if ((paramTypes == null && args != null) || ((paramTypes != null && args == null) || (paramTypes != null && args != null && paramTypes.length != args.length))) {
            throw new IllegalArgumentException("Parameter types must match the arguments");
        }
        if (paramTypes == null || paramTypes.length == 0) {
            return NO_ARG_INSTANCE;
        }
        return new InstantiateTransformer((Class[]) paramTypes.clone(), (Object[]) args.clone());
    }

    private InstantiateTransformer() {
        this.iParamTypes = null;
        this.iArgs = null;
    }

    public InstantiateTransformer(Class[] paramTypes, Object[] args) {
        this.iParamTypes = paramTypes;
        this.iArgs = args;
    }

    @Override // org.apache.commons.collections.Transformer
    public Object transform(Object input) throws NoSuchMethodException, SecurityException {
        try {
            if (!(input instanceof Class)) {
                throw new FunctorException(new StringBuffer().append("InstantiateTransformer: Input object was not an instanceof Class, it was a ").append(input == null ? "null object" : input.getClass().getName()).toString());
            }
            Constructor con = ((Class) input).getConstructor(this.iParamTypes);
            return con.newInstance(this.iArgs);
        } catch (IllegalAccessException ex) {
            throw new FunctorException("InstantiateTransformer: Constructor must be public", ex);
        } catch (InstantiationException ex2) {
            throw new FunctorException("InstantiateTransformer: InstantiationException", ex2);
        } catch (NoSuchMethodException e) {
            throw new FunctorException("InstantiateTransformer: The constructor must exist and be public ");
        } catch (InvocationTargetException ex3) {
            throw new FunctorException("InstantiateTransformer: Constructor threw an exception", ex3);
        }
    }

    private void writeObject(ObjectOutputStream os) throws IOException {
        Class clsClass$;
        if (f207xfbee869e == null) {
            clsClass$ = class$("org.apache.commons.collections.functors.InstantiateTransformer");
            f207xfbee869e = clsClass$;
        } else {
            clsClass$ = f207xfbee869e;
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
        if (f207xfbee869e == null) {
            clsClass$ = class$("org.apache.commons.collections.functors.InstantiateTransformer");
            f207xfbee869e = clsClass$;
        } else {
            clsClass$ = f207xfbee869e;
        }
        FunctorUtils.checkUnsafeSerialization(clsClass$);
        is.defaultReadObject();
    }
}
