package org.apache.commons.beanutils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/Converter.class */
public interface Converter {
    <T> T convert(Class<T> cls, Object obj);
}
