package org.apache.commons.beanutils;

import java.beans.PropertyDescriptor;
import java.util.Set;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/IntrospectionContext.class */
public interface IntrospectionContext {
    Class<?> getTargetClass();

    void addPropertyDescriptor(PropertyDescriptor propertyDescriptor);

    void addPropertyDescriptors(PropertyDescriptor[] propertyDescriptorArr);

    boolean hasProperty(String str);

    PropertyDescriptor getPropertyDescriptor(String str);

    void removePropertyDescriptor(String str);

    Set<String> propertyNames();
}
