package org.apache.shiro.event.support;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.apache.shiro.event.EventBus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-event-1.13.0.jar:org/apache/shiro/event/support/DefaultEventBus.class */
public class DefaultEventBus implements EventBus {
    private static final String EVENT_LISTENER_ERROR_MSG = "Event listener processing failed.  Listeners should generally handle exceptions directly and not propagate to the event bus.";
    private EventListenerResolver eventListenerResolver;
    private final Map<Object, Subscription> registry = new LinkedHashMap();
    private final Lock registryReadLock;
    private final Lock registryWriteLock;
    private static final Logger log = LoggerFactory.getLogger((Class<?>) DefaultEventBus.class);
    private static final EventListenerComparator EVENT_LISTENER_COMPARATOR = new EventListenerComparator();

    public DefaultEventBus() {
        ReentrantReadWriteLock rwl = new ReentrantReadWriteLock();
        this.registryReadLock = rwl.readLock();
        this.registryWriteLock = rwl.writeLock();
        this.eventListenerResolver = new AnnotationEventListenerResolver();
    }

    public EventListenerResolver getEventListenerResolver() {
        return this.eventListenerResolver;
    }

    public void setEventListenerResolver(EventListenerResolver eventListenerResolver) {
        this.eventListenerResolver = eventListenerResolver;
    }

    @Override // org.apache.shiro.event.EventBus
    public void publish(Object event) {
        if (event == null) {
            log.info("Received null event for publishing.  Ignoring and returning.");
            return;
        }
        this.registryReadLock.lock();
        try {
            for (Subscription subscription : this.registry.values()) {
                subscription.onEvent(event);
            }
        } finally {
            this.registryReadLock.unlock();
        }
    }

    @Override // org.apache.shiro.event.EventBus
    public void register(Object instance) {
        if (instance == null) {
            log.info("Received null instance for event listener registration.  Ignoring registration request.");
            return;
        }
        unregister(instance);
        List<EventListener> listeners = getEventListenerResolver().getEventListeners(instance);
        if (listeners == null || listeners.isEmpty()) {
            log.warn("Unable to resolve event listeners for subscriber instance [{}]. Ignoring registration request.", instance);
            return;
        }
        Subscription subscription = new Subscription(listeners);
        this.registryWriteLock.lock();
        try {
            this.registry.put(instance, subscription);
            this.registryWriteLock.unlock();
        } catch (Throwable th) {
            this.registryWriteLock.unlock();
            throw th;
        }
    }

    @Override // org.apache.shiro.event.EventBus
    public void unregister(Object instance) {
        if (instance == null) {
            return;
        }
        this.registryWriteLock.lock();
        try {
            this.registry.remove(instance);
        } finally {
            this.registryWriteLock.unlock();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-event-1.13.0.jar:org/apache/shiro/event/support/DefaultEventBus$Subscription.class */
    private class Subscription {
        private final List<EventListener> listeners;

        public Subscription(List<EventListener> listeners) {
            List<EventListener> toSort = new ArrayList<>(listeners);
            Collections.sort(toSort, DefaultEventBus.EVENT_LISTENER_COMPARATOR);
            this.listeners = toSort;
        }

        public void onEvent(Object event) {
            Set<Object> delivered = new HashSet<>();
            for (EventListener listener : this.listeners) {
                Object target = listener;
                if (listener instanceof SingleArgumentMethodEventListener) {
                    SingleArgumentMethodEventListener singleArgListener = (SingleArgumentMethodEventListener) listener;
                    target = singleArgListener.getTarget();
                }
                if (listener.accepts(event) && !delivered.contains(target)) {
                    try {
                        listener.onEvent(event);
                    } catch (Throwable t) {
                        DefaultEventBus.log.warn(DefaultEventBus.EVENT_LISTENER_ERROR_MSG, t);
                    }
                    delivered.add(target);
                }
            }
        }
    }
}
