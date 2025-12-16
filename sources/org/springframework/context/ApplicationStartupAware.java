package org.springframework.context;

import org.springframework.beans.factory.Aware;
import org.springframework.core.metrics.ApplicationStartup;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-context-5.3.23.jar:org/springframework/context/ApplicationStartupAware.class */
public interface ApplicationStartupAware extends Aware {
    void setApplicationStartup(ApplicationStartup applicationStartup);
}
