package org.springframework.jmx.export;

import org.springframework.jmx.JmxException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-context-5.3.23.jar:org/springframework/jmx/export/MBeanExportException.class */
public class MBeanExportException extends JmxException {
    public MBeanExportException(String msg) {
        super(msg);
    }

    public MBeanExportException(String msg, Throwable cause) {
        super(msg, cause);
    }
}
