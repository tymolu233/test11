package org.springframework.jmx.access;

import org.springframework.jmx.JmxException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-context-5.3.23.jar:org/springframework/jmx/access/MBeanInfoRetrievalException.class */
public class MBeanInfoRetrievalException extends JmxException {
    public MBeanInfoRetrievalException(String msg) {
        super(msg);
    }

    public MBeanInfoRetrievalException(String msg, Throwable cause) {
        super(msg, cause);
    }
}
