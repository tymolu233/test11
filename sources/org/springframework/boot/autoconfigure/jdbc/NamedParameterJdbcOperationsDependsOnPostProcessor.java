package org.springframework.boot.autoconfigure.jdbc;

import org.springframework.boot.autoconfigure.AbstractDependsOnBeanFactoryPostProcessor;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcOperations;

@Deprecated
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/jdbc/NamedParameterJdbcOperationsDependsOnPostProcessor.class */
public class NamedParameterJdbcOperationsDependsOnPostProcessor extends AbstractDependsOnBeanFactoryPostProcessor {
    public NamedParameterJdbcOperationsDependsOnPostProcessor(String... dependsOn) {
        super((Class<?>) NamedParameterJdbcOperations.class, dependsOn);
    }

    public NamedParameterJdbcOperationsDependsOnPostProcessor(Class<?>... dependsOn) {
        super((Class<?>) NamedParameterJdbcOperations.class, dependsOn);
    }
}
