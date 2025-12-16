package org.apache.commons.beanutils;

import ch.qos.logback.core.joran.util.beans.BeanUtil;
import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/MappedPropertyDescriptor.class */
public class MappedPropertyDescriptor extends PropertyDescriptor {
    private Reference<Class<?>> mappedPropertyTypeRef;
    private MappedMethodReference mappedReadMethodRef;
    private MappedMethodReference mappedWriteMethodRef;
    private static final Class<?>[] STRING_CLASS_PARAMETER = {String.class};

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
    public MappedPropertyDescriptor(String propertyName, Class<?> beanClass) throws NoSuchMethodException, SecurityException, IntrospectionException {
        super(propertyName, (Method) null, (Method) null);
        if (propertyName == null || propertyName.length() == 0) {
            throw new IntrospectionException("bad property name: " + propertyName + " on class: " + beanClass.getClass().getName());
        }
        setName(propertyName);
        String base = capitalizePropertyName(propertyName);
        Method mappedReadMethod = null;
        Method mappedWriteMethod = null;
        try {
            try {
                mappedReadMethod = getMethod(beanClass, BeanUtil.PREFIX_GETTER_GET + base, STRING_CLASS_PARAMETER);
            } catch (IntrospectionException e) {
                mappedReadMethod = getMethod(beanClass, BeanUtil.PREFIX_GETTER_IS + base, STRING_CLASS_PARAMETER);
            }
            Class<?>[] params = {String.class, mappedReadMethod.getReturnType()};
            mappedWriteMethod = getMethod(beanClass, "set" + base, params);
        } catch (IntrospectionException e2) {
        }
        mappedWriteMethod = mappedReadMethod == null ? getMethod(beanClass, "set" + base, 2) : mappedWriteMethod;
        if (mappedReadMethod == null && mappedWriteMethod == null) {
            throw new IntrospectionException("Property '" + propertyName + "' not found on " + beanClass.getName());
        }
        this.mappedReadMethodRef = new MappedMethodReference(mappedReadMethod);
        this.mappedWriteMethodRef = new MappedMethodReference(mappedWriteMethod);
        findMappedPropertyType();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
    public MappedPropertyDescriptor(String propertyName, Class<?> beanClass, String mappedGetterName, String mappedSetterName) throws NoSuchMethodException, SecurityException, IntrospectionException {
        Method mappedWriteMethod;
        super(propertyName, (Method) null, (Method) null);
        if (propertyName == null || propertyName.length() == 0) {
            throw new IntrospectionException("bad property name: " + propertyName);
        }
        setName(propertyName);
        Method mappedReadMethod = getMethod(beanClass, mappedGetterName, STRING_CLASS_PARAMETER);
        if (mappedReadMethod != null) {
            Class<?>[] params = {String.class, mappedReadMethod.getReturnType()};
            mappedWriteMethod = getMethod(beanClass, mappedSetterName, params);
        } else {
            mappedWriteMethod = getMethod(beanClass, mappedSetterName, 2);
        }
        this.mappedReadMethodRef = new MappedMethodReference(mappedReadMethod);
        this.mappedWriteMethodRef = new MappedMethodReference(mappedWriteMethod);
        findMappedPropertyType();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
    public MappedPropertyDescriptor(String propertyName, Method mappedGetter, Method mappedSetter) throws IntrospectionException {
        super(propertyName, mappedGetter, mappedSetter);
        if (propertyName == null || propertyName.length() == 0) {
            throw new IntrospectionException("bad property name: " + propertyName);
        }
        setName(propertyName);
        this.mappedReadMethodRef = new MappedMethodReference(mappedGetter);
        this.mappedWriteMethodRef = new MappedMethodReference(mappedSetter);
        findMappedPropertyType();
    }

    public Class<?> getMappedPropertyType() {
        return this.mappedPropertyTypeRef.get();
    }

    public Method getMappedReadMethod() {
        return this.mappedReadMethodRef.get();
    }

    public void setMappedReadMethod(Method mappedGetter) throws IntrospectionException {
        this.mappedReadMethodRef = new MappedMethodReference(mappedGetter);
        findMappedPropertyType();
    }

    public Method getMappedWriteMethod() {
        return this.mappedWriteMethodRef.get();
    }

    public void setMappedWriteMethod(Method mappedSetter) throws IntrospectionException {
        this.mappedWriteMethodRef = new MappedMethodReference(mappedSetter);
        findMappedPropertyType();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
    private void findMappedPropertyType() throws IntrospectionException {
        try {
            Method mappedReadMethod = getMappedReadMethod();
            Method mappedWriteMethod = getMappedWriteMethod();
            Class<?> mappedPropertyType = null;
            if (mappedReadMethod != null) {
                if (mappedReadMethod.getParameterTypes().length != 1) {
                    throw new IntrospectionException("bad mapped read method arg count");
                }
                mappedPropertyType = mappedReadMethod.getReturnType();
                if (mappedPropertyType == Void.TYPE) {
                    throw new IntrospectionException("mapped read method " + mappedReadMethod.getName() + " returns void");
                }
            }
            if (mappedWriteMethod != null) {
                Class<?>[] params = mappedWriteMethod.getParameterTypes();
                if (params.length != 2) {
                    throw new IntrospectionException("bad mapped write method arg count");
                }
                if (mappedPropertyType != null && mappedPropertyType != params[1]) {
                    throw new IntrospectionException("type mismatch between mapped read and write methods");
                }
                mappedPropertyType = params[1];
            }
            this.mappedPropertyTypeRef = new SoftReference(mappedPropertyType);
        } catch (IntrospectionException ex) {
            throw ex;
        }
    }

    private static String capitalizePropertyName(String s) {
        if (s.length() == 0) {
            return s;
        }
        char[] chars = s.toCharArray();
        chars[0] = Character.toUpperCase(chars[0]);
        return new String(chars);
    }

    private static Method internalGetMethod(Class<?> initial, String methodName, int parameterCount) throws SecurityException {
        Class<?> superclass = initial;
        while (true) {
            Class<?> clazz = superclass;
            if (clazz != null) {
                Method[] methods = clazz.getDeclaredMethods();
                for (Method method : methods) {
                    if (method != null) {
                        int mods = method.getModifiers();
                        if (Modifier.isPublic(mods) && !Modifier.isStatic(mods) && method.getName().equals(methodName) && method.getParameterTypes().length == parameterCount) {
                            return method;
                        }
                    }
                }
                superclass = clazz.getSuperclass();
            } else {
                Class<?>[] interfaces = initial.getInterfaces();
                for (Class<?> interface1 : interfaces) {
                    Method method2 = internalGetMethod(interface1, methodName, parameterCount);
                    if (method2 != null) {
                        return method2;
                    }
                }
                return null;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
    private static Method getMethod(Class<?> clazz, String methodName, int parameterCount) throws SecurityException, IntrospectionException {
        if (methodName == null) {
            return null;
        }
        Method method = internalGetMethod(clazz, methodName, parameterCount);
        if (method != null) {
            return method;
        }
        throw new IntrospectionException("No method \"" + methodName + "\" with " + parameterCount + " parameter(s)");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
    private static Method getMethod(Class<?> clazz, String methodName, Class<?>[] parameterTypes) throws NoSuchMethodException, SecurityException, IntrospectionException {
        if (methodName == null) {
            return null;
        }
        Method method = MethodUtils.getMatchingAccessibleMethod(clazz, methodName, parameterTypes);
        if (method != null) {
            return method;
        }
        int parameterCount = parameterTypes == null ? 0 : parameterTypes.length;
        throw new IntrospectionException("No method \"" + methodName + "\" with " + parameterCount + " parameter(s) of matching types.");
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/MappedPropertyDescriptor$MappedMethodReference.class */
    private static class MappedMethodReference {
        private String className;
        private String methodName;
        private Reference<Method> methodRef;
        private Reference<Class<?>> classRef;
        private Reference<Class<?>> writeParamTypeRef0;
        private Reference<Class<?>> writeParamTypeRef1;
        private String[] writeParamClassNames;

        MappedMethodReference(Method m) {
            if (m != null) {
                this.className = m.getDeclaringClass().getName();
                this.methodName = m.getName();
                this.methodRef = new SoftReference(m);
                this.classRef = new WeakReference(m.getDeclaringClass());
                Class<?>[] types = m.getParameterTypes();
                if (types.length == 2) {
                    this.writeParamTypeRef0 = new WeakReference(types[0]);
                    this.writeParamTypeRef1 = new WeakReference(types[1]);
                    this.writeParamClassNames = new String[2];
                    this.writeParamClassNames[0] = types[0].getName();
                    this.writeParamClassNames[1] = types[1].getName();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Method get() throws NoSuchMethodException, SecurityException {
            Class<?>[] paramTypes;
            if (this.methodRef == null) {
                return null;
            }
            Method m = this.methodRef.get();
            if (m == null) {
                Class<?> clazz = this.classRef.get();
                if (clazz == null) {
                    clazz = reLoadClass();
                    if (clazz != null) {
                        this.classRef = new WeakReference(clazz);
                    }
                }
                if (clazz == null) {
                    throw new RuntimeException("Method " + this.methodName + " for " + this.className + " could not be reconstructed - class reference has gone");
                }
                if (this.writeParamClassNames == null) {
                    paramTypes = MappedPropertyDescriptor.STRING_CLASS_PARAMETER;
                } else {
                    paramTypes = new Class[2];
                    paramTypes[0] = this.writeParamTypeRef0.get();
                    if (paramTypes[0] == null) {
                        paramTypes[0] = reLoadClass(this.writeParamClassNames[0]);
                        if (paramTypes[0] != null) {
                            this.writeParamTypeRef0 = new WeakReference(paramTypes[0]);
                        }
                    }
                    paramTypes[1] = this.writeParamTypeRef1.get();
                    if (paramTypes[1] == null) {
                        paramTypes[1] = reLoadClass(this.writeParamClassNames[1]);
                        if (paramTypes[1] != null) {
                            this.writeParamTypeRef1 = new WeakReference(paramTypes[1]);
                        }
                    }
                }
                try {
                    m = clazz.getMethod(this.methodName, paramTypes);
                    this.methodRef = new SoftReference(m);
                } catch (NoSuchMethodException e) {
                    throw new RuntimeException("Method " + this.methodName + " for " + this.className + " could not be reconstructed - method not found");
                }
            }
            return m;
        }

        private Class<?> reLoadClass() {
            return reLoadClass(this.className);
        }

        private Class<?> reLoadClass(String name) {
            ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
            if (classLoader != null) {
                try {
                    return classLoader.loadClass(name);
                } catch (ClassNotFoundException e) {
                }
            }
            try {
                return MappedPropertyDescriptor.class.getClassLoader().loadClass(name);
            } catch (ClassNotFoundException e2) {
                return null;
            }
        }
    }
}
