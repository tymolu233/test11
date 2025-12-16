package org.apache.shiro.event.support;

import java.util.List;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/event/support/EventListenerResolver.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-event-1.13.0.jar:org/apache/shiro/event/support/EventListenerResolver.class */
public interface EventListenerResolver {
    List<EventListener> getEventListeners(Object obj);
}
