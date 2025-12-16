package org.apache.commons.beanutils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/MutableDynaClass.class */
public interface MutableDynaClass extends DynaClass {
    void add(String str);

    void add(String str, Class<?> cls);

    void add(String str, Class<?> cls, boolean z, boolean z2);

    boolean isRestricted();

    void remove(String str);

    void setRestricted(boolean z);
}
