package org.apache.commons.beanutils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/BaseDynaBeanMapDecorator.class */
public abstract class BaseDynaBeanMapDecorator<K> implements Map<K, Object> {
    private final DynaBean dynaBean;
    private final boolean readOnly;
    private transient Set<K> keySet;

    protected abstract K convertKey(String str);

    public BaseDynaBeanMapDecorator(DynaBean dynaBean) {
        this(dynaBean, true);
    }

    public BaseDynaBeanMapDecorator(DynaBean dynaBean, boolean readOnly) {
        if (dynaBean == null) {
            throw new IllegalArgumentException("DynaBean is null");
        }
        this.dynaBean = dynaBean;
        this.readOnly = readOnly;
    }

    public boolean isReadOnly() {
        return this.readOnly;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        DynaClass dynaClass = getDynaBean().getDynaClass();
        DynaProperty dynaProperty = dynaClass.getDynaProperty(toString(key));
        return dynaProperty != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        DynaProperty[] properties = getDynaProperties();
        for (DynaProperty propertie : properties) {
            String key = propertie.getName();
            Object prop = getDynaBean().get(key);
            if (value == null) {
                if (prop == null) {
                    return true;
                }
            } else if (value.equals(prop)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, Object>> entrySet() {
        DynaProperty[] properties = getDynaProperties();
        Set<Map.Entry<K, Object>> set = new HashSet<>(properties.length);
        for (DynaProperty propertie : properties) {
            K key = convertKey(propertie.getName());
            Object value = getDynaBean().get(propertie.getName());
            set.add(new MapEntry<>(key, value));
        }
        return Collections.unmodifiableSet(set);
    }

    @Override // java.util.Map
    public Object get(Object key) {
        return getDynaBean().get(toString(key));
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return getDynaProperties().length == 0;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        if (this.keySet != null) {
            return this.keySet;
        }
        DynaProperty[] properties = getDynaProperties();
        Set<K> set = new HashSet<>(properties.length);
        for (DynaProperty propertie : properties) {
            set.add(convertKey(propertie.getName()));
        }
        Set<K> set2 = Collections.unmodifiableSet(set);
        DynaClass dynaClass = getDynaBean().getDynaClass();
        if (!(dynaClass instanceof MutableDynaClass)) {
            this.keySet = set2;
        }
        return set2;
    }

    @Override // java.util.Map
    public Object put(K key, Object value) {
        if (isReadOnly()) {
            throw new UnsupportedOperationException("Map is read only");
        }
        String property = toString(key);
        Object previous = getDynaBean().get(property);
        getDynaBean().set(property, value);
        return previous;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends Object> map) {
        if (isReadOnly()) {
            throw new UnsupportedOperationException("Map is read only");
        }
        for (Map.Entry<? extends K, ?> e : map.entrySet()) {
            put(e.getKey(), e.getValue());
        }
    }

    @Override // java.util.Map
    public Object remove(Object key) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public int size() {
        return getDynaProperties().length;
    }

    @Override // java.util.Map
    public Collection<Object> values() {
        DynaProperty[] properties = getDynaProperties();
        List<Object> values = new ArrayList<>(properties.length);
        for (DynaProperty propertie : properties) {
            String key = propertie.getName();
            Object value = getDynaBean().get(key);
            values.add(value);
        }
        return Collections.unmodifiableList(values);
    }

    public DynaBean getDynaBean() {
        return this.dynaBean;
    }

    private DynaProperty[] getDynaProperties() {
        return getDynaBean().getDynaClass().getDynaProperties();
    }

    private String toString(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/BaseDynaBeanMapDecorator$MapEntry.class */
    private static class MapEntry<K> implements Map.Entry<K, Object> {
        private final K key;
        private final Object value;

        MapEntry(K key, Object value) {
            this.key = key;
            this.value = value;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry<?, ?> e = (Map.Entry) o;
            return this.key.equals(e.getKey()) && (this.value != null ? this.value.equals(e.getValue()) : e.getValue() == null);
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.key.hashCode() + (this.value == null ? 0 : this.value.hashCode());
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object value) {
            throw new UnsupportedOperationException();
        }
    }
}
