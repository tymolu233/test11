package org.apache.shiro.authz.aop;

import org.apache.shiro.aop.AnnotationResolver;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authz/aop/UserAnnotationMethodInterceptor.class */
public class UserAnnotationMethodInterceptor extends AuthorizingAnnotationMethodInterceptor {
    public UserAnnotationMethodInterceptor() {
        super(new UserAnnotationHandler());
    }

    public UserAnnotationMethodInterceptor(AnnotationResolver resolver) {
        super(new UserAnnotationHandler(), resolver);
    }
}
