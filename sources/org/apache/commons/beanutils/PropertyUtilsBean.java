package org.apache.commons.beanutils;

import java.beans.IndexedPropertyDescriptor;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.commons.beanutils.expression.DefaultResolver;
import org.apache.commons.beanutils.expression.Resolver;
import org.apache.commons.collections.FastHashMap;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.contentstream.operator.OperatorName;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/PropertyUtilsBean.class */
public class PropertyUtilsBean {
    private WeakFastHashMap<Class<?>, BeanIntrospectionData> descriptorsCache;
    private WeakFastHashMap<Class<?>, FastHashMap> mappedDescriptorsCache;
    private static final Object[] EMPTY_OBJECT_ARRAY = new Object[0];
    private final List<BeanIntrospector> introspectors;
    private Resolver resolver = new DefaultResolver();
    private final Log log = LogFactory.getLog((Class<?>) PropertyUtils.class);

    protected static PropertyUtilsBean getInstance() {
        return BeanUtilsBean.getInstance().getPropertyUtils();
    }

    public PropertyUtilsBean() {
        this.descriptorsCache = null;
        this.mappedDescriptorsCache = null;
        this.descriptorsCache = new WeakFastHashMap<>();
        this.descriptorsCache.setFast(true);
        this.mappedDescriptorsCache = new WeakFastHashMap<>();
        this.mappedDescriptorsCache.setFast(true);
        this.introspectors = new CopyOnWriteArrayList();
        resetBeanIntrospectors();
    }

    public Resolver getResolver() {
        return this.resolver;
    }

    public void setResolver(Resolver resolver) {
        if (resolver == null) {
            this.resolver = new DefaultResolver();
        } else {
            this.resolver = resolver;
        }
    }

    public final void resetBeanIntrospectors() {
        this.introspectors.clear();
        this.introspectors.add(DefaultBeanIntrospector.INSTANCE);
        this.introspectors.add(SuppressPropertiesBeanIntrospector.SUPPRESS_CLASS);
    }

    public void addBeanIntrospector(BeanIntrospector introspector) {
        if (introspector == null) {
            throw new IllegalArgumentException("BeanIntrospector must not be null!");
        }
        this.introspectors.add(introspector);
    }

    public boolean removeBeanIntrospector(BeanIntrospector introspector) {
        return this.introspectors.remove(introspector);
    }

    public void clearDescriptors() {
        this.descriptorsCache.clear();
        this.mappedDescriptorsCache.clear();
        Introspector.flushCaches();
    }

