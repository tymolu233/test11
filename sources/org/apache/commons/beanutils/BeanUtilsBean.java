package org.apache.commons.beanutils;

import java.beans.IndexedPropertyDescriptor;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.beanutils.expression.Resolver;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/BeanUtilsBean.class */
public class BeanUtilsBean {
    private final Log log;
    private final ConvertUtilsBean convertUtilsBean;
    private final PropertyUtilsBean propertyUtilsBean;
    private static final ContextClassLoaderLocal<BeanUtilsBean> BEANS_BY_CLASSLOADER = new ContextClassLoaderLocal<BeanUtilsBean>() { // from class: org.apache.commons.beanutils.BeanUtilsBean.1
        C01681() {
        }

        @Override // org.apache.commons.beanutils.ContextClassLoaderLocal
        public BeanUtilsBean initialValue() {
            return new BeanUtilsBean();
        }
    };
    private static final Method INIT_CAUSE_METHOD = getInitCauseMethod();

    /* renamed from: org.apache.commons.beanutils.BeanUtilsBean$1 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/BeanUtilsBean$1.class */
    static class C01681 extends ContextClassLoaderLocal<BeanUtilsBean> {
        C01681() {
        }

        @Override // org.apache.commons.beanutils.ContextClassLoaderLocal
        public BeanUtilsBean initialValue() {
            return new BeanUtilsBean();
        }
    }

    public static BeanUtilsBean getInstance() {
        return BEANS_BY_CLASSLOADER.get();
    }

    public static void setInstance(BeanUtilsBean newInstance) {
        BEANS_BY_CLASSLOADER.set(newInstance);
    }

    public BeanUtilsBean() {
        this(new ConvertUtilsBean(), new PropertyUtilsBean());
    }

    public BeanUtilsBean(ConvertUtilsBean convertUtilsBean) {
        this(convertUtilsBean, new PropertyUtilsBean());
    }

    public BeanUtilsBean(ConvertUtilsBean convertUtilsBean, PropertyUtilsBean propertyUtilsBean) {
        this.log = LogFactory.getLog((Class<?>) BeanUtils.class);
        this.convertUtilsBean = convertUtilsBean;
        this.propertyUtilsBean = propertyUtilsBean;
    }

