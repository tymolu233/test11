package org.apache.shiro.mgt;

import org.apache.shiro.subject.Subject;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/mgt/DefaultSessionStorageEvaluator.class */
public class DefaultSessionStorageEvaluator implements SessionStorageEvaluator {
    private boolean sessionStorageEnabled = true;

    @Override // org.apache.shiro.mgt.SessionStorageEvaluator
    public boolean isSessionStorageEnabled(Subject subject) {
        return !(subject == null || subject.getSession(false) == null) || isSessionStorageEnabled();
    }

    public boolean isSessionStorageEnabled() {
        return this.sessionStorageEnabled;
    }

    public void setSessionStorageEnabled(boolean sessionStorageEnabled) {
        this.sessionStorageEnabled = sessionStorageEnabled;
    }
}
