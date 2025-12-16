package org.springframework.boot.context.config;

import org.springframework.boot.ConfigurableBootstrapContext;
import org.springframework.boot.context.properties.bind.Binder;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/context/config/ConfigDataLocationResolverContext.class */
public interface ConfigDataLocationResolverContext {
    Binder getBinder();

    ConfigDataResource getParent();

    ConfigurableBootstrapContext getBootstrapContext();
}
