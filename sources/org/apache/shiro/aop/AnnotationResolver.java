package org.apache.shiro.aop;

import java.lang.annotation.Annotation;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/aop/AnnotationResolver.class */
public interface AnnotationResolver {
    Annotation getAnnotation(MethodInvocation methodInvocation, Class<? extends Annotation> cls);
}
