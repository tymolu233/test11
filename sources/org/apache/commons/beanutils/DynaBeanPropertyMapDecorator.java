package org.apache.commons.beanutils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/DynaBeanPropertyMapDecorator.class */
public class DynaBeanPropertyMapDecorator extends BaseDynaBeanMapDecorator<String> {
    public DynaBeanPropertyMapDecorator(DynaBean dynaBean, boolean readOnly) {
        super(dynaBean, readOnly);
    }

    public DynaBeanPropertyMapDecorator(DynaBean dynaBean) {
        super(dynaBean);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.apache.commons.beanutils.BaseDynaBeanMapDecorator
    public String convertKey(String propertyName) {
        return propertyName;
    }
}
