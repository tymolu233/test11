package org.springframework.boot.sql.init.dependency;

import java.util.Set;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/sql/init/dependency/DependsOnDatabaseInitializationDetector.class */
public interface DependsOnDatabaseInitializationDetector {
    Set<String> detect(ConfigurableListableBeanFactory beanFactory);
}
