package org.apache.commons.beanutils;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.pdfbox.contentstream.operator.OperatorName;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/BasicDynaBean.class */
public class BasicDynaBean implements DynaBean, Serializable {
    protected DynaClass dynaClass;
    protected HashMap<String, Object> values = new HashMap<>();
    private transient Map<String, Object> mapDecorator;

    public BasicDynaBean(DynaClass dynaClass) {
        this.dynaClass = null;
        this.dynaClass = dynaClass;
    }

    public Map<String, Object> getMap() {
        if (this.mapDecorator == null) {
            this.mapDecorator = new DynaBeanPropertyMapDecorator(this);
        }
        return this.mapDecorator;
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public boolean contains(String name, String key) {
        Object value = this.values.get(name);
        if (value == null) {
            throw new NullPointerException("No mapped value for '" + name + "(" + key + ")'");
        }
        if (value instanceof Map) {
            return ((Map) value).containsKey(key);
        }
        throw new IllegalArgumentException("Non-mapped property for '" + name + "(" + key + ")'");
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public Object get(String name) {
        Object value = this.values.get(name);
        if (value != null) {
            return value;
        }
        Class<?> type = getDynaProperty(name).getType();
        if (!type.isPrimitive()) {
            return value;
        }
        if (type == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (type == Byte.TYPE) {
            return new Byte((byte) 0);
        }
        if (type == Character.TYPE) {
            return new Character((char) 0);
        }
        if (type == Double.TYPE) {
            return new Double(0.0d);
        }
        if (type == Float.TYPE) {
            return new Float(0.0f);
        }
        if (type == Integer.TYPE) {
            return new Integer(0);
        }
        if (type == Long.TYPE) {
            return new Long(0L);
        }
        if (type == Short.TYPE) {
            return new Short((short) 0);
        }
        return null;
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public Object get(String name, int index) {
        Object value = this.values.get(name);
        if (value == null) {
            throw new NullPointerException("No indexed value for '" + name + "[" + index + "]'");
        }
        if (value.getClass().isArray()) {
            return Array.get(value, index);
        }
        if (value instanceof List) {
            return ((List) value).get(index);
        }
        throw new IllegalArgumentException("Non-indexed property for '" + name + "[" + index + "]'");
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public Object get(String name, String key) {
        Object value = this.values.get(name);
        if (value == null) {
            throw new NullPointerException("No mapped value for '" + name + "(" + key + ")'");
        }
        if (value instanceof Map) {
            return ((Map) value).get(key);
        }
        throw new IllegalArgumentException("Non-mapped property for '" + name + "(" + key + ")'");
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public DynaClass getDynaClass() {
        return this.dynaClass;
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public void remove(String name, String key) {
        Object value = this.values.get(name);
        if (value == null) {
            throw new NullPointerException("No mapped value for '" + name + "(" + key + ")'");
        }
        if (value instanceof Map) {
            ((Map) value).remove(key);
            return;
        }
        throw new IllegalArgumentException("Non-mapped property for '" + name + "(" + key + ")'");
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public void set(String name, Object value) {
        DynaProperty descriptor = getDynaProperty(name);
        if (value == null) {
            if (descriptor.getType().isPrimitive()) {
                throw new NullPointerException("Primitive value for '" + name + OperatorName.SHOW_TEXT_LINE);
            }
        } else if (!isAssignable(descriptor.getType(), value.getClass())) {
            throw new ConversionException("Cannot assign value of type '" + value.getClass().getName() + "' to property '" + name + "' of type '" + descriptor.getType().getName() + OperatorName.SHOW_TEXT_LINE);
        }
        this.values.put(name, value);
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public void set(String name, int index, Object value) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Object prop = this.values.get(name);
        if (prop == null) {
            throw new NullPointerException("No indexed value for '" + name + "[" + index + "]'");
        }
        if (prop.getClass().isArray()) {
            Array.set(prop, index, value);
        } else {
            if (prop instanceof List) {
                try {
                    List<Object> list = (List) prop;
                    list.set(index, value);
                    return;
                } catch (ClassCastException e) {
                    throw new ConversionException(e.getMessage());
                }
            }
            throw new IllegalArgumentException("Non-indexed property for '" + name + "[" + index + "]'");
        }
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public void set(String name, String key, Object value) {
        Object prop = this.values.get(name);
        if (prop == null) {
            throw new NullPointerException("No mapped value for '" + name + "(" + key + ")'");
        }
        if (prop instanceof Map) {
            Map<String, Object> map = (Map) prop;
            map.put(key, value);
            return;
        }
        throw new IllegalArgumentException("Non-mapped property for '" + name + "(" + key + ")'");
    }

    protected DynaProperty getDynaProperty(String name) {
        DynaProperty descriptor = getDynaClass().getDynaProperty(name);
        if (descriptor == null) {
            throw new IllegalArgumentException("Invalid property name '" + name + OperatorName.SHOW_TEXT_LINE);
        }
        return descriptor;
    }

    protected boolean isAssignable(Class<?> dest, Class<?> source) {
        if (dest.isAssignableFrom(source)) {
            return true;
        }
        if (dest == Boolean.TYPE && source == Boolean.class) {
            return true;
        }
        if (dest == Byte.TYPE && source == Byte.class) {
            return true;
        }
        if (dest == Character.TYPE && source == Character.class) {
            return true;
        }
        if (dest == Double.TYPE && source == Double.class) {
            return true;
        }
        if (dest == Float.TYPE && source == Float.class) {
            return true;
        }
        if (dest == Integer.TYPE && source == Integer.class) {
            return true;
        }
        if (dest == Long.TYPE && source == Long.class) {
            return true;
        }
        if (dest == Short.TYPE && source == Short.class) {
            return true;
        }
        return false;
    }
}
