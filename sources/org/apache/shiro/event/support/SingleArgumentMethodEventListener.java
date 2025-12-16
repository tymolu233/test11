package org.apache.shiro.event.support;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/event/support/SingleArgumentMethodEventListener.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-event-1.13.0.jar:org/apache/shiro/event/support/SingleArgumentMethodEventListener.class */
public class SingleArgumentMethodEventListener implements TypedEventListener {
    private final Object target;
    private final Method method;

    public SingleArgumentMethodEventListener(Object target, Method method) {
        this.target = target;
        this.method = method;
        getMethodArgumentType(method);
        assertPublicMethod(method);
    }

    public Object getTarget() {
        return this.target;
    }

    public Method getMethod() {
        return this.method;
    }

    private void assertPublicMethod(Method method) {
        int modifiers = method.getModifiers();
        if (!Modifier.isPublic(modifiers)) {
            throw new IllegalArgumentException("Event handler method [" + method + "] must be public.");
        }
    }

    @Override // org.apache.shiro.event.support.EventListener
    public boolean accepts(Object event) {
        return event != null && getEventType().isInstance(event);
    }

    @Override // org.apache.shiro.event.support.TypedEventListener
    public Class getEventType() {
        return getMethodArgumentType(getMethod());
    }

    @Override // org.apache.shiro.event.support.EventListener
    public void onEvent(Object event) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = getMethod();
        try {
            method.invoke(getTarget(), event);
        } catch (Exception e) {
            throw new IllegalStateException("Unable to invoke event handler method [" + method + "].", e);
        }
    }

    protected Class getMethodArgumentType(Method method) {
        Class[] paramTypes = method.getParameterTypes();
        if (paramTypes.length != 1) {
            throw new IllegalArgumentException("Event handler methods must accept a single argument.");
        }
        return paramTypes[0];
    }
}
