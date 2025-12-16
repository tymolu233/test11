package org.apache.shiro.event.support;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/event/support/TypedEventListener.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-event-1.13.0.jar:org/apache/shiro/event/support/TypedEventListener.class */
public interface TypedEventListener extends EventListener {
    Class getEventType();
}
