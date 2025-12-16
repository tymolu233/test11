package org.springframework.boot.context.properties.bind;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/context/properties/bind/DataObjectPropertyBinder.class */
interface DataObjectPropertyBinder {
    Object bindProperty(String propertyName, Bindable<?> target);
}
