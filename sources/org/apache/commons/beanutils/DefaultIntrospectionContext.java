package org.apache.commons.beanutils;

import java.beans.PropertyDescriptor;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/DefaultIntrospectionContext.class */
class DefaultIntrospectionContext implements IntrospectionContext {
    private static final PropertyDescriptor[] EMPTY_DESCRIPTORS = new PropertyDescriptor[0];
    private final Class<?> currentClass;
    private final Map<String, PropertyDescriptor> descriptors = new HashMap();

    public DefaultIntrospectionContext(Class<?> cls) {
        this.currentClass = cls;
    }

    @Override // org.apache.commons.beanutils.IntrospectionContext
    public Class<?> getTargetClass() {
        return this.currentClass;
    }

    @Override // org.apache.commons.beanutils.IntrospectionContext
    public void addPropertyDescriptor(PropertyDescriptor desc) {
        if (desc == null) {
            throw new IllegalArgumentException("Property descriptor must not be null!");
        }
        this.descriptors.put(desc.getName(), desc);
    }

    @Override // org.apache.commons.beanutils.IntrospectionContext
    public void addPropertyDescriptors(PropertyDescriptor[] descs) {
        if (descs == null) {
            throw new IllegalArgumentException("Array with descriptors must not be null!");
        }
        for (PropertyDescriptor desc : descs) {
            addPropertyDescriptor(desc);
        }
    }

    @Override // org.apache.commons.beanutils.IntrospectionContext
    public boolean hasProperty(String name) {
        return this.descriptors.containsKey(name);
    }

    @Override // org.apache.commons.beanutils.IntrospectionContext
    public PropertyDescriptor getPropertyDescriptor(String name) {
        return this.descriptors.get(name);
    }

    @Override // org.apache.commons.beanutils.IntrospectionContext
    public void removePropertyDescriptor(String name) {
        this.descriptors.remove(name);
    }

    @Override // org.apache.commons.beanutils.IntrospectionContext
    public Set<String> propertyNames() {
        return this.descriptors.keySet();
    }

    public PropertyDescriptor[] getPropertyDescriptors() {
        return (PropertyDescriptor[]) this.descriptors.values().toArray(EMPTY_DESCRIPTORS);
    }
}
