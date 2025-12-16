package org.apache.shiro.authz.aop;

import org.apache.shiro.aop.MethodInterceptorSupport;
import org.apache.shiro.aop.MethodInvocation;
import org.apache.shiro.authz.AuthorizationException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authz/aop/AuthorizingMethodInterceptor.class */
public abstract class AuthorizingMethodInterceptor extends MethodInterceptorSupport {
    protected abstract void assertAuthorized(MethodInvocation methodInvocation) throws AuthorizationException;

    @Override // org.apache.shiro.aop.MethodInterceptor
    public Object invoke(MethodInvocation methodInvocation) throws Throwable {
        assertAuthorized(methodInvocation);
        return methodInvocation.proceed();
    }
}
