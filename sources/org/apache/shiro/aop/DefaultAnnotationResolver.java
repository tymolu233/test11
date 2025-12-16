package org.apache.shiro.aop;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/aop/DefaultAnnotationResolver.class */
public class DefaultAnnotationResolver implements AnnotationResolver {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.shiro.aop.AnnotationResolver
    public Annotation getAnnotation(MethodInvocation mi, Class<? extends Annotation> cls) {
        if (mi == null) {
            throw new IllegalArgumentException("method argument cannot be null");
        }
        Method m = mi.getMethod();
        if (m == null) {
            String msg = MethodInvocation.class.getName() + " parameter incorrectly constructed.  getMethod() returned null";
            throw new IllegalArgumentException(msg);
        }
        Annotation annotation = m.getAnnotation(cls);
        if (annotation == null) {
            Object miThis = mi.getThis();
            annotation = miThis != null ? miThis.getClass().getAnnotation(cls) : null;
        }
        return annotation;
    }
}
