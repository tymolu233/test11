package org.springframework.boot;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/SpringApplicationShutdownHandlers.class */
public interface SpringApplicationShutdownHandlers {
    void add(Runnable action);

    void remove(Runnable action);
}
