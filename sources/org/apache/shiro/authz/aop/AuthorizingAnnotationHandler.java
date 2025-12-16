package org.apache.shiro.authz.aop;

import java.lang.annotation.Annotation;
import org.apache.shiro.aop.AnnotationHandler;
import org.apache.shiro.authz.AuthorizationException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authz/aop/AuthorizingAnnotationHandler.class */
public abstract class AuthorizingAnnotationHandler extends AnnotationHandler {
    public abstract void assertAuthorized(Annotation annotation) throws AuthorizationException;

    public AuthorizingAnnotationHandler(Class<? extends Annotation> annotationClass) {
        super(annotationClass);
    }
}