    public Object cloneBean(Object bean) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Object newBean;
        if (this.log.isDebugEnabled()) {
            this.log.debug("Cloning bean: " + bean.getClass().getName());
        }
        if (bean instanceof DynaBean) {
            newBean = ((DynaBean) bean).getDynaClass().newInstance();
        } else {
            newBean = bean.getClass().newInstance();
        }
        getPropertyUtils().copyProperties(newBean, bean);
        return newBean;
    }

    public void copyProperties(Object dest, Object orig) throws IllegalAccessException, SecurityException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException {
        if (dest == null) {
            throw new IllegalArgumentException("No destination bean specified");
        }
        if (orig == null) {
            throw new IllegalArgumentException("No origin bean specified");
        }
        if (this.log.isDebugEnabled()) {
            this.log.debug("BeanUtils.copyProperties(" + dest + ", " + orig + ")");
        }
        if (orig instanceof DynaBean) {
            DynaProperty[] origDescriptors = ((DynaBean) orig).getDynaClass().getDynaProperties();
            for (DynaProperty origDescriptor : origDescriptors) {
                String name = origDescriptor.getName();
                if (getPropertyUtils().isReadable(orig, name) && getPropertyUtils().isWriteable(dest, name)) {
                    Object value = ((DynaBean) orig).get(name);
                    copyProperty(dest, name, value);
                }
            }
            return;
        }
        if (orig instanceof Map) {
            Map<String, Object> propMap = (Map) orig;
            for (Map.Entry<String, Object> entry : propMap.entrySet()) {
                String name2 = entry.getKey();
                if (getPropertyUtils().isWriteable(dest, name2)) {
                    copyProperty(dest, name2, entry.getValue());
                }
            }
            return;
        }
        PropertyDescriptor[] origDescriptors2 = getPropertyUtils().getPropertyDescriptors(orig);
        for (PropertyDescriptor origDescriptor2 : origDescriptors2) {
            String name3 = origDescriptor2.getName();
            if (!"class".equals(name3) && getPropertyUtils().isReadable(orig, name3) && getPropertyUtils().isWriteable(dest, name3)) {
                try {
                    Object value2 = getPropertyUtils().getSimpleProperty(orig, name3);
                    copyProperty(dest, name3, value2);
                } catch (NoSuchMethodException e) {
                }
            }
        }
    }

    public void copyProperty(Object bean, String name, Object value) throws IllegalAccessException, SecurityException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException {
        Class<?> type;
        if (this.log.isTraceEnabled()) {
            StringBuilder sb = new StringBuilder("  copyProperty(");
            sb.append(bean);
            sb.append(", ");
            sb.append(name);
            sb.append(", ");
            if (value == null) {
                sb.append("<NULL>");
            } else if (value instanceof String) {
                sb.append((String) value);
            } else if (value instanceof String[]) {
                String[] values = (String[]) value;
                sb.append('[');
                for (int i = 0; i < values.length; i++) {
                    if (i > 0) {
                        sb.append(',');
                    }
                    sb.append(values[i]);
                }
                sb.append(']');
            } else {
                sb.append(value.toString());
            }
            sb.append(')');
            this.log.trace(sb.toString());
        }
        Object target = bean;
        Resolver resolver = getPropertyUtils().getResolver();
        while (resolver.hasNested(name)) {
            try {
                target = getPropertyUtils().getProperty(target, resolver.next(name));
                name = resolver.remove(name);
            } catch (NoSuchMethodException e) {
                return;
            }
        }
        if (this.log.isTraceEnabled()) {
            this.log.trace("    Target bean = " + target);
            this.log.trace("    Target name = " + name);
        }
        String propName = resolver.getProperty(name);
        int index = resolver.getIndex(name);
        String key = resolver.getKey(name);
        if (target instanceof DynaBean) {
            DynaClass dynaClass = ((DynaBean) target).getDynaClass();
            DynaProperty dynaProperty = dynaClass.getDynaProperty(propName);
            if (dynaProperty == null) {
                return;
            } else {
                type = dynaPropertyType(dynaProperty, value);
            }
        } else {
            try {
                PropertyDescriptor descriptor = getPropertyUtils().getPropertyDescriptor(target, name);
                if (descriptor == null) {
                    return;
                }
                type = descriptor.getPropertyType();
                if (type == null) {
                    if (this.log.isTraceEnabled()) {
                        this.log.trace("    target type for property '" + propName + "' is null, so skipping ths setter");
                        return;
                    }
                    return;
                }
            } catch (NoSuchMethodException e2) {
                return;
            }
        }
        if (this.log.isTraceEnabled()) {
            this.log.trace("    target propName=" + propName + ", type=" + type + ", index=" + index + ", key=" + key);
        }
        if (index >= 0) {
            try {
                getPropertyUtils().setIndexedProperty(target, propName, index, convertForCopy(value, type.getComponentType()));
                return;
            } catch (NoSuchMethodException e3) {
                throw new InvocationTargetException(e3, "Cannot set " + propName);
            }
        }
        if (key != null) {
            try {
                getPropertyUtils().setMappedProperty(target, propName, key, value);
            } catch (NoSuchMethodException e4) {
                throw new InvocationTargetException(e4, "Cannot set " + propName);
            }
        } else {
            try {
                getPropertyUtils().setSimpleProperty(target, propName, convertForCopy(value, type));
            } catch (NoSuchMethodException e5) {
                throw new InvocationTargetException(e5, "Cannot set " + propName);
            }
        }
    }

    public Map<String, String> describe(Object bean) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (bean == null) {
            return new HashMap();
        }
        if (this.log.isDebugEnabled()) {
            this.log.debug("Describing bean: " + bean.getClass().getName());
        }
        Map<String, String> description = new HashMap<>();
        if (bean instanceof DynaBean) {
            for (DynaProperty dynaProperty : ((DynaBean) bean).getDynaClass().getDynaProperties()) {
                String name = dynaProperty.getName();
                description.put(name, getProperty(bean, name));
            }
        } else {
            PropertyDescriptor[] descriptors = getPropertyUtils().getPropertyDescriptors(bean);
            Class<?> clazz = bean.getClass();
            for (PropertyDescriptor descriptor : descriptors) {
                String name2 = descriptor.getName();
                if (getPropertyUtils().getReadMethod(clazz, descriptor) != null) {
                    description.put(name2, getProperty(bean, name2));
                }
            }
        }
        return description;
    }

    public String[] getArrayProperty(Object bean, String name) throws IllegalAccessException, NoSuchMethodException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException {
        Object value = getPropertyUtils().getProperty(bean, name);
        if (value == null) {
            return null;
        }
        if (value instanceof Collection) {
            ArrayList<String> values = new ArrayList<>();
            for (Object item : (Collection) value) {
                if (item == null) {
                    values.add(null);
                } else {
                    values.add(getConvertUtils().convert(item));
                }
            }
            return (String[]) values.toArray(new String[values.size()]);
        }
        if (value.getClass().isArray()) {
            int n = Array.getLength(value);
            String[] results = new String[n];
            for (int i = 0; i < n; i++) {
                Object item2 = Array.get(value, i);
                if (item2 == null) {
                    results[i] = null;
                } else {
                    results[i] = getConvertUtils().convert(item2);
                }
            }
            return results;
        }
        return new String[]{getConvertUtils().convert(value)};
    }

    public String getIndexedProperty(Object bean, String name) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Object value = getPropertyUtils().getIndexedProperty(bean, name);
        return getConvertUtils().convert(value);
    }

    public String getIndexedProperty(Object bean, String name, int index) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Object value = getPropertyUtils().getIndexedProperty(bean, name, index);
        return getConvertUtils().convert(value);
    }

    public String getMappedProperty(Object bean, String name) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Object value = getPropertyUtils().getMappedProperty(bean, name);
        return getConvertUtils().convert(value);
    }

    public String getMappedProperty(Object bean, String name, String key) throws IllegalAccessException, NoSuchMethodException, SecurityException, InvocationTargetException {
        Object value = getPropertyUtils().getMappedProperty(bean, name, key);
        return getConvertUtils().convert(value);
    }

    public String getNestedProperty(Object bean, String name) throws IllegalAccessException, NoSuchMethodException, IllegalArgumentException, InvocationTargetException {
        Object value = getPropertyUtils().getNestedProperty(bean, name);
        return getConvertUtils().convert(value);
    }

    public String getProperty(Object bean, String name) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return getNestedProperty(bean, name);
    }

    public String getSimpleProperty(Object bean, String name) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Object value = getPropertyUtils().getSimpleProperty(bean, name);
        return getConvertUtils().convert(value);
    }

    public void populate(Object bean, Map<String, ? extends Object> properties) throws IllegalAccessException, SecurityException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException {
        if (bean == null || properties == null) {
            return;
        }
        if (this.log.isDebugEnabled()) {
            this.log.debug("BeanUtils.populate(" + bean + ", " + properties + ")");
        }
        for (Map.Entry<String, ? extends Object> entry : properties.entrySet()) {
            String name = entry.getKey();
            if (name != null) {
                setProperty(bean, name, entry.getValue());
            }
        }
    }

    public void setProperty(Object bean, String name, Object value) throws IllegalAccessException, SecurityException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException {
        Class<?> type;
        Object newValue;
        if (this.log.isTraceEnabled()) {
            StringBuilder sb = new StringBuilder("  setProperty(");
            sb.append(bean);
            sb.append(", ");
            sb.append(name);
            sb.append(", ");
            if (value == null) {
                sb.append("<NULL>");
            } else if (value instanceof String) {
                sb.append((String) value);
            } else if (value instanceof String[]) {
                String[] values = (String[]) value;
                sb.append('[');
                for (int i = 0; i < values.length; i++) {
                    if (i > 0) {
                        sb.append(',');
                    }
                    sb.append(values[i]);
                }
                sb.append(']');
            } else {
                sb.append(value.toString());
            }
            sb.append(')');
            this.log.trace(sb.toString());
        }
        Object target = bean;
        Resolver resolver = getPropertyUtils().getResolver();
        while (resolver.hasNested(name)) {
            try {
                target = getPropertyUtils().getProperty(target, resolver.next(name));
                if (target == null) {
                    return;
                } else {
                    name = resolver.remove(name);
                }
            } catch (NoSuchMethodException e) {
                return;
            }
        }
        if (this.log.isTraceEnabled()) {
            this.log.trace("    Target bean = " + target);
            this.log.trace("    Target name = " + name);
        }
        String propName = resolver.getProperty(name);
        int index = resolver.getIndex(name);
        String key = resolver.getKey(name);
        if (target instanceof DynaBean) {
            DynaClass dynaClass = ((DynaBean) target).getDynaClass();
            DynaProperty dynaProperty = dynaClass.getDynaProperty(propName);
            if (dynaProperty == null) {
                return;
            }
            type = dynaPropertyType(dynaProperty, value);
            if (index >= 0 && List.class.isAssignableFrom(type)) {
                type = Object.class;
            }
        } else if (target instanceof Map) {
            type = Object.class;
        } else if (target != null && target.getClass().isArray() && index >= 0) {
            type = Array.get(target, index).getClass();
        } else {
            try {
                IndexedPropertyDescriptor propertyDescriptor = getPropertyUtils().getPropertyDescriptor(target, name);
                if (propertyDescriptor == null) {
                    return;
                }
                if (propertyDescriptor instanceof MappedPropertyDescriptor) {
                    if (((MappedPropertyDescriptor) propertyDescriptor).getMappedWriteMethod() == null) {
                        if (this.log.isDebugEnabled()) {
                            this.log.debug("Skipping read-only property");
                            return;
                        }
                        return;
                    }
                    type = ((MappedPropertyDescriptor) propertyDescriptor).getMappedPropertyType();
                } else if (index >= 0 && (propertyDescriptor instanceof IndexedPropertyDescriptor)) {
                    if (propertyDescriptor.getIndexedWriteMethod() == null) {
                        if (this.log.isDebugEnabled()) {
                            this.log.debug("Skipping read-only property");
                            return;
                        }
                        return;
                    }
                    type = propertyDescriptor.getIndexedPropertyType();
                } else if (index >= 0 && List.class.isAssignableFrom(propertyDescriptor.getPropertyType())) {
                    type = Object.class;
                } else if (key != null) {
                    if (propertyDescriptor.getReadMethod() == null) {
                        if (this.log.isDebugEnabled()) {
                            this.log.debug("Skipping read-only property");
                            return;
                        }
                        return;
                    }
                    type = value == null ? Object.class : value.getClass();
                } else {
                    if (propertyDescriptor.getWriteMethod() == null) {
                        if (this.log.isDebugEnabled()) {
                            this.log.debug("Skipping read-only property");
                            return;
                        }
                        return;
                    }
                    type = propertyDescriptor.getPropertyType();
                }
            } catch (NoSuchMethodException e2) {
                return;
            }
        }
        if (type.isArray() && index < 0) {
            if (value == null) {
                newValue = getConvertUtils().convert(new String[]{null}, type);
            } else if (value instanceof String) {
                newValue = getConvertUtils().convert(value, type);
            } else if (value instanceof String[]) {
                newValue = getConvertUtils().convert((String[]) value, type);
            } else {
                newValue = convert(value, type);
            }
        } else if (type.isArray()) {
            if ((value instanceof String) || value == null) {
                newValue = getConvertUtils().convert((String) value, type.getComponentType());
            } else if (value instanceof String[]) {
                newValue = getConvertUtils().convert(((String[]) value)[0], type.getComponentType());
            } else {
                newValue = convert(value, type.getComponentType());
            }
        } else if (value instanceof String) {
            newValue = getConvertUtils().convert((String) value, type);
        } else if (value instanceof String[]) {
            newValue = getConvertUtils().convert(((String[]) value)[0], type);
        } else {
            newValue = convert(value, type);
        }
        try {
            getPropertyUtils().setProperty(target, name, newValue);
        } catch (NoSuchMethodException e3) {
            throw new InvocationTargetException(e3, "Cannot set " + propName);
        }
    }

    public ConvertUtilsBean getConvertUtils() {
        return this.convertUtilsBean;
    }

    public PropertyUtilsBean getPropertyUtils() {
        return this.propertyUtilsBean;
    }

    public boolean initCause(Throwable throwable, Throwable cause) {
        if (INIT_CAUSE_METHOD != null && cause != null) {
            try {
                INIT_CAUSE_METHOD.invoke(throwable, cause);
                return true;
            } catch (Throwable th) {
                return false;
            }
        }
        return false;
    }

    protected Object convert(Object value, Class<?> type) {
        Converter converter = getConvertUtils().lookup(type);
        if (converter != null) {
            this.log.trace("        USING CONVERTER " + converter);
            return converter.convert(type, value);
        }
        return value;
    }

    private Object convertForCopy(Object value, Class<?> type) {
        return value != null ? convert(value, type) : value;
    }

    private static Method getInitCauseMethod() {
        try {
            Class<?>[] paramsClasses = {Throwable.class};
            return Throwable.class.getMethod("initCause", paramsClasses);
        } catch (NoSuchMethodException e) {
            Log log = LogFactory.getLog((Class<?>) BeanUtils.class);
            if (log.isWarnEnabled()) {
                log.warn("Throwable does not have initCause() method in JDK 1.3");
                return null;
            }
            return null;
        } catch (Throwable e2) {
            Log log2 = LogFactory.getLog((Class<?>) BeanUtils.class);
            if (log2.isWarnEnabled()) {
                log2.warn("Error getting the Throwable initCause() method", e2);
                return null;
            }
            return null;
        }
    }

    private static Class<?> dynaPropertyType(DynaProperty dynaProperty, Object value) {
        if (dynaProperty.isMapped()) {
            return value == null ? String.class : value.getClass();
        }
        return dynaProperty.getType();
    }
}
