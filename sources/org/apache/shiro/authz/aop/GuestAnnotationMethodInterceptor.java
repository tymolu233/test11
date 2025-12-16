package org.apache.shiro.authz.aop;

import org.apache.shiro.aop.AnnotationResolver;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authz/aop/GuestAnnotationMethodInterceptor.class */
public class GuestAnnotationMethodInterceptor extends AuthorizingAnnotationMethodInterceptor {
    public GuestAnnotationMethodInterceptor() {
        super(new GuestAnnotationHandler());
    }

    public GuestAnnotationMethodInterceptor(AnnotationResolver resolver) {
        super(new GuestAnnotationHandler(), resolver);
    }
}
