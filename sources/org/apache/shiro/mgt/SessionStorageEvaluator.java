package org.apache.shiro.mgt;

import org.apache.shiro.subject.Subject;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/mgt/SessionStorageEvaluator.class */
public interface SessionStorageEvaluator {
    boolean isSessionStorageEnabled(Subject subject);
}
