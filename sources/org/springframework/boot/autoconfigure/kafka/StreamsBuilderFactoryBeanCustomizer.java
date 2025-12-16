package org.springframework.boot.autoconfigure.kafka;

import org.springframework.kafka.config.StreamsBuilderFactoryBean;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/kafka/StreamsBuilderFactoryBeanCustomizer.class */
public interface StreamsBuilderFactoryBeanCustomizer {
    void customize(StreamsBuilderFactoryBean factoryBean);
}
