package org.apache.shiro.session.mgt;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/session/mgt/SessionValidationScheduler.class */
public interface SessionValidationScheduler {
    boolean isEnabled();

    void enableSessionValidation();

    void disableSessionValidation();
}
