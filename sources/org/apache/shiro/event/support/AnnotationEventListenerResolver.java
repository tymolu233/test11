package org.apache.shiro.event.support;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.shiro.event.Subscribe;
import org.apache.shiro.util.ClassUtils;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/event/support/AnnotationEventListenerResolver.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-event-1.13.0.jar:org/apache/shiro/event/support/AnnotationEventListenerResolver.class */
public class AnnotationEventListenerResolver implements EventListenerResolver {
    private Class<? extends Annotation> annotationClass = Subscribe.class;

    @Override // org.apache.shiro.event.support.EventListenerResolver
    public List<EventListener> getEventListeners(Object instance) throws SecurityException {
        if (instance == null) {
            return Collections.emptyList();
        }
        List<Method> methods = ClassUtils.getAnnotatedMethods(instance.getClass(), getAnnotationClass());
        if (methods == null || methods.isEmpty()) {
            return Collections.emptyList();
        }
        List<EventListener> listeners = new ArrayList<>(methods.size());
        for (Method m : methods) {
            listeners.add(new SingleArgumentMethodEventListener(instance, m));
        }
        return listeners;
    }

    public Class<? extends Annotation> getAnnotationClass() {
        return this.annotationClass;
    }

    public void setAnnotationClass(Class<? extends Annotation> annotationClass) {
        this.annotationClass = annotationClass;
    }
}
