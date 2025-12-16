package org.springframework.boot.env;

import java.util.List;
import org.springframework.boot.ConfigurableBootstrapContext;
import org.springframework.boot.logging.DeferredLogFactory;
import org.springframework.core.p008io.support.SpringFactoriesLoader;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/env/EnvironmentPostProcessorsFactory.class */
public interface EnvironmentPostProcessorsFactory {
    List<EnvironmentPostProcessor> getEnvironmentPostProcessors(DeferredLogFactory logFactory, ConfigurableBootstrapContext bootstrapContext);

    static EnvironmentPostProcessorsFactory fromSpringFactories(ClassLoader classLoader) {
        return new ReflectionEnvironmentPostProcessorsFactory(classLoader, SpringFactoriesLoader.loadFactoryNames(EnvironmentPostProcessor.class, classLoader));
    }

    /* renamed from: of */
    static EnvironmentPostProcessorsFactory m56of(Class<?>... classes) {
        return new ReflectionEnvironmentPostProcessorsFactory(classes);
    }

    /* renamed from: of */
    static EnvironmentPostProcessorsFactory m57of(String... classNames) {
        return m58of(null, classNames);
    }

    /* renamed from: of */
    static EnvironmentPostProcessorsFactory m58of(ClassLoader classLoader, String... classNames) {
        return new ReflectionEnvironmentPostProcessorsFactory(classLoader, classNames);
    }
}
