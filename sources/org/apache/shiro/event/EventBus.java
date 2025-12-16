package org.apache.shiro.event;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/event/EventBus.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-event-1.13.0.jar:org/apache/shiro/event/EventBus.class */
public interface EventBus {
    void publish(Object obj);

    void register(Object obj);

    void unregister(Object obj);
}
