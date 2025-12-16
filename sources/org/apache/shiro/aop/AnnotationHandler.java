package org.apache.shiro.aop;

import java.lang.annotation.Annotation;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/aop/AnnotationHandler.class */
public abstract class AnnotationHandler {
    protected Class<? extends Annotation> annotationClass;

    public AnnotationHandler(Class<? extends Annotation> annotationClass) throws IllegalArgumentException {
        setAnnotationClass(annotationClass);
    }

    protected Subject getSubject() {
        return SecurityUtils.getSubject();
    }

    protected void setAnnotationClass(Class<? extends Annotation> annotationClass) throws IllegalArgumentException {
        if (annotationClass == null) {
            throw new IllegalArgumentException("annotationClass argument cannot be null");
        }
        this.annotationClass = annotationClass;
    }

    public Class<? extends Annotation> getAnnotationClass() {
        return this.annotationClass;
    }
}