    public void copyProperties(Object dest, Object orig) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (dest == null) {
            throw new IllegalArgumentException("No destination bean specified");
        }
        if (orig == null) {
            throw new IllegalArgumentException("No origin bean specified");
        }
        if (orig instanceof DynaBean) {
            DynaProperty[] origDescriptors = ((DynaBean) orig).getDynaClass().getDynaProperties();
            for (DynaProperty origDescriptor : origDescriptors) {
                String name = origDescriptor.getName();
                if (isReadable(orig, name) && isWriteable(dest, name)) {
                    try {
                        Object value = ((DynaBean) orig).get(name);
                        if (dest instanceof DynaBean) {
                            ((DynaBean) dest).set(name, value);
                        } else {
                            setSimpleProperty(dest, name, value);
                        }
                    } catch (NoSuchMethodException e) {
                        if (this.log.isDebugEnabled()) {
                            this.log.debug("Error writing to '" + name + "' on class '" + dest.getClass() + OperatorName.SHOW_TEXT_LINE, e);
                        }
                    }
                }
            }
            return;
        }
        if (orig instanceof Map) {
            for (Map.Entry<?, ?> entry : ((Map) orig).entrySet()) {
                String name2 = (String) entry.getKey();
                if (isWriteable(dest, name2)) {
                    try {
                        if (dest instanceof DynaBean) {
                            ((DynaBean) dest).set(name2, entry.getValue());
                        } else {
                            setSimpleProperty(dest, name2, entry.getValue());
                        }
                    } catch (NoSuchMethodException e2) {
                        if (this.log.isDebugEnabled()) {
                            this.log.debug("Error writing to '" + name2 + "' on class '" + dest.getClass() + OperatorName.SHOW_TEXT_LINE, e2);
                        }
                    }
                }
            }
            return;
        }
        PropertyDescriptor[] origDescriptors2 = getPropertyDescriptors(orig);
        for (PropertyDescriptor origDescriptor2 : origDescriptors2) {
            String name3 = origDescriptor2.getName();
            if (isReadable(orig, name3) && isWriteable(dest, name3)) {
                try {
                    Object value2 = getSimpleProperty(orig, name3);
                    if (dest instanceof DynaBean) {
                        ((DynaBean) dest).set(name3, value2);
                    } else {
                        setSimpleProperty(dest, name3, value2);
                    }
                } catch (NoSuchMethodException e3) {
                    if (this.log.isDebugEnabled()) {
                        this.log.debug("Error writing to '" + name3 + "' on class '" + dest.getClass() + OperatorName.SHOW_TEXT_LINE, e3);
                    }
                }
            }
        }
    }

    public Map<String, Object> describe(Object bean) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        Map<String, Object> description = new HashMap<>();
        if (bean instanceof DynaBean) {
            for (DynaProperty dynaProperty : ((DynaBean) bean).getDynaClass().getDynaProperties()) {
                String name = dynaProperty.getName();
                description.put(name, getProperty(bean, name));
            }
        } else {
            PropertyDescriptor[] descriptors = getPropertyDescriptors(bean);
            for (PropertyDescriptor descriptor : descriptors) {
                String name2 = descriptor.getName();
                if (descriptor.getReadMethod() != null) {
                    description.put(name2, getProperty(bean, name2));
                }
            }
        }
        return description;
    }

    public Object getIndexedProperty(Object bean, String name) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        try {
            int index = this.resolver.getIndex(name);
            if (index < 0) {
                throw new IllegalArgumentException("Invalid indexed property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
            }
            return getIndexedProperty(bean, this.resolver.getProperty(name), index);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid indexed property '" + name + "' on bean class '" + bean.getClass() + "' " + e.getMessage());
        }
    }

    public Object getIndexedProperty(Object bean, String name, int index) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Method readMethod;
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null || name.length() == 0) {
            if (bean.getClass().isArray()) {
                return Array.get(bean, index);
            }
            if (bean instanceof List) {
                return ((List) bean).get(index);
            }
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if (bean instanceof DynaBean) {
            DynaProperty descriptor = ((DynaBean) bean).getDynaClass().getDynaProperty(name);
            if (descriptor == null) {
                throw new NoSuchMethodException("Unknown property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
            }
            return ((DynaBean) bean).get(name, index);
        }
        IndexedPropertyDescriptor propertyDescriptor = getPropertyDescriptor(bean, name);
        if (propertyDescriptor == null) {
            throw new NoSuchMethodException("Unknown property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if ((propertyDescriptor instanceof IndexedPropertyDescriptor) && (readMethod = MethodUtils.getAccessibleMethod(bean.getClass(), propertyDescriptor.getIndexedReadMethod())) != null) {
            Object[] subscript = {new Integer(index)};
            try {
                return invokeMethod(readMethod, bean, subscript);
            } catch (InvocationTargetException e) {
                if (e.getTargetException() instanceof IndexOutOfBoundsException) {
                    throw ((IndexOutOfBoundsException) e.getTargetException());
                }
                throw e;
            }
        }
        Method readMethod2 = getReadMethod(bean.getClass(), propertyDescriptor);
        if (readMethod2 == null) {
            throw new NoSuchMethodException("Property '" + name + "' has no getter method on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        Object value = invokeMethod(readMethod2, bean, EMPTY_OBJECT_ARRAY);
        if (!value.getClass().isArray()) {
            if (!(value instanceof List)) {
                throw new IllegalArgumentException("Property '" + name + "' is not indexed on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
            }
            return ((List) value).get(index);
        }
        try {
            return Array.get(value, index);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw new ArrayIndexOutOfBoundsException("Index: " + index + ", Size: " + Array.getLength(value) + " for property '" + name + OperatorName.SHOW_TEXT_LINE);
        }
    }

    public Object getMappedProperty(Object bean, String name) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        try {
            String key = this.resolver.getKey(name);
            if (key == null) {
                throw new IllegalArgumentException("Invalid mapped property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
            }
            return getMappedProperty(bean, this.resolver.getProperty(name), key);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid mapped property '" + name + "' on bean class '" + bean.getClass() + "' " + e.getMessage());
        }
    }

    public Object getMappedProperty(Object bean, String name, String key) throws IllegalAccessException, NoSuchMethodException, SecurityException, InvocationTargetException {
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if (key == null) {
            throw new IllegalArgumentException("No key specified for property '" + name + "' on bean class " + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if (bean instanceof DynaBean) {
            if (((DynaBean) bean).getDynaClass().getDynaProperty(name) == null) {
                throw new NoSuchMethodException("Unknown property '" + name + "'+ on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
            }
            return ((DynaBean) bean).get(name, key);
        }
        Object result = null;
        PropertyDescriptor descriptor = getPropertyDescriptor(bean, name);
        if (descriptor == null) {
            throw new NoSuchMethodException("Unknown property '" + name + "'+ on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if (descriptor instanceof MappedPropertyDescriptor) {
            Method readMethod = MethodUtils.getAccessibleMethod(bean.getClass(), ((MappedPropertyDescriptor) descriptor).getMappedReadMethod());
            if (readMethod != null) {
                Object[] keyArray = {key};
                result = invokeMethod(readMethod, bean, keyArray);
            } else {
                throw new NoSuchMethodException("Property '" + name + "' has no mapped getter method on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
            }
        } else {
            Method readMethod2 = getReadMethod(bean.getClass(), descriptor);
            if (readMethod2 != null) {
                Object invokeResult = invokeMethod(readMethod2, bean, EMPTY_OBJECT_ARRAY);
                if (invokeResult instanceof Map) {
                    result = ((Map) invokeResult).get(key);
                }
            } else {
                throw new NoSuchMethodException("Property '" + name + "' has no mapped getter method on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
            }
        }
        return result;
    }

    @Deprecated
    public FastHashMap getMappedPropertyDescriptors(Class<?> beanClass) {
        if (beanClass == null) {
            return null;
        }
        return this.mappedDescriptorsCache.get(beanClass);
    }

    @Deprecated
    public FastHashMap getMappedPropertyDescriptors(Object bean) {
        if (bean == null) {
            return null;
        }
        return getMappedPropertyDescriptors(bean.getClass());
    }

    public Object getNestedProperty(Object bean, String name) throws IllegalAccessException, NoSuchMethodException, IllegalArgumentException, InvocationTargetException {
        Object bean2;
        Object nestedBean;
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        while (this.resolver.hasNested(name)) {
            String next = this.resolver.next(name);
            if (bean instanceof Map) {
                nestedBean = getPropertyOfMapBean((Map) bean, next);
            } else if (this.resolver.isMapped(next)) {
                nestedBean = getMappedProperty(bean, next);
            } else if (this.resolver.isIndexed(next)) {
                nestedBean = getIndexedProperty(bean, next);
            } else {
                nestedBean = getSimpleProperty(bean, next);
            }
            if (nestedBean == null) {
                throw new NestedNullException("Null property value for '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
            }
            bean = nestedBean;
            name = this.resolver.remove(name);
        }
        if (bean instanceof Map) {
            bean2 = getPropertyOfMapBean((Map) bean, name);
        } else if (this.resolver.isMapped(name)) {
            bean2 = getMappedProperty(bean, name);
        } else if (this.resolver.isIndexed(name)) {
            bean2 = getIndexedProperty(bean, name);
        } else {
            bean2 = getSimpleProperty(bean, name);
        }
        return bean2;
    }

    protected Object getPropertyOfMapBean(Map<?, ?> bean, String propertyName) throws IllegalAccessException, NoSuchMethodException, IllegalArgumentException, InvocationTargetException {
        String name;
        if (this.resolver.isMapped(propertyName) && ((name = this.resolver.getProperty(propertyName)) == null || name.length() == 0)) {
            propertyName = this.resolver.getKey(propertyName);
        }
        if (this.resolver.isIndexed(propertyName) || this.resolver.isMapped(propertyName)) {
            throw new IllegalArgumentException("Indexed or mapped properties are not supported on objects of type Map: " + propertyName);
        }
        return bean.get(propertyName);
    }

    public Object getProperty(Object bean, String name) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return getNestedProperty(bean, name);
    }

    public PropertyDescriptor getPropertyDescriptor(Object bean, String name) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        while (this.resolver.hasNested(name)) {
            String next = this.resolver.next(name);
            Object nestedBean = getProperty(bean, next);
            if (nestedBean == null) {
                throw new NestedNullException("Null property value for '" + next + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
            }
            bean = nestedBean;
            name = this.resolver.remove(name);
        }
        String name2 = this.resolver.getProperty(name);
        if (name2 == null) {
            return null;
        }
        BeanIntrospectionData data = getIntrospectionData(bean.getClass());
        PropertyDescriptor result = data.getDescriptor(name2);
        if (result != null) {
            return result;
        }
        FastHashMap mappedDescriptors = getMappedPropertyDescriptors(bean);
        if (mappedDescriptors == null) {
            mappedDescriptors = new FastHashMap();
            mappedDescriptors.setFast(true);
            this.mappedDescriptorsCache.put(bean.getClass(), mappedDescriptors);
        }
        PropertyDescriptor result2 = (PropertyDescriptor) mappedDescriptors.get(name2);
        if (result2 == null) {
            try {
                result2 = new MappedPropertyDescriptor(name2, bean.getClass());
            } catch (IntrospectionException e) {
            }
            if (result2 != null) {
                mappedDescriptors.put(name2, result2);
            }
        }
        return result2;
    }

    public PropertyDescriptor[] getPropertyDescriptors(Class<?> beanClass) {
        return getIntrospectionData(beanClass).getDescriptors();
    }

    public PropertyDescriptor[] getPropertyDescriptors(Object bean) {
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        return getPropertyDescriptors(bean.getClass());
    }

    public Class<?> getPropertyEditorClass(Object bean, String name) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        PropertyDescriptor descriptor = getPropertyDescriptor(bean, name);
        if (descriptor != null) {
            return descriptor.getPropertyEditorClass();
        }
        return null;
    }

    public Class<?> getPropertyType(Object bean, String name) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Class<?> type;
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        while (this.resolver.hasNested(name)) {
            String next = this.resolver.next(name);
            Object nestedBean = getProperty(bean, next);
            if (nestedBean == null) {
                throw new NestedNullException("Null property value for '" + next + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
            }
            bean = nestedBean;
            name = this.resolver.remove(name);
        }
        String name2 = this.resolver.getProperty(name);
        if (bean instanceof DynaBean) {
            DynaProperty descriptor = ((DynaBean) bean).getDynaClass().getDynaProperty(name2);
            if (descriptor == null || (type = descriptor.getType()) == null) {
                return null;
            }
            if (type.isArray()) {
                return type.getComponentType();
            }
            return type;
        }
        IndexedPropertyDescriptor propertyDescriptor = getPropertyDescriptor(bean, name2);
        if (propertyDescriptor == null) {
            return null;
        }
        if (propertyDescriptor instanceof IndexedPropertyDescriptor) {
            return propertyDescriptor.getIndexedPropertyType();
        }
        if (propertyDescriptor instanceof MappedPropertyDescriptor) {
            return ((MappedPropertyDescriptor) propertyDescriptor).getMappedPropertyType();
        }
        return propertyDescriptor.getPropertyType();
    }

    public Method getReadMethod(PropertyDescriptor descriptor) {
        return MethodUtils.getAccessibleMethod(descriptor.getReadMethod());
    }

    Method getReadMethod(Class<?> clazz, PropertyDescriptor descriptor) {
        return MethodUtils.getAccessibleMethod(clazz, descriptor.getReadMethod());
    }

    public Object getSimpleProperty(Object bean, String name) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if (this.resolver.hasNested(name)) {
            throw new IllegalArgumentException("Nested property names are not allowed: Property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if (this.resolver.isIndexed(name)) {
            throw new IllegalArgumentException("Indexed property names are not allowed: Property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if (this.resolver.isMapped(name)) {
            throw new IllegalArgumentException("Mapped property names are not allowed: Property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if (bean instanceof DynaBean) {
            if (((DynaBean) bean).getDynaClass().getDynaProperty(name) == null) {
                throw new NoSuchMethodException("Unknown property '" + name + "' on dynaclass '" + ((DynaBean) bean).getDynaClass() + OperatorName.SHOW_TEXT_LINE);
            }
            return ((DynaBean) bean).get(name);
        }
        PropertyDescriptor descriptor = getPropertyDescriptor(bean, name);
        if (descriptor == null) {
            throw new NoSuchMethodException("Unknown property '" + name + "' on class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        Method readMethod = getReadMethod(bean.getClass(), descriptor);
        if (readMethod == null) {
            throw new NoSuchMethodException("Property '" + name + "' has no getter method in class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        Object value = invokeMethod(readMethod, bean, EMPTY_OBJECT_ARRAY);
        return value;
    }

    public Method getWriteMethod(PropertyDescriptor descriptor) {
        return MethodUtils.getAccessibleMethod(descriptor.getWriteMethod());
    }

    public Method getWriteMethod(Class<?> clazz, PropertyDescriptor descriptor) {
        BeanIntrospectionData data = getIntrospectionData(clazz);
        return MethodUtils.getAccessibleMethod(clazz, data.getWriteMethod(clazz, descriptor));
    }

    public boolean isReadable(Object bean, String name) throws SecurityException {
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        while (this.resolver.hasNested(name)) {
            String next = this.resolver.next(name);
            try {
                Object nestedBean = getProperty(bean, next);
                if (nestedBean == null) {
                    throw new NestedNullException("Null property value for '" + next + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
                }
                bean = nestedBean;
                name = this.resolver.remove(name);
            } catch (IllegalAccessException e) {
                return false;
            } catch (NoSuchMethodException e2) {
                return false;
            } catch (InvocationTargetException e3) {
                return false;
            }
        }
        String name2 = this.resolver.getProperty(name);
        if (bean instanceof WrapDynaBean) {
            bean = ((WrapDynaBean) bean).getInstance();
        }
        if (bean instanceof DynaBean) {
            return ((DynaBean) bean).getDynaClass().getDynaProperty(name2) != null;
        }
        try {
            IndexedPropertyDescriptor propertyDescriptor = getPropertyDescriptor(bean, name2);
            if (propertyDescriptor != null) {
                Method readMethod = getReadMethod(bean.getClass(), propertyDescriptor);
                if (readMethod == null) {
                    if (propertyDescriptor instanceof IndexedPropertyDescriptor) {
                        readMethod = propertyDescriptor.getIndexedReadMethod();
                    } else if (propertyDescriptor instanceof MappedPropertyDescriptor) {
                        readMethod = ((MappedPropertyDescriptor) propertyDescriptor).getMappedReadMethod();
                    }
                    readMethod = MethodUtils.getAccessibleMethod(bean.getClass(), readMethod);
                }
                return readMethod != null;
            }
            return false;
        } catch (IllegalAccessException e4) {
            return false;
        } catch (NoSuchMethodException e5) {
            return false;
        } catch (InvocationTargetException e6) {
            return false;
        }
    }

    public boolean isWriteable(Object bean, String name) throws SecurityException {
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        while (this.resolver.hasNested(name)) {
            String next = this.resolver.next(name);
            try {
                Object nestedBean = getProperty(bean, next);
                if (nestedBean == null) {
                    throw new NestedNullException("Null property value for '" + next + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
                }
                bean = nestedBean;
                name = this.resolver.remove(name);
            } catch (IllegalAccessException e) {
                return false;
            } catch (NoSuchMethodException e2) {
                return false;
            } catch (InvocationTargetException e3) {
                return false;
            }
        }
        String name2 = this.resolver.getProperty(name);
        if (bean instanceof WrapDynaBean) {
            bean = ((WrapDynaBean) bean).getInstance();
        }
        if (bean instanceof DynaBean) {
            return ((DynaBean) bean).getDynaClass().getDynaProperty(name2) != null;
        }
        try {
            IndexedPropertyDescriptor propertyDescriptor = getPropertyDescriptor(bean, name2);
            if (propertyDescriptor != null) {
                Method writeMethod = getWriteMethod(bean.getClass(), propertyDescriptor);
                if (writeMethod == null) {
                    if (propertyDescriptor instanceof IndexedPropertyDescriptor) {
                        writeMethod = propertyDescriptor.getIndexedWriteMethod();
                    } else if (propertyDescriptor instanceof MappedPropertyDescriptor) {
                        writeMethod = ((MappedPropertyDescriptor) propertyDescriptor).getMappedWriteMethod();
                    }
                    writeMethod = MethodUtils.getAccessibleMethod(bean.getClass(), writeMethod);
                }
                return writeMethod != null;
            }
            return false;
        } catch (IllegalAccessException e4) {
            return false;
        } catch (NoSuchMethodException e5) {
            return false;
        } catch (InvocationTargetException e6) {
            return false;
        }
    }

    public void setIndexedProperty(Object bean, String name, Object value) throws IllegalAccessException, NoSuchMethodException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException {
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        try {
            int index = this.resolver.getIndex(name);
            if (index < 0) {
                throw new IllegalArgumentException("Invalid indexed property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
            }
            setIndexedProperty(bean, this.resolver.getProperty(name), index, value);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid indexed property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
    }

    public void setIndexedProperty(Object bean, String name, int index, Object value) throws IllegalAccessException, NoSuchMethodException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException {
        Method writeMethod;
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null || name.length() == 0) {
            if (bean.getClass().isArray()) {
                Array.set(bean, index, value);
                return;
            } else if (bean instanceof List) {
                List<Object> list = toObjectList(bean);
                list.set(index, value);
                return;
            }
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if (bean instanceof DynaBean) {
            DynaProperty descriptor = ((DynaBean) bean).getDynaClass().getDynaProperty(name);
            if (descriptor == null) {
                throw new NoSuchMethodException("Unknown property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
            }
            ((DynaBean) bean).set(name, index, value);
            return;
        }
        IndexedPropertyDescriptor propertyDescriptor = getPropertyDescriptor(bean, name);
        if (propertyDescriptor == null) {
            throw new NoSuchMethodException("Unknown property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if ((propertyDescriptor instanceof IndexedPropertyDescriptor) && (writeMethod = MethodUtils.getAccessibleMethod(bean.getClass(), propertyDescriptor.getIndexedWriteMethod())) != null) {
            Object[] subscript = {new Integer(index), value};
            try {
                if (this.log.isTraceEnabled()) {
                    String valueClassName = value == null ? "<null>" : value.getClass().getName();
                    this.log.trace("setSimpleProperty: Invoking method " + writeMethod + " with index=" + index + ", value=" + value + " (class " + valueClassName + ")");
                }
                invokeMethod(writeMethod, bean, subscript);
                return;
            } catch (InvocationTargetException e) {
                if (e.getTargetException() instanceof IndexOutOfBoundsException) {
                    throw ((IndexOutOfBoundsException) e.getTargetException());
                }
                throw e;
            }
        }
        Method readMethod = getReadMethod(bean.getClass(), propertyDescriptor);
        if (readMethod == null) {
            throw new NoSuchMethodException("Property '" + name + "' has no getter method on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        Object array = invokeMethod(readMethod, bean, EMPTY_OBJECT_ARRAY);
        if (!array.getClass().isArray()) {
            if (array instanceof List) {
                List<Object> list2 = toObjectList(array);
                list2.set(index, value);
                return;
            }
            throw new IllegalArgumentException("Property '" + name + "' is not indexed on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        Array.set(array, index, value);
    }

    public void setMappedProperty(Object bean, String name, Object value) throws IllegalAccessException, NoSuchMethodException, SecurityException, InvocationTargetException {
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        try {
            String key = this.resolver.getKey(name);
            if (key == null) {
                throw new IllegalArgumentException("Invalid mapped property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
            }
            setMappedProperty(bean, this.resolver.getProperty(name), key, value);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid mapped property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
    }

    public void setMappedProperty(Object bean, String name, String key, Object value) throws IllegalAccessException, NoSuchMethodException, SecurityException, InvocationTargetException {
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if (key == null) {
            throw new IllegalArgumentException("No key specified for property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if (bean instanceof DynaBean) {
            if (((DynaBean) bean).getDynaClass().getDynaProperty(name) == null) {
                throw new NoSuchMethodException("Unknown property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
            }
            ((DynaBean) bean).set(name, key, value);
            return;
        }
        PropertyDescriptor descriptor = getPropertyDescriptor(bean, name);
        if (descriptor == null) {
            throw new NoSuchMethodException("Unknown property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if (descriptor instanceof MappedPropertyDescriptor) {
            Method mappedWriteMethod = MethodUtils.getAccessibleMethod(bean.getClass(), ((MappedPropertyDescriptor) descriptor).getMappedWriteMethod());
            if (mappedWriteMethod != null) {
                Object[] params = {key, value};
                if (this.log.isTraceEnabled()) {
                    String valueClassName = value == null ? "<null>" : value.getClass().getName();
                    this.log.trace("setSimpleProperty: Invoking method " + mappedWriteMethod + " with key=" + key + ", value=" + value + " (class " + valueClassName + ")");
                }
                invokeMethod(mappedWriteMethod, bean, params);
                return;
            }
            throw new NoSuchMethodException("Property '" + name + "' has no mapped setter methodon bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        Method readMethod = getReadMethod(bean.getClass(), descriptor);
        if (readMethod != null) {
            Object invokeResult = invokeMethod(readMethod, bean, EMPTY_OBJECT_ARRAY);
            if (invokeResult instanceof Map) {
                Map<String, Object> map = toPropertyMap(invokeResult);
                map.put(key, value);
                return;
            }
            return;
        }
        throw new NoSuchMethodException("Property '" + name + "' has no mapped getter method on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
    }

    public void setNestedProperty(Object bean, String name, Object value) throws IllegalAccessException, NoSuchMethodException, SecurityException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException {
        Object nestedBean;
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        while (this.resolver.hasNested(name)) {
            String next = this.resolver.next(name);
            if (bean instanceof Map) {
                nestedBean = getPropertyOfMapBean((Map) bean, next);
            } else if (this.resolver.isMapped(next)) {
                nestedBean = getMappedProperty(bean, next);
            } else if (this.resolver.isIndexed(next)) {
                nestedBean = getIndexedProperty(bean, next);
            } else {
                nestedBean = getSimpleProperty(bean, next);
            }
            if (nestedBean == null) {
                throw new NestedNullException("Null property value for '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
            }
            bean = nestedBean;
            name = this.resolver.remove(name);
        }
        if (bean instanceof Map) {
            setPropertyOfMapBean(toPropertyMap(bean), name, value);
            return;
        }
        if (this.resolver.isMapped(name)) {
            setMappedProperty(bean, name, value);
        } else if (this.resolver.isIndexed(name)) {
            setIndexedProperty(bean, name, value);
        } else {
            setSimpleProperty(bean, name, value);
        }
    }

    protected void setPropertyOfMapBean(Map<String, Object> bean, String propertyName, Object value) throws IllegalAccessException, NoSuchMethodException, IllegalArgumentException, InvocationTargetException {
        String name;
        if (this.resolver.isMapped(propertyName) && ((name = this.resolver.getProperty(propertyName)) == null || name.length() == 0)) {
            propertyName = this.resolver.getKey(propertyName);
        }
        if (this.resolver.isIndexed(propertyName) || this.resolver.isMapped(propertyName)) {
            throw new IllegalArgumentException("Indexed or mapped properties are not supported on objects of type Map: " + propertyName);
        }
        bean.put(propertyName, value);
    }

    public void setProperty(Object bean, String name, Object value) throws IllegalAccessException, NoSuchMethodException, SecurityException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException {
        setNestedProperty(bean, name, value);
    }

    public void setSimpleProperty(Object bean, String name, Object value) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified");
        }
        if (name == null) {
            throw new IllegalArgumentException("No name specified for bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if (this.resolver.hasNested(name)) {
            throw new IllegalArgumentException("Nested property names are not allowed: Property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if (this.resolver.isIndexed(name)) {
            throw new IllegalArgumentException("Indexed property names are not allowed: Property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if (this.resolver.isMapped(name)) {
            throw new IllegalArgumentException("Mapped property names are not allowed: Property '" + name + "' on bean class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        if (bean instanceof DynaBean) {
            if (((DynaBean) bean).getDynaClass().getDynaProperty(name) == null) {
                throw new NoSuchMethodException("Unknown property '" + name + "' on dynaclass '" + ((DynaBean) bean).getDynaClass() + OperatorName.SHOW_TEXT_LINE);
            }
            ((DynaBean) bean).set(name, value);
            return;
        }
        PropertyDescriptor descriptor = getPropertyDescriptor(bean, name);
        if (descriptor == null) {
            throw new NoSuchMethodException("Unknown property '" + name + "' on class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        Method writeMethod = getWriteMethod(bean.getClass(), descriptor);
        if (writeMethod == null) {
            throw new NoSuchMethodException("Property '" + name + "' has no setter method in class '" + bean.getClass() + OperatorName.SHOW_TEXT_LINE);
        }
        Object[] values = {value};
        if (this.log.isTraceEnabled()) {
            String valueClassName = value == null ? "<null>" : value.getClass().getName();
            this.log.trace("setSimpleProperty: Invoking method " + writeMethod + " with value " + value + " (class " + valueClassName + ")");
        }
        invokeMethod(writeMethod, bean, values);
    }

    private Object invokeMethod(Method method, Object bean, Object[] values) throws IllegalAccessException, InvocationTargetException {
        String str;
        String str2;
        if (bean == null) {
            throw new IllegalArgumentException("No bean specified - this should have been checked before reaching this method");
        }
        try {
            return method.invoke(bean, values);
        } catch (IllegalArgumentException cause) {
            String valueString = "";
            if (values != null) {
                for (int i = 0; i < values.length; i++) {
                    if (i > 0) {
                        valueString = valueString + ", ";
                    }
                    if (values[i] == null) {
                        str2 = valueString + "<null>";
                    } else {
                        str2 = valueString + values[i].getClass().getName();
                    }
                    valueString = str2;
                }
            }
            String expectedString = "";
            Class<?>[] parTypes = method.getParameterTypes();
            if (parTypes != null) {
                for (int i2 = 0; i2 < parTypes.length; i2++) {
                    if (i2 > 0) {
                        expectedString = expectedString + ", ";
                    }
                    expectedString = expectedString + parTypes[i2].getName();
                }
            }
            IllegalArgumentException e = new IllegalArgumentException("Cannot invoke " + method.getDeclaringClass().getName() + "." + method.getName() + " on bean class '" + bean.getClass() + "' - " + cause.getMessage() + " - had objects of type \"" + valueString + "\" but expected signature \"" + expectedString + OperatorName.SHOW_TEXT_LINE_AND_SPACE);
            if (!BeanUtils.initCause(e, cause)) {
                this.log.error("Method invocation failed", cause);
            }
            throw e;
        } catch (NullPointerException cause2) {
            String valueString2 = "";
            if (values != null) {
                for (int i3 = 0; i3 < values.length; i3++) {
                    if (i3 > 0) {
                        valueString2 = valueString2 + ", ";
                    }
                    if (values[i3] == null) {
                        str = valueString2 + "<null>";
                    } else {
                        str = valueString2 + values[i3].getClass().getName();
                    }
                    valueString2 = str;
                }
            }
            String expectedString2 = "";
            Class<?>[] parTypes2 = method.getParameterTypes();
            if (parTypes2 != null) {
                for (int i4 = 0; i4 < parTypes2.length; i4++) {
                    if (i4 > 0) {
                        expectedString2 = expectedString2 + ", ";
                    }
                    expectedString2 = expectedString2 + parTypes2[i4].getName();
                }
            }
            IllegalArgumentException e2 = new IllegalArgumentException("Cannot invoke " + method.getDeclaringClass().getName() + "." + method.getName() + " on bean class '" + bean.getClass() + "' - " + cause2.getMessage() + " - had objects of type \"" + valueString2 + "\" but expected signature \"" + expectedString2 + OperatorName.SHOW_TEXT_LINE_AND_SPACE);
            if (!BeanUtils.initCause(e2, cause2)) {
                this.log.error("Method invocation failed", cause2);
            }
            throw e2;
        }
    }

    private BeanIntrospectionData getIntrospectionData(Class<?> beanClass) {
        if (beanClass == null) {
            throw new IllegalArgumentException("No bean class specified");
        }
        BeanIntrospectionData data = this.descriptorsCache.get(beanClass);
        if (data == null) {
            data = fetchIntrospectionData(beanClass);
            this.descriptorsCache.put(beanClass, data);
        }
        return data;
    }

    private BeanIntrospectionData fetchIntrospectionData(Class<?> beanClass) {
        DefaultIntrospectionContext ictx = new DefaultIntrospectionContext(beanClass);
        for (BeanIntrospector bi : this.introspectors) {
            try {
                bi.introspect(ictx);
            } catch (IntrospectionException e) {
                this.log.error("Exception during introspection", e);
            }
        }
        return new BeanIntrospectionData(ictx.getPropertyDescriptors());
    }

    private static List<Object> toObjectList(Object obj) {
        List<Object> list = (List) obj;
        return list;
    }

    private static Map<String, Object> toPropertyMap(Object obj) {
        Map<String, Object> map = (Map) obj;
        return map;
    }
}
