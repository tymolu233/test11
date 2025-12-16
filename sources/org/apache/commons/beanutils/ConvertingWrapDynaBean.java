package org.apache.commons.beanutils;

import java.lang.reflect.InvocationTargetException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/ConvertingWrapDynaBean.class */
public class ConvertingWrapDynaBean extends WrapDynaBean {
    public ConvertingWrapDynaBean(Object instance) {
        super(instance);
    }

    @Override // org.apache.commons.beanutils.WrapDynaBean, org.apache.commons.beanutils.DynaBean
    public void set(String name, Object value) {
        try {
            BeanUtils.copyProperty(this.instance, name, value);
        } catch (InvocationTargetException ite) {
            Throwable cause = ite.getTargetException();
            throw new IllegalArgumentException("Error setting property '" + name + "' nested exception - " + cause);
        } catch (Throwable t) {
            IllegalArgumentException iae = new IllegalArgumentException("Error setting property '" + name + "', exception - " + t);
            BeanUtils.initCause(iae, t);
            throw iae;
        }
    }
}
