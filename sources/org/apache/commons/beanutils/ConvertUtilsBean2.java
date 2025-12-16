package org.apache.commons.beanutils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/ConvertUtilsBean2.class */
public class ConvertUtilsBean2 extends ConvertUtilsBean {
    @Override // org.apache.commons.beanutils.ConvertUtilsBean
    public String convert(Object value) {
        return (String) convert(value, String.class);
    }

    @Override // org.apache.commons.beanutils.ConvertUtilsBean
    public Object convert(String value, Class<?> clazz) {
        return convert((Object) value, clazz);
    }

    @Override // org.apache.commons.beanutils.ConvertUtilsBean
    public Object convert(String[] value, Class<?> clazz) {
        return convert((Object) value, clazz);
    }
}
