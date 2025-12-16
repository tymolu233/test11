package org.apache.commons.collections.functors;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.apache.commons.collections.FunctorException;
import org.apache.commons.collections.Transformer;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/InvokerTransformer.class */
public class InvokerTransformer implements Transformer, Serializable {
    private static final long serialVersionUID = -8653385846894047688L;
    private final String iMethodName;
    private final Class[] iParamTypes;
    private final Object[] iArgs;
    static Class class$org$apache$commons$collections$functors$InvokerTransformer;

    public static Transformer getInstance(String methodName) {
        if (methodName == null) {
            throw new IllegalArgumentException("The method to invoke must not be null");
        }
        return new InvokerTransformer(methodName);
    }

    public static Transformer getInstance(String methodName, Class[] paramTypes, Object[] args) {
        if (methodName == null) {
            throw new IllegalArgumentException("The method to invoke must not be null");
        }
        if ((paramTypes == null && args != null) || ((paramTypes != null && args == null) || (paramTypes != null && args != null && paramTypes.length != args.length))) {
            throw new IllegalArgumentException("The parameter types must match the arguments");
        }
        if (paramTypes == null || paramTypes.length == 0) {
            return new InvokerTransformer(methodName);
        }
        return new InvokerTransformer(methodName, (Class[]) paramTypes.clone(), (Object[]) args.clone());
    }

    private InvokerTransformer(String methodName) {
        this.iMethodName = methodName;
        this.iParamTypes = null;
        this.iArgs = null;
    }

    public InvokerTransformer(String methodName, Class[] paramTypes, Object[] args) {
        this.iMethodName = methodName;
        this.iParamTypes = paramTypes;
        this.iArgs = args;
    }

    @Override // org.apache.commons.collections.Transformer
    public Object transform(Object input) throws NoSuchMethodException, SecurityException {
        if (input == null) {
            return null;
        }
        try {
            Class cls = input.getClass();
            Method method = cls.getMethod(this.iMethodName, this.iParamTypes);
            return method.invoke(input, this.iArgs);
        } catch (IllegalAccessException e) {
            throw new FunctorException(new StringBuffer().append("InvokerTransformer: The method '").append(this.iMethodName).append("' on '").append(input.getClass()).append("' cannot be accessed").toString());
        } catch (NoSuchMethodException e2) {
            throw new FunctorException(new StringBuffer().append("InvokerTransformer: The method '").append(this.iMethodName).append("' on '").append(input.getClass()).append("' does not exist").toString());
        } catch (InvocationTargetException ex) {
            throw new FunctorException(new StringBuffer().append("InvokerTransformer: The method '").append(this.iMethodName).append("' on '").append(input.getClass()).append("' threw an exception").toString(), ex);
        }
    }

    private void writeObject(ObjectOutputStream os) throws IOException {
        Class clsClass$;
        if (class$org$apache$commons$collections$functors$InvokerTransformer == null) {
            clsClass$ = class$("org.apache.commons.collections.functors.InvokerTransformer");
            class$org$apache$commons$collections$functors$InvokerTransformer = clsClass$;
        } else {
            clsClass$ = class$org$apache$commons$collections$functors$InvokerTransformer;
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
        if (class$org$apache$commons$collections$functors$InvokerTransformer == null) {
            clsClass$ = class$("org.apache.commons.collections.functors.InvokerTransformer");
            class$org$apache$commons$collections$functors$InvokerTransformer = clsClass$;
        } else {
            clsClass$ = class$org$apache$commons$collections$functors$InvokerTransformer;
        }
        FunctorUtils.checkUnsafeSerialization(clsClass$);
        is.defaultReadObject();
    }
}
