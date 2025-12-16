package org.apache.shiro.util;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/util/MapContext.class */
public class MapContext implements Map<String, Object>, Serializable {
    private static final long serialVersionUID = 5373399119017820322L;
    private final Map<String, Object> backingMap;

    public MapContext() {
        this.backingMap = new HashMap();
    }

    public MapContext(Map<String, Object> map) {
        this();
        if (!CollectionUtils.isEmpty(map)) {
            this.backingMap.putAll(map);
        }
    }

    protected <E> E getTypedValue(String str, Class<E> cls) {
        Object obj = null;
        Object obj2 = this.backingMap.get(str);
        if (obj2 != null) {
            if (!cls.isAssignableFrom(obj2.getClass())) {
                throw new IllegalArgumentException("Invalid object found in SubjectContext Map under key [" + str + "].  Expected type was [" + cls.getName() + "], but the object under that key is of type [" + obj2.getClass().getName() + "].");
            }
            obj = obj2;
        }
        return (E) obj;
    }

    protected void nullSafePut(String key, Object value) {
        if (value != null) {
            put(key, value);
        }
    }

    @Override // java.util.Map
    public int size() {
        return this.backingMap.size();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.backingMap.isEmpty();
    }

    @Override // java.util.Map
    public boolean containsKey(Object o) {
        return this.backingMap.containsKey(o);
    }

    @Override // java.util.Map
    public boolean containsValue(Object o) {
        return this.backingMap.containsValue(o);
    }

    @Override // java.util.Map
    public Object get(Object o) {
        return this.backingMap.get(o);
    }

    @Override // java.util.Map
    public Object put(String s, Object o) {
        return this.backingMap.put(s, o);
    }

    @Override // java.util.Map
    public Object remove(Object o) {
        return this.backingMap.remove(o);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends Object> map) {
        this.backingMap.putAll(map);
    }

    @Override // java.util.Map
    public void clear() {
        this.backingMap.clear();
    }

    @Override // java.util.Map
    public Set<String> keySet() {
        return Collections.unmodifiableSet(this.backingMap.keySet());
    }

    @Override // java.util.Map
    public Collection<Object> values() {
        return Collections.unmodifiableCollection(this.backingMap.values());
    }

    @Override // java.util.Map
    public Set<Map.Entry<String, Object>> entrySet() {
        return Collections.unmodifiableSet(this.backingMap.entrySet());
    }
}
