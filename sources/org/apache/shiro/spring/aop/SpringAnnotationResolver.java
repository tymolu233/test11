package org.apache.shiro.spring.aop;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import org.apache.shiro.aop.AnnotationResolver;
import org.apache.shiro.aop.MethodInvocation;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.util.ClassUtils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-spring-1.13.0.jar:org/apache/shiro/spring/aop/SpringAnnotationResolver.class */
public class SpringAnnotationResolver implements AnnotationResolver {
    @Override // org.apache.shiro.aop.AnnotationResolver
    public Annotation getAnnotation(MethodInvocation mi, Class<? extends Annotation> clazz) {
        Method m = mi.getMethod();
        Annotation a = AnnotationUtils.findAnnotation(m, (Class<Annotation>) clazz);
        if (a != null) {
            return a;
        }
        Class<?> targetClass = mi.getThis().getClass();
        Annotation a2 = AnnotationUtils.findAnnotation(ClassUtils.getMostSpecificMethod(m, targetClass), (Class<Annotation>) clazz);
        return a2 != null ? a2 : AnnotationUtils.findAnnotation(mi.getThis().getClass(), (Class) clazz);
    }
}
