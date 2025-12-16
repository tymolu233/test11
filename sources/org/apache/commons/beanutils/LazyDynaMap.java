package org.apache.commons.beanutils;

import java.util.Map;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/LazyDynaMap.class */
public class LazyDynaMap extends LazyDynaBean implements MutableDynaClass {
    protected String name;
    protected boolean restricted;
    protected boolean returnNull;

    public LazyDynaMap() {
        this((String) null, (Map<String, Object>) null);
    }

    public LazyDynaMap(String name) {
        this(name, (Map<String, Object>) null);
    }

    public LazyDynaMap(Map<String, Object> values) {
        this((String) null, values);
    }

    public LazyDynaMap(String name, Map<String, Object> values) {
        this.returnNull = false;
        this.name = name == null ? "LazyDynaMap" : name;
        this.values = values == null ? newMap() : values;
        this.dynaClass = this;
    }

    public LazyDynaMap(DynaProperty[] properties) {
        this((String) null, properties);
    }

    public LazyDynaMap(String name, DynaProperty[] properties) {
        this(name, (Map<String, Object>) null);
        if (properties != null) {
            for (DynaProperty propertie : properties) {
                add(propertie);
            }
        }
    }

    public LazyDynaMap(DynaClass dynaClass) {
        this(dynaClass.getName(), dynaClass.getDynaProperties());
    }

    public void setMap(Map<String, Object> values) {
        this.values = values;
    }

    @Override // org.apache.commons.beanutils.LazyDynaBean
    public Map<String, Object> getMap() {
        return this.values;
    }

    @Override // org.apache.commons.beanutils.LazyDynaBean, org.apache.commons.beanutils.DynaBean
    public void set(String name, Object value) {
        if (isRestricted() && !this.values.containsKey(name)) {
            throw new IllegalArgumentException("Invalid property name '" + name + "' (DynaClass is restricted)");
        }
        this.values.put(name, value);
    }

    @Override // org.apache.commons.beanutils.DynaClass
    public String getName() {
        return this.name;
    }

    @Override // org.apache.commons.beanutils.DynaClass
    public DynaProperty getDynaProperty(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Property name is missing.");
        }
        if (!this.values.containsKey(name) && isReturnNull()) {
            return null;
        }
        Object value = this.values.get(name);
        if (value == null) {
            return new DynaProperty(name);
        }
        return new DynaProperty(name, value.getClass());
    }

    @Override // org.apache.commons.beanutils.DynaClass
    public DynaProperty[] getDynaProperties() {
        int i = 0;
        DynaProperty[] properties = new DynaProperty[this.values.size()];
        for (Map.Entry<String, Object> e : this.values.entrySet()) {
            String name = e.getKey();
            Object value = this.values.get(name);
            int i2 = i;
            i++;
            properties[i2] = new DynaProperty(name, value == null ? null : value.getClass());
        }
        return properties;
    }

    @Override // org.apache.commons.beanutils.DynaClass
    public DynaBean newInstance() {
        Map<String, Object> newMap;
        try {
            Map<String, Object> temp = (Map) getMap().getClass().newInstance();
            newMap = temp;
        } catch (Exception e) {
            newMap = newMap();
        }
        LazyDynaMap lazyMap = new LazyDynaMap(newMap);
        DynaProperty[] properties = getDynaProperties();
        if (properties != null) {
            for (DynaProperty propertie : properties) {
                lazyMap.add(propertie);
            }
        }
        return lazyMap;
    }

    @Override // org.apache.commons.beanutils.MutableDynaClass
    public boolean isRestricted() {
        return this.restricted;
    }

    @Override // org.apache.commons.beanutils.MutableDynaClass
    public void setRestricted(boolean restricted) {
        this.restricted = restricted;
    }

    @Override // org.apache.commons.beanutils.MutableDynaClass
    public void add(String name) {
        add(name, null);
    }

    @Override // org.apache.commons.beanutils.MutableDynaClass
    public void add(String name, Class<?> type) {
        if (name == null) {
            throw new IllegalArgumentException("Property name is missing.");
        }
        if (isRestricted()) {
            throw new IllegalStateException("DynaClass is currently restricted. No new properties can be added.");
        }
        Object value = this.values.get(name);
        if (value == null) {
            this.values.put(name, type == null ? null : createProperty(name, type));
        }
    }

    @Override // org.apache.commons.beanutils.MutableDynaClass
    public void add(String name, Class<?> type, boolean readable, boolean writeable) {
        throw new UnsupportedOperationException("readable/writable properties not supported");
    }

    protected void add(DynaProperty property) {
        add(property.getName(), property.getType());
    }

    @Override // org.apache.commons.beanutils.MutableDynaClass
    public void remove(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Property name is missing.");
        }
        if (isRestricted()) {
            throw new IllegalStateException("DynaClass is currently restricted. No properties can be removed.");
        }
        if (this.values.containsKey(name)) {
            this.values.remove(name);
        }
    }

    public boolean isReturnNull() {
        return this.returnNull;
    }

    public void setReturnNull(boolean returnNull) {
        this.returnNull = returnNull;
    }

    @Override // org.apache.commons.beanutils.LazyDynaBean
    protected boolean isDynaProperty(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Property name is missing.");
        }
        return this.values.containsKey(name);
    }
}
