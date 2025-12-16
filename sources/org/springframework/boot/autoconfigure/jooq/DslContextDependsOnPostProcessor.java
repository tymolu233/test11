package org.springframework.boot.autoconfigure.jooq;

import org.jooq.DSLContext;
import org.springframework.boot.autoconfigure.AbstractDependsOnBeanFactoryPostProcessor;

@Deprecated
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/jooq/DslContextDependsOnPostProcessor.class */
public class DslContextDependsOnPostProcessor extends AbstractDependsOnBeanFactoryPostProcessor {
    public DslContextDependsOnPostProcessor(String... dependsOn) {
        super((Class<?>) DSLContext.class, dependsOn);
    }

    public DslContextDependsOnPostProcessor(Class<?>... dependsOn) {
        super((Class<?>) DSLContext.class, dependsOn);
    }
}
