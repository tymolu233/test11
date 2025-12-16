package org.apache.commons.beanutils;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/MethodUtils.class */
public class MethodUtils {
    private static boolean loggedAccessibleWarning = false;
    private static boolean CACHE_METHODS = true;
    private static final Class<?>[] EMPTY_CLASS_PARAMETERS = new Class[0];
    private static final Object[] EMPTY_OBJECT_ARRAY = new Object[0];
    private static final Map<MethodDescriptor, Reference<Method>> cache = Collections.synchronizedMap(new WeakHashMap());

    public static synchronized void setCacheMethods(boolean cacheMethods) {
        CACHE_METHODS = cacheMethods;
        if (!CACHE_METHODS) {
            clearCache();
        }
    }

    public static synchronized int clearCache() {
        int size = cache.size();
        cache.clear();
        return size;
    }

    public static Object invokeMethod(Object object, String methodName, Object arg) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Object[] args = toArray(arg);
        return invokeMethod(object, methodName, args);
    }

    public static Object invokeMethod(Object object, String methodName, Object[] args) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (args == null) {
            args = EMPTY_OBJECT_ARRAY;
        }
        int arguments = args.length;
        Class<?>[] parameterTypes = new Class[arguments];
        for (int i = 0; i < arguments; i++) {
            parameterTypes[i] = args[i].getClass();
        }
        return invokeMethod(object, methodName, args, parameterTypes);
    }

    public static Object invokeMethod(Object object, String methodName, Object[] args, Class<?>[] parameterTypes) throws IllegalAccessException, NoSuchMethodException, SecurityException, InvocationTargetException {
        if (parameterTypes == null) {
            parameterTypes = EMPTY_CLASS_PARAMETERS;
        }
        if (args == null) {
            args = EMPTY_OBJECT_ARRAY;
        }
        Method method = getMatchingAccessibleMethod(object.getClass(), methodName, parameterTypes);
        if (method == null) {
            throw new NoSuchMethodException("No such accessible method: " + methodName + "() on object: " + object.getClass().getName());
        }
        return method.invoke(object, args);
    }

    public static Object invokeExactMethod(Object object, String methodName, Object arg) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Object[] args = toArray(arg);
        return invokeExactMethod(object, methodName, args);
    }

    public static Object invokeExactMethod(Object object, String methodName, Object[] args) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (args == null) {
            args = EMPTY_OBJECT_ARRAY;
        }
        int arguments = args.length;
        Class<?>[] parameterTypes = new Class[arguments];
        for (int i = 0; i < arguments; i++) {
            parameterTypes[i] = args[i].getClass();
        }
        return invokeExactMethod(object, methodName, args, parameterTypes);
    }

    public static Object invokeExactMethod(Object object, String methodName, Object[] args, Class<?>[] parameterTypes) throws IllegalAccessException, NoSuchMethodException, SecurityException, InvocationTargetException {
        if (args == null) {
            args = EMPTY_OBJECT_ARRAY;
        }
        if (parameterTypes == null) {
            parameterTypes = EMPTY_CLASS_PARAMETERS;
        }
        Method method = getAccessibleMethod(object.getClass(), methodName, parameterTypes);
        if (method == null) {
            throw new NoSuchMethodException("No such accessible method: " + methodName + "() on object: " + object.getClass().getName());
        }
        return method.invoke(object, args);
    }

    public static Object invokeExactStaticMethod(Class<?> objectClass, String methodName, Object[] args, Class<?>[] parameterTypes) throws IllegalAccessException, NoSuchMethodException, SecurityException, InvocationTargetException {
        if (args == null) {
            args = EMPTY_OBJECT_ARRAY;
        }
        if (parameterTypes == null) {
            parameterTypes = EMPTY_CLASS_PARAMETERS;
        }
        Method method = getAccessibleMethod(objectClass, methodName, parameterTypes);
        if (method == null) {
            throw new NoSuchMethodException("No such accessible method: " + methodName + "() on class: " + objectClass.getName());
        }
        return method.invoke(null, args);
    }

    public static Object invokeStaticMethod(Class<?> objectClass, String methodName, Object arg) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Object[] args = toArray(arg);
        return invokeStaticMethod(objectClass, methodName, args);
    }

    public static Object invokeStaticMethod(Class<?> objectClass, String methodName, Object[] args) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (args == null) {
            args = EMPTY_OBJECT_ARRAY;
        }
        int arguments = args.length;
        Class<?>[] parameterTypes = new Class[arguments];
        for (int i = 0; i < arguments; i++) {
            parameterTypes[i] = args[i].getClass();
        }
        return invokeStaticMethod(objectClass, methodName, args, parameterTypes);
    }

    public static Object invokeStaticMethod(Class<?> objectClass, String methodName, Object[] args, Class<?>[] parameterTypes) throws IllegalAccessException, NoSuchMethodException, SecurityException, InvocationTargetException {
        if (parameterTypes == null) {
            parameterTypes = EMPTY_CLASS_PARAMETERS;
        }
        if (args == null) {
            args = EMPTY_OBJECT_ARRAY;
        }
        Method method = getMatchingAccessibleMethod(objectClass, methodName, parameterTypes);
        if (method == null) {
            throw new NoSuchMethodException("No such accessible method: " + methodName + "() on class: " + objectClass.getName());
        }
        return method.invoke(null, args);
    }

    public static Object invokeExactStaticMethod(Class<?> objectClass, String methodName, Object arg) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Object[] args = toArray(arg);
        return invokeExactStaticMethod(objectClass, methodName, args);
    }

    public static Object invokeExactStaticMethod(Class<?> objectClass, String methodName, Object[] args) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (args == null) {
            args = EMPTY_OBJECT_ARRAY;
        }
        int arguments = args.length;
        Class<?>[] parameterTypes = new Class[arguments];
        for (int i = 0; i < arguments; i++) {
            parameterTypes[i] = args[i].getClass();
        }
        return invokeExactStaticMethod(objectClass, methodName, args, parameterTypes);
    }

    private static Object[] toArray(Object arg) {
        Object[] args = null;
        if (arg != null) {
            args = new Object[]{arg};
        }
        return args;
    }

    public static Method getAccessibleMethod(Class<?> clazz, String methodName, Class<?> parameterType) {
        Class<?>[] parameterTypes = {parameterType};
        return getAccessibleMethod(clazz, methodName, parameterTypes);
    }

    public static Method getAccessibleMethod(Class<?> clazz, String methodName, Class<?>[] parameterTypes) throws SecurityException {
        try {
            MethodDescriptor md = new MethodDescriptor(clazz, methodName, parameterTypes, true);
            Method method = getCachedMethod(md);
            if (method != null) {
                return method;
            }
            Method method2 = getAccessibleMethod(clazz, clazz.getMethod(methodName, parameterTypes));
            cacheMethod(md, method2);
            return method2;
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    public static Method getAccessibleMethod(Method method) {
        if (method == null) {
            return null;
        }
        return getAccessibleMethod(method.getDeclaringClass(), method);
    }

    public static Method getAccessibleMethod(Class<?> clazz, Method method) throws NoSuchMethodException, SecurityException {
        if (method == null || !Modifier.isPublic(method.getModifiers())) {
            return null;
        }
        boolean sameClass = true;
        if (clazz == null) {
            clazz = method.getDeclaringClass();
        } else {
            sameClass = clazz.equals(method.getDeclaringClass());
            if (!method.getDeclaringClass().isAssignableFrom(clazz)) {
                throw new IllegalArgumentException(clazz.getName() + " is not assignable from " + method.getDeclaringClass().getName());
            }
        }
        if (Modifier.isPublic(clazz.getModifiers())) {
            if (!sameClass && !Modifier.isPublic(method.getDeclaringClass().getModifiers())) {
                setMethodAccessible(method);
            }
            return method;
        }
        String methodName = method.getName();
        Class<?>[] parameterTypes = method.getParameterTypes();
        Method method2 = getAccessibleMethodFromInterfaceNest(clazz, methodName, parameterTypes);
        if (method2 == null) {
            method2 = getAccessibleMethodFromSuperclass(clazz, methodName, parameterTypes);
        }
        return method2;
    }

    private static Method getAccessibleMethodFromSuperclass(Class<?> clazz, String methodName, Class<?>[] parameterTypes) {
        Class<?> superclass = clazz.getSuperclass();
        while (true) {
            Class<?> parentClazz = superclass;
            if (parentClazz != null) {
                if (Modifier.isPublic(parentClazz.getModifiers())) {
                    try {
                        return parentClazz.getMethod(methodName, parameterTypes);
                    } catch (NoSuchMethodException e) {
                        return null;
                    }
                }
                superclass = parentClazz.getSuperclass();
            } else {
                return null;
            }
        }
    }

    private static Method getAccessibleMethodFromInterfaceNest(Class<?> clazz, String methodName, Class<?>[] parameterTypes) throws NoSuchMethodException, SecurityException {
        Method method = null;
        while (clazz != null) {
            Class<?>[] interfaces = clazz.getInterfaces();
            for (int i = 0; i < interfaces.length; i++) {
                if (Modifier.isPublic(interfaces[i].getModifiers())) {
                    try {
                        method = interfaces[i].getDeclaredMethod(methodName, parameterTypes);
                    } catch (NoSuchMethodException e) {
                    }
                    if (method != null) {
                        return method;
                    }
                    method = getAccessibleMethodFromInterfaceNest(interfaces[i], methodName, parameterTypes);
                    if (method != null) {
                        return method;
                    }
                }
            }
            clazz = clazz.getSuperclass();
        }
        return null;
    }

    public static Method getMatchingAccessibleMethod(Class<?> clazz, String methodName, Class<?>[] parameterTypes) throws NoSuchMethodException, SecurityException {
        Log log = LogFactory.getLog((Class<?>) MethodUtils.class);
        if (log.isTraceEnabled()) {
            log.trace("Matching name=" + methodName + " on " + clazz);
        }
        MethodDescriptor md = new MethodDescriptor(clazz, methodName, parameterTypes, false);
        try {
            Method method = getCachedMethod(md);
            if (method != null) {
                return method;
            }
            Method method2 = clazz.getMethod(methodName, parameterTypes);
            if (log.isTraceEnabled()) {
                log.trace("Found straight match: " + method2);
                log.trace("isPublic:" + Modifier.isPublic(method2.getModifiers()));
            }
            setMethodAccessible(method2);
            cacheMethod(md, method2);
            return method2;
        } catch (NoSuchMethodException e) {
            int paramSize = parameterTypes.length;
            Method bestMatch = null;
            Method[] methods = clazz.getMethods();
            float bestMatchCost = Float.MAX_VALUE;
            for (Method method22 : methods) {
                if (method22.getName().equals(methodName)) {
                    if (log.isTraceEnabled()) {
                        log.trace("Found matching name:");
                        log.trace(method22);
                    }
                    Class<?>[] methodsParams = method22.getParameterTypes();
                    int methodParamSize = methodsParams.length;
                    if (methodParamSize == paramSize) {
                        boolean match = true;
                        int n = 0;
                        while (true) {
                            if (n >= methodParamSize) {
                                break;
                            }
                            if (log.isTraceEnabled()) {
                                log.trace("Param=" + parameterTypes[n].getName());
                                log.trace("Method=" + methodsParams[n].getName());
                            }
                            if (isAssignmentCompatible(methodsParams[n], parameterTypes[n])) {
                                n++;
                            } else {
                                if (log.isTraceEnabled()) {
                                    log.trace(methodsParams[n] + " is not assignable from " + parameterTypes[n]);
                                }
                                match = false;
                            }
                        }
                        if (match) {
                            Method method3 = getAccessibleMethod(clazz, method22);
                            if (method3 != null) {
                                if (log.isTraceEnabled()) {
                                    log.trace(method3 + " accessible version of " + method22);
                                }
                                setMethodAccessible(method3);
                                float myCost = getTotalTransformationCost(parameterTypes, method3.getParameterTypes());
                                if (myCost < bestMatchCost) {
                                    bestMatch = method3;
                                    bestMatchCost = myCost;
                                }
                            }
                            log.trace("Couldn't find accessible method.");
                        }
                    }
                }
            }
            if (bestMatch != null) {
                cacheMethod(md, bestMatch);
            } else {
                log.trace("No match found.");
            }
            return bestMatch;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void setMethodAccessible(java.lang.reflect.Method r4) {
        /*
            r0 = r4
            boolean r0 = r0.isAccessible()     // Catch: java.lang.SecurityException -> Lf
            if (r0 != 0) goto Lc
            r0 = r4
            r1 = 1
            r0.setAccessible(r1)     // Catch: java.lang.SecurityException -> Lf
        Lc:
            goto L7e
        Lf:
            r5 = move-exception
            java.lang.Class<org.apache.commons.beanutils.MethodUtils> r0 = org.apache.commons.beanutils.MethodUtils.class
            org.apache.commons.logging.Log r0 = org.apache.commons.logging.LogFactory.getLog(r0)
            r6 = r0
            boolean r0 = org.apache.commons.beanutils.MethodUtils.loggedAccessibleWarning
            if (r0 != 0) goto L75
            r0 = 0
            r7 = r0
            java.lang.String r0 = "java.specification.version"
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.SecurityException -> L61
            r8 = r0
            r0 = r8
            r1 = 0
            char r0 = r0.charAt(r1)     // Catch: java.lang.SecurityException -> L61
            r1 = 49
            if (r0 != r1) goto L5e
            r0 = r8
            r1 = 2
            char r0 = r0.charAt(r1)     // Catch: java.lang.SecurityException -> L61
            r1 = 48
            if (r0 == r1) goto L5c
            r0 = r8
            r1 = 2
            char r0 = r0.charAt(r1)     // Catch: java.lang.SecurityException -> L61
            r1 = 49
            if (r0 == r1) goto L5c
            r0 = r8
            r1 = 2
            char r0 = r0.charAt(r1)     // Catch: java.lang.SecurityException -> L61
            r1 = 50
            if (r0 == r1) goto L5c
            r0 = r8
            r1 = 2
            char r0 = r0.charAt(r1)     // Catch: java.lang.SecurityException -> L61
            r1 = 51
            if (r0 != r1) goto L5e
        L5c:
            r0 = 1
            r7 = r0
        L5e:
            goto L65
        L61:
            r8 = move-exception
            r0 = 1
            r7 = r0
        L65:
            r0 = r7
            if (r0 == 0) goto L71
            r0 = r6
            java.lang.String r1 = "Current Security Manager restricts use of workarounds for reflection bugs  in pre-1.4 JVMs."
            r0.warn(r1)
        L71:
            r0 = 1
            org.apache.commons.beanutils.MethodUtils.loggedAccessibleWarning = r0
        L75:
            r0 = r6
            java.lang.String r1 = "Cannot setAccessible on method. Therefore cannot use jvm access bug workaround."
            r2 = r5
            r0.debug(r1, r2)
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.beanutils.MethodUtils.setMethodAccessible(java.lang.reflect.Method):void");
    }

    private static float getTotalTransformationCost(Class<?>[] srcArgs, Class<?>[] destArgs) {
        float totalCost = 0.0f;
        for (int i = 0; i < srcArgs.length; i++) {
            Class<?> srcClass = srcArgs[i];
            Class<?> destClass = destArgs[i];
            totalCost += getObjectTransformationCost(srcClass, destClass);
        }
        return totalCost;
    }

    private static float getObjectTransformationCost(Class<?> srcClass, Class<?> destClass) {
        Class<?> destClassWrapperClazz;
        float cost = 0.0f;
        while (true) {
            if (srcClass != null && !destClass.equals(srcClass)) {
                if (destClass.isPrimitive() && (destClassWrapperClazz = getPrimitiveWrapper(destClass)) != null && destClassWrapperClazz.equals(srcClass)) {
                    cost += 0.25f;
                    break;
                }
                if (destClass.isInterface() && isAssignmentCompatible(destClass, srcClass)) {
                    cost += 0.25f;
                    break;
                }
                cost += 1.0f;
                srcClass = srcClass.getSuperclass();
            } else {
                break;
            }
        }
        if (srcClass == null) {
            cost += 1.5f;
        }
        return cost;
    }

    public static final boolean isAssignmentCompatible(Class<?> parameterType, Class<?> parameterization) {
        Class<?> parameterWrapperClazz;
        if (parameterType.isAssignableFrom(parameterization)) {
            return true;
        }
        if (parameterType.isPrimitive() && (parameterWrapperClazz = getPrimitiveWrapper(parameterType)) != null) {
            return parameterWrapperClazz.equals(parameterization);
        }
        return false;
    }

    public static Class<?> getPrimitiveWrapper(Class<?> primitiveType) {
        if (Boolean.TYPE.equals(primitiveType)) {
            return Boolean.class;
        }
        if (Float.TYPE.equals(primitiveType)) {
            return Float.class;
        }
        if (Long.TYPE.equals(primitiveType)) {
            return Long.class;
        }
        if (Integer.TYPE.equals(primitiveType)) {
            return Integer.class;
        }
        if (Short.TYPE.equals(primitiveType)) {
            return Short.class;
        }
        if (Byte.TYPE.equals(primitiveType)) {
            return Byte.class;
        }
        if (Double.TYPE.equals(primitiveType)) {
            return Double.class;
        }
        if (Character.TYPE.equals(primitiveType)) {
            return Character.class;
        }
        return null;
    }

    public static Class<?> getPrimitiveType(Class<?> wrapperType) {
        if (Boolean.class.equals(wrapperType)) {
            return Boolean.TYPE;
        }
        if (Float.class.equals(wrapperType)) {
            return Float.TYPE;
        }
        if (Long.class.equals(wrapperType)) {
            return Long.TYPE;
        }
        if (Integer.class.equals(wrapperType)) {
            return Integer.TYPE;
        }
        if (Short.class.equals(wrapperType)) {
            return Short.TYPE;
        }
        if (Byte.class.equals(wrapperType)) {
            return Byte.TYPE;
        }
        if (Double.class.equals(wrapperType)) {
            return Double.TYPE;
        }
        if (Character.class.equals(wrapperType)) {
            return Character.TYPE;
        }
        Log log = LogFactory.getLog((Class<?>) MethodUtils.class);
        if (log.isDebugEnabled()) {
            log.debug("Not a known primitive wrapper class: " + wrapperType);
            return null;
        }
        return null;
    }

    public static Class<?> toNonPrimitiveClass(Class<?> clazz) {
        if (clazz.isPrimitive()) {
            Class<?> primitiveClazz = getPrimitiveWrapper(clazz);
            if (primitiveClazz != null) {
                return primitiveClazz;
            }
            return clazz;
        }
        return clazz;
    }

    private static Method getCachedMethod(MethodDescriptor md) {
        Reference<Method> methodRef;
        if (CACHE_METHODS && (methodRef = cache.get(md)) != null) {
            return methodRef.get();
        }
        return null;
    }

    private static void cacheMethod(MethodDescriptor md, Method method) {
        if (CACHE_METHODS && method != null) {
            cache.put(md, new WeakReference(method));
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/MethodUtils$MethodDescriptor.class */
    private static class MethodDescriptor {
        private final Class<?> cls;
        private final String methodName;
        private final Class<?>[] paramTypes;
        private final boolean exact;
        private final int hashCode;

        public MethodDescriptor(Class<?> cls, String methodName, Class<?>[] paramTypes, boolean exact) {
            if (cls == null) {
                throw new IllegalArgumentException("Class cannot be null");
            }
            if (methodName != null) {
                paramTypes = paramTypes == null ? MethodUtils.EMPTY_CLASS_PARAMETERS : paramTypes;
                this.cls = cls;
                this.methodName = methodName;
                this.paramTypes = paramTypes;
                this.exact = exact;
                this.hashCode = methodName.length();
                return;
            }
            throw new IllegalArgumentException("Method Name cannot be null");
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof MethodDescriptor)) {
                return false;
            }
            MethodDescriptor md = (MethodDescriptor) obj;
            return this.exact == md.exact && this.methodName.equals(md.methodName) && this.cls.equals(md.cls) && Arrays.equals(this.paramTypes, md.paramTypes);
        }

        public int hashCode() {
            return this.hashCode;
        }
    }
}
