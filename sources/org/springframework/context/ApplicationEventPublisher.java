package org.springframework.context;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-context-5.3.23.jar:org/springframework/context/ApplicationEventPublisher.class */
public interface ApplicationEventPublisher {
    void publishEvent(Object event);

    default void publishEvent(ApplicationEvent event) {
        publishEvent((Object) event);
    }
}
