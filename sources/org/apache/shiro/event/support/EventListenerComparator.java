package org.apache.shiro.event.support;

import java.util.Comparator;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/event/support/EventListenerComparator.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-event-1.13.0.jar:org/apache/shiro/event/support/EventListenerComparator.class */
public class EventListenerComparator implements Comparator<EventListener> {
    private static final EventClassComparator EVENT_CLASS_COMPARATOR = new EventClassComparator();

    @Override // java.util.Comparator
    public int compare(EventListener a, EventListener b) {
        if (a == null) {
            if (b == null) {
                return 0;
            }
            return -1;
        }
        if (b == null) {
            return 1;
        }
        if (a == b || a.equals(b)) {
            return 0;
        }
        if (a instanceof TypedEventListener) {
            TypedEventListener ta = (TypedEventListener) a;
            if (b instanceof TypedEventListener) {
                TypedEventListener tb = (TypedEventListener) b;
                return EVENT_CLASS_COMPARATOR.compare(ta.getEventType(), tb.getEventType());
            }
            return -1;
        }
        if (b instanceof TypedEventListener) {
            return 1;
        }
        return 0;
    }
}
