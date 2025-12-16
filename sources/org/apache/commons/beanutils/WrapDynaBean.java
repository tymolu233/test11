package org.apache.commons.beanutils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import org.apache.pdfbox.contentstream.operator.OperatorName;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/WrapDynaBean.class */
public class WrapDynaBean implements DynaBean, Serializable {
    protected transient WrapDynaClass dynaClass;
    protected Object instance;

    public WrapDynaBean(Object instance) {
        this(instance, null);
    }

    public WrapDynaBean(Object instance, WrapDynaClass cls) {
        this.dynaClass = null;
        this.instance = null;
        this.instance = instance;
        this.dynaClass = cls != null ? cls : (WrapDynaClass) getDynaClass();
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public boolean contains(String name, String key) {
        throw new UnsupportedOperationException("WrapDynaBean does not support contains()");
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public Object get(String name) {
        try {
            Object value = getPropertyUtils().getSimpleProperty(this.instance, name);
            return value;
        } catch (InvocationTargetException ite) {
            Throwable cause = ite.getTargetException();
            throw new IllegalArgumentException("Error reading property '" + name + "' nested exception - " + cause);
        } catch (Throwable t) {
            throw new IllegalArgumentException("Error reading property '" + name + "', exception - " + t);
        }
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public Object get(String name, int index) {
        try {
            Object value = getPropertyUtils().getIndexedProperty(this.instance, name, index);
            return value;
        } catch (IndexOutOfBoundsException e) {
            throw e;
        } catch (InvocationTargetException ite) {
            Throwable cause = ite.getTargetException();
            throw new IllegalArgumentException("Error reading indexed property '" + name + "' nested exception - " + cause);
        } catch (Throwable t) {
            throw new IllegalArgumentException("Error reading indexed property '" + name + "', exception - " + t);
        }
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public Object get(String name, String key) {
        try {
            Object value = getPropertyUtils().getMappedProperty(this.instance, name, key);
            return value;
        } catch (InvocationTargetException ite) {
            Throwable cause = ite.getTargetException();
            throw new IllegalArgumentException("Error reading mapped property '" + name + "' nested exception - " + cause);
        } catch (Throwable t) {
            throw new IllegalArgumentException("Error reading mapped property '" + name + "', exception - " + t);
        }
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public DynaClass getDynaClass() {
        if (this.dynaClass == null) {
            this.dynaClass = WrapDynaClass.createDynaClass(this.instance.getClass());
        }
        return this.dynaClass;
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public void remove(String name, String key) {
        throw new UnsupportedOperationException("WrapDynaBean does not support remove()");
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public void set(String name, Object value) {
        try {
            getPropertyUtils().setSimpleProperty(this.instance, name, value);
        } catch (InvocationTargetException ite) {
            Throwable cause = ite.getTargetException();
            throw new IllegalArgumentException("Error setting property '" + name + "' nested exception -" + cause);
        } catch (Throwable t) {
            throw new IllegalArgumentException("Error setting property '" + name + "', exception - " + t);
        }
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public void set(String name, int index, Object value) {
        try {
            getPropertyUtils().setIndexedProperty(this.instance, name, index, value);
        } catch (IndexOutOfBoundsException e) {
            throw e;
        } catch (InvocationTargetException ite) {
            Throwable cause = ite.getTargetException();
            throw new IllegalArgumentException("Error setting indexed property '" + name + "' nested exception - " + cause);
        } catch (Throwable t) {
            throw new IllegalArgumentException("Error setting indexed property '" + name + "', exception - " + t);
        }
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public void set(String name, String key, Object value) {
        try {
            getPropertyUtils().setMappedProperty(this.instance, name, key, value);
        } catch (InvocationTargetException ite) {
            Throwable cause = ite.getTargetException();
            throw new IllegalArgumentException("Error setting mapped property '" + name + "' nested exception - " + cause);
        } catch (Throwable t) {
            throw new IllegalArgumentException("Error setting mapped property '" + name + "', exception - " + t);
        }
    }

    public Object getInstance() {
        return this.instance;
    }

    protected DynaProperty getDynaProperty(String name) {
        DynaProperty descriptor = getDynaClass().getDynaProperty(name);
        if (descriptor == null) {
            throw new IllegalArgumentException("Invalid property name '" + name + OperatorName.SHOW_TEXT_LINE);
        }
        return descriptor;
    }

    private PropertyUtilsBean getPropertyUtils() {
        PropertyUtilsBean propUtils = null;
        if (this.dynaClass != null) {
            propUtils = this.dynaClass.getPropertyUtilsBean();
        }
        return propUtils != null ? propUtils : PropertyUtilsBean.getInstance();
    }
}
