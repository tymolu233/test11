package org.apache.commons.beanutils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/BeanUtilsBean2.class */
public class BeanUtilsBean2 extends BeanUtilsBean {
    public BeanUtilsBean2() {
        super(new ConvertUtilsBean2());
    }

    @Override // org.apache.commons.beanutils.BeanUtilsBean
    protected Object convert(Object value, Class<?> type) {
        return getConvertUtils().convert(value, type);
    }
}
