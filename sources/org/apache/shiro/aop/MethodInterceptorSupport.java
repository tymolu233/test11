package org.apache.shiro.aop;

import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/aop/MethodInterceptorSupport.class */
public abstract class MethodInterceptorSupport implements MethodInterceptor {
    protected Subject getSubject() {
        return SecurityUtils.getSubject();
    }
}
