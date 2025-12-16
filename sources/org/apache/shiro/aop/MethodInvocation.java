package org.apache.shiro.aop;

import java.lang.reflect.Method;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/aop/MethodInvocation.class */
public interface MethodInvocation {
    Object proceed() throws Throwable;

    Method getMethod();

    Object[] getArguments();

    Object getThis();
}
