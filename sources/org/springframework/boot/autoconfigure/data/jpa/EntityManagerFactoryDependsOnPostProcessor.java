package org.springframework.boot.autoconfigure.data.jpa;

@Deprecated
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/data/jpa/EntityManagerFactoryDependsOnPostProcessor.class */
public class EntityManagerFactoryDependsOnPostProcessor extends org.springframework.boot.autoconfigure.orm.jpa.EntityManagerFactoryDependsOnPostProcessor {
    public EntityManagerFactoryDependsOnPostProcessor(String... dependsOn) {
        super(dependsOn);
    }

    public EntityManagerFactoryDependsOnPostProcessor(Class<?>... dependsOn) {
        super(dependsOn);
    }
}
