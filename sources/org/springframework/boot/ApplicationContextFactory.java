package org.springframework.boot;

import java.util.function.Supplier;
import org.springframework.beans.BeanUtils;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.p008io.support.SpringFactoriesLoader;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/ApplicationContextFactory.class */
public interface ApplicationContextFactory {
    public static final ApplicationContextFactory DEFAULT = webApplicationType -> {
        try {
            for (ApplicationContextFactory candidate : SpringFactoriesLoader.loadFactories(ApplicationContextFactory.class, ApplicationContextFactory.class.getClassLoader())) {
                ConfigurableApplicationContext context = candidate.create(webApplicationType);
                if (context != null) {
                    return context;
                }
            }
            return new AnnotationConfigApplicationContext();
        } catch (Exception ex) {
            throw new IllegalStateException("Unable create a default ApplicationContext instance, you may need a custom ApplicationContextFactory", ex);
        }
    };

    ConfigurableApplicationContext create(WebApplicationType webApplicationType);

    static ApplicationContextFactory ofContextClass(Class<? extends ConfigurableApplicationContext> contextClass) {
        return m28of(() -> {
            return (ConfigurableApplicationContext) BeanUtils.instantiateClass(contextClass);
        });
    }

    /* renamed from: of */
    static ApplicationContextFactory m28of(Supplier<ConfigurableApplicationContext> supplier) {
        return webApplicationType -> {
            return (ConfigurableApplicationContext) supplier.get();
        };
    }
}
