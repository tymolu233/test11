package org.apache.shiro.subject.support;

import org.apache.shiro.session.SessionException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/subject/support/DisabledSessionException.class */
public class DisabledSessionException extends SessionException {
    public DisabledSessionException(String message) {
        super(message);
    }
}
