package org.apache.commons.beanutils;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.apache.commons.collections.Transformer;
import org.apache.commons.collections.keyvalue.AbstractMapEntry;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/BeanMap.class */
public class BeanMap extends AbstractMap<Object, Object> implements Cloneable {
    private transient Object bean;
    private transient HashMap<String, Method> readMethods = new HashMap<>();
    private transient HashMap<String, Method> writeMethods = new HashMap<>();
    private transient HashMap<String, Class<? extends Object>> types = new HashMap<>();
    public static final Object[] NULL_ARGUMENTS = new Object[0];
    private static final Map<Class<? extends Object>, Transformer> typeTransformers = Collections.unmodifiableMap(createTypeTransformers());

    @Deprecated
    public static HashMap defaultTransformers = new HashMap() { // from class: org.apache.commons.beanutils.BeanMap.1
        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object key) {
            return BeanMap.typeTransformers.containsKey(key);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object value) {
            return BeanMap.typeTransformers.containsValue(value);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            return BeanMap.typeTransformers.entrySet();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public Object get(Object key) {
            return BeanMap.typeTransformers.get(key);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return BeanMap.typeTransformers.keySet();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public Object put(Object key, Object value) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public void putAll(Map m) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public Object remove(Object key) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public int size() {
            return BeanMap.typeTransformers.size();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public Collection values() {
            return BeanMap.typeTransformers.values();
        }
    };

    private static Map<Class<? extends Object>, Transformer> createTypeTransformers() {
        Map<Class<? extends Object>, Transformer> defaultTransformers2 = new HashMap<>();
        defaultTransformers2.put(Boolean.TYPE, new Transformer() { // from class: org.apache.commons.beanutils.BeanMap.2
            @Override // org.apache.commons.collections.Transformer
            public Object transform(Object input) {
                return Boolean.valueOf(input.toString());
            }
        });
        defaultTransformers2.put(Character.TYPE, new Transformer() { // from class: org.apache.commons.beanutils.BeanMap.3
            @Override // org.apache.commons.collections.Transformer
            public Object transform(Object input) {
                return new Character(input.toString().charAt(0));
            }
        });
        defaultTransformers2.put(Byte.TYPE, new Transformer() { // from class: org.apache.commons.beanutils.BeanMap.4
            @Override // org.apache.commons.collections.Transformer
            public Object transform(Object input) {
                return Byte.valueOf(input.toString());
            }
        });
        defaultTransformers2.put(Short.TYPE, new Transformer() { // from class: org.apache.commons.beanutils.BeanMap.5
            @Override // org.apache.commons.collections.Transformer
            public Object transform(Object input) {
                return Short.valueOf(input.toString());
            }
        });
        defaultTransformers2.put(Integer.TYPE, new Transformer() { // from class: org.apache.commons.beanutils.BeanMap.6
            @Override // org.apache.commons.collections.Transformer
            public Object transform(Object input) {
                return Integer.valueOf(input.toString());
            }
        });
        defaultTransformers2.put(Long.TYPE, new Transformer() { // from class: org.apache.commons.beanutils.BeanMap.7
            @Override // org.apache.commons.collections.Transformer
            public Object transform(Object input) {
                return Long.valueOf(input.toString());
            }
        });
        defaultTransformers2.put(Float.TYPE, new Transformer() { // from class: org.apache.commons.beanutils.BeanMap.8
            @Override // org.apache.commons.collections.Transformer
            public Object transform(Object input) {
                return Float.valueOf(input.toString());
            }
        });
        defaultTransformers2.put(Double.TYPE, new Transformer() { // from class: org.apache.commons.beanutils.BeanMap.9
            @Override // org.apache.commons.collections.Transformer
            public Object transform(Object input) {
                return Double.valueOf(input.toString());
            }
        });
        return defaultTransformers2;
    }

    public BeanMap() {
    }

    public BeanMap(Object bean) {
        this.bean = bean;
        initialise();
    }

    @Override // java.util.AbstractMap
    public String toString() {
        return "BeanMap<" + String.valueOf(this.bean) + ">";
    }

    @Override // java.util.AbstractMap
    public Object clone() throws IllegalAccessException, InstantiationException, CloneNotSupportedException {
        BeanMap newMap = (BeanMap) super.clone();
        if (this.bean == null) {
            return newMap;
        }
        Class<?> cls = this.bean.getClass();
        try {
            Object newBean = cls.newInstance();
            try {
                newMap.setBean(newBean);
                try {
                    for (Object key : this.readMethods.keySet()) {
                        if (getWriteMethod(key) != null) {
                            newMap.put(key, get(key));
                        }
                    }
                    return newMap;
                } catch (Exception exception) {
                    CloneNotSupportedException cnse = new CloneNotSupportedException("Unable to copy bean values to cloned bean map: " + exception);
                    BeanUtils.initCause(cnse, exception);
                    throw cnse;
                }
            } catch (Exception exception2) {
                CloneNotSupportedException cnse2 = new CloneNotSupportedException("Unable to set bean in the cloned bean map: " + exception2);
                BeanUtils.initCause(cnse2, exception2);
                throw cnse2;
            }
        } catch (Exception e) {
            CloneNotSupportedException cnse3 = new CloneNotSupportedException("Unable to instantiate the underlying bean \"" + cls.getName() + "\": " + e);
            BeanUtils.initCause(cnse3, e);
            throw cnse3;
        }
    }

    public void putAllWriteable(BeanMap map) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, ClassCastException, InvocationTargetException {
        for (Object key : map.readMethods.keySet()) {
            if (getWriteMethod(key) != null) {
                put(key, map.get(key));
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (this.bean == null) {
            return;
        }
        Class<?> cls = null;
        try {
            cls = this.bean.getClass();
            this.bean = cls.newInstance();
        } catch (Exception e) {
            UnsupportedOperationException uoe = new UnsupportedOperationException("Could not create new instance of class: " + cls);
            BeanUtils.initCause(uoe, e);
            throw uoe;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object name) {
        Method method = getReadMethod(name);
        return method != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object value) {
        return super.containsValue(value);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object name) {
        Method method;
        if (this.bean != null && (method = getReadMethod(name)) != null) {
            try {
                return method.invoke(this.bean, NULL_ARGUMENTS);
            } catch (IllegalAccessException e) {
                logWarn(e);
                return null;
            } catch (IllegalArgumentException e2) {
                logWarn(e2);
                return null;
            } catch (NullPointerException e3) {
                logWarn(e3);
                return null;
            } catch (InvocationTargetException e4) {
                logWarn(e4);
                return null;
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object name, Object value) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, ClassCastException, InvocationTargetException {
        if (this.bean != null) {
            Object oldValue = get(name);
            Method method = getWriteMethod(name);
            if (method == null) {
                throw new IllegalArgumentException("The bean of type: " + this.bean.getClass().getName() + " has no property called: " + name);
            }
            try {
                Object[] arguments = createWriteMethodArguments(method, value);
                method.invoke(this.bean, arguments);
                Object newValue = get(name);
                firePropertyChange(name, oldValue, newValue);
                return oldValue;
            } catch (IllegalAccessException e) {
                IllegalArgumentException iae = new IllegalArgumentException(e.getMessage());
                if (!BeanUtils.initCause(iae, e)) {
                    logInfo(e);
                }
                throw iae;
            } catch (InvocationTargetException e2) {
                IllegalArgumentException iae2 = new IllegalArgumentException(e2.getMessage());
                if (!BeanUtils.initCause(iae2, e2)) {
                    logInfo(e2);
                }
                throw iae2;
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.readMethods.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Object> keySet() {
        return Collections.unmodifiableSet(this.readMethods.keySet());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<Object, Object>> entrySet() {
        return Collections.unmodifiableSet(new AbstractSet<Map.Entry<Object, Object>>() { // from class: org.apache.commons.beanutils.BeanMap.10
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<Object, Object>> iterator() {
                return BeanMap.this.entryIterator();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return BeanMap.this.readMethods.size();
            }
        });
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<Object> values() {
        ArrayList<Object> answer = new ArrayList<>(this.readMethods.size());
        Iterator<Object> iter = valueIterator();
        while (iter.hasNext()) {
            answer.add(iter.next());
        }
        return Collections.unmodifiableList(answer);
    }

    public Class<?> getType(String name) {
        return this.types.get(name);
    }

    public Iterator<String> keyIterator() {
        return this.readMethods.keySet().iterator();
    }

    public Iterator<Object> valueIterator() {
        final Iterator<?> iter = keyIterator();
        return new Iterator<Object>() { // from class: org.apache.commons.beanutils.BeanMap.11
            @Override // java.util.Iterator
            public boolean hasNext() {
                return iter.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Object key = iter.next();
                return BeanMap.this.get(key);
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("remove() not supported for BeanMap");
            }
        };
    }

    public Iterator<Map.Entry<Object, Object>> entryIterator() {
        final Iterator<String> iter = keyIterator();
        return new Iterator<Map.Entry<Object, Object>>() { // from class: org.apache.commons.beanutils.BeanMap.12
            @Override // java.util.Iterator
            public boolean hasNext() {
                return iter.hasNext();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.Iterator
            public Map.Entry<Object, Object> next() {
                Object key = iter.next();
                Object value = BeanMap.this.get(key);
                Map.Entry<Object, Object> tmpEntry = new Entry(BeanMap.this, key, value);
                return tmpEntry;
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("remove() not supported for BeanMap");
            }
        };
    }

    public Object getBean() {
        return this.bean;
    }

    public void setBean(Object newBean) {
        this.bean = newBean;
        reinitialise();
    }

    public Method getReadMethod(String name) {
        return this.readMethods.get(name);
    }

    public Method getWriteMethod(String name) {
        return this.writeMethods.get(name);
    }

    protected Method getReadMethod(Object name) {
        return this.readMethods.get(name);
    }

    protected Method getWriteMethod(Object name) {
        return this.writeMethods.get(name);
    }

    protected void reinitialise() {
        this.readMethods.clear();
        this.writeMethods.clear();
        this.types.clear();
        initialise();
    }

    private void initialise() {
        if (getBean() == null) {
            return;
        }
        try {
            BeanInfo beanInfo = Introspector.getBeanInfo(getBean().getClass());
            PropertyDescriptor[] propertyDescriptors = beanInfo.getPropertyDescriptors();
            if (propertyDescriptors != null) {
                for (PropertyDescriptor propertyDescriptor : propertyDescriptors) {
                    if (propertyDescriptor != null) {
                        String name = propertyDescriptor.getName();
                        Method readMethod = propertyDescriptor.getReadMethod();
                        Method writeMethod = propertyDescriptor.getWriteMethod();
                        Class<? extends Object> aType = propertyDescriptor.getPropertyType();
                        if (readMethod != null) {
                            this.readMethods.put(name, readMethod);
                        }
                        if (writeMethod != null) {
                            this.writeMethods.put(name, writeMethod);
                        }
                        this.types.put(name, aType);
                    }
                }
            }
        } catch (IntrospectionException e) {
            logWarn(e);
        }
    }

    protected void firePropertyChange(Object key, Object oldValue, Object newValue) {
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/BeanMap$Entry.class */
    protected static class Entry extends AbstractMapEntry {
        private final BeanMap owner;

        protected Entry(BeanMap owner, Object key, Object value) {
            super(key, value);
            this.owner = owner;
        }

        @Override // org.apache.commons.collections.keyvalue.AbstractMapEntry, java.util.Map.Entry
        public Object setValue(Object value) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, ClassCastException, InvocationTargetException {
            Object key = getKey();
            Object oldValue = this.owner.get(key);
            this.owner.put(key, value);
            Object newValue = this.owner.get(key);
            super.setValue(newValue);
            return oldValue;
        }
    }

    protected Object[] createWriteMethodArguments(Method method, Object value) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, ClassCastException {
        if (value != null) {
            try {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes != null && parameterTypes.length > 0) {
                    Class<?> cls = parameterTypes[0];
                    if (!cls.isAssignableFrom(value.getClass())) {
                        value = convertType(cls, value);
                    }
                }
            } catch (InstantiationException e) {
                IllegalArgumentException iae = new IllegalArgumentException(e.getMessage());
                if (!BeanUtils.initCause(iae, e)) {
                    logInfo(e);
                }
                BeanUtils.initCause(iae, e);
                throw iae;
            } catch (InvocationTargetException e2) {
                IllegalArgumentException iae2 = new IllegalArgumentException(e2.getMessage());
                if (!BeanUtils.initCause(iae2, e2)) {
                    logInfo(e2);
                }
                throw iae2;
            }
        }
        Object[] answer = {value};
        return answer;
    }

    protected Object convertType(Class<?> newType, Object value) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?>[] types = {value.getClass()};
        try {
            Constructor<?> constructor = newType.getConstructor(types);
            Object[] arguments = {value};
            return constructor.newInstance(arguments);
        } catch (NoSuchMethodException e) {
            Transformer transformer = getTypeTransformer(newType);
            if (transformer != null) {
                return transformer.transform(value);
            }
            return value;
        }
    }

    protected Transformer getTypeTransformer(Class<?> aType) {
        return typeTransformers.get(aType);
    }

    protected void logInfo(Exception ex) {
        System.out.println("INFO: Exception: " + ex);
    }

    protected void logWarn(Exception ex) {
        System.out.println("WARN: Exception: " + ex);
        ex.printStackTrace();
    }
}
