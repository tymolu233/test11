package org.apache.commons.collections;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.apache.commons.collections.iterators.EmptyIterator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/MultiHashMap.class */
public class MultiHashMap extends HashMap implements MultiMap {
    private transient Collection values;
    private static final long serialVersionUID = 1943563828307035349L;

    /* renamed from: org.apache.commons.collections.MultiHashMap$1 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/MultiHashMap$1.class */
    static class C01961 {
    }

    public MultiHashMap() {
        this.values = null;
    }

    public MultiHashMap(int initialCapacity) {
        super(initialCapacity);
        this.values = null;
    }

    public MultiHashMap(int initialCapacity, float loadFactor) {
        super(initialCapacity, loadFactor);
        this.values = null;
    }

    public MultiHashMap(Map mapToCopy) {
        super((int) (mapToCopy.size() * 1.4f));
        this.values = null;
        putAll(mapToCopy);
    }

    private void readObject(ObjectInputStream s) throws ClassNotFoundException, IOException {
        s.defaultReadObject();
        String version = "1.2";
        try {
            version = System.getProperty("java.version");
        } catch (SecurityException e) {
        }
        if (version.startsWith("1.2") || version.startsWith("1.3")) {
            for (Map.Entry entry : entrySet()) {
                super.put(entry.getKey(), ((Collection) entry.getValue()).iterator().next());
            }
        }
    }

    public int totalSize() {
        int total = 0;
        Collection<Collection> values = super.values();
        for (Collection coll : values) {
            total += coll.size();
        }
        return total;
    }

    public Collection getCollection(Object key) {
        return (Collection) get(key);
    }

    public int size(Object key) {
        Collection coll = getCollection(key);
        if (coll == null) {
            return 0;
        }
        return coll.size();
    }

    public Iterator iterator(Object key) {
        Collection coll = getCollection(key);
        if (coll == null) {
            return EmptyIterator.INSTANCE;
        }
        return coll.iterator();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map, org.apache.commons.collections.MultiMap
    public Object put(Object key, Object value) {
        Collection coll = getCollection(key);
        if (coll == null) {
            coll = createCollection(null);
            super.put(key, coll);
        }
        boolean results = coll.add(value);
        if (results) {
            return value;
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        if (map instanceof MultiMap) {
            for (Map.Entry entry : map.entrySet()) {
                Collection coll = (Collection) entry.getValue();
                putAll(entry.getKey(), coll);
            }
            return;
        }
        for (Map.Entry entry2 : map.entrySet()) {
            put(entry2.getKey(), entry2.getValue());
        }
    }

    public boolean putAll(Object key, Collection values) {
        if (values == null || values.size() == 0) {
            return false;
        }
        Collection coll = getCollection(key);
        if (coll == null) {
            Collection coll2 = createCollection(values);
            if (coll2.size() == 0) {
                return false;
            }
            super.put(key, coll2);
            return true;
        }
        return coll.addAll(values);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map, org.apache.commons.collections.MultiMap
    public boolean containsValue(Object value) {
        Set<Map.Entry> pairs = super.entrySet();
        if (pairs == null) {
            return false;
        }
        for (Map.Entry keyValuePair : pairs) {
            Collection coll = (Collection) keyValuePair.getValue();
            if (coll.contains(value)) {
                return true;
            }
        }
        return false;
    }

    public boolean containsValue(Object key, Object value) {
        Collection coll = getCollection(key);
        if (coll == null) {
            return false;
        }
        return coll.contains(value);
    }

    @Override // java.util.HashMap, java.util.Map, org.apache.commons.collections.MultiMap
    public Object remove(Object key, Object item) {
        Collection valuesForKey = getCollection(key);
        if (valuesForKey == null) {
            return null;
        }
        boolean removed = valuesForKey.remove(item);
        if (!removed) {
            return null;
        }
        if (valuesForKey.isEmpty()) {
            remove(key);
        }
        return item;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        Set<Map.Entry> pairs = super.entrySet();
        for (Map.Entry keyValuePair : pairs) {
            Collection coll = (Collection) keyValuePair.getValue();
            coll.clear();
        }
        super.clear();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map, org.apache.commons.collections.MultiMap
    public Collection values() {
        Collection vs = this.values;
        if (vs != null) {
            return vs;
        }
        Values values = new Values(this, null);
        this.values = values;
        return values;
    }

    Iterator superValuesIterator() {
        return super.values().iterator();
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/MultiHashMap$Values.class */
    private class Values extends AbstractCollection {
        private final MultiHashMap this$0;

        private Values(MultiHashMap multiHashMap) {
            this.this$0 = multiHashMap;
        }

        Values(MultiHashMap x0, C01961 x1) {
            this(x0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new ValueIterator(this.this$0, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int compt = 0;
            Iterator it = iterator();
            while (it.hasNext()) {
                it.next();
                compt++;
            }
            return compt;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.this$0.clear();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/MultiHashMap$ValueIterator.class */
    private class ValueIterator implements Iterator {
        private Iterator backedIterator;
        private Iterator tempIterator;
        private final MultiHashMap this$0;

        ValueIterator(MultiHashMap x0, C01961 x1) {
            this(x0);
        }

        private ValueIterator(MultiHashMap multiHashMap) {
            this.this$0 = multiHashMap;
            this.backedIterator = multiHashMap.superValuesIterator();
        }

        private boolean searchNextIterator() {
            while (true) {
                if (this.tempIterator == null || !this.tempIterator.hasNext()) {
                    if (!this.backedIterator.hasNext()) {
                        return false;
                    }
                    this.tempIterator = ((Collection) this.backedIterator.next()).iterator();
                } else {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return searchNextIterator();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!searchNextIterator()) {
                throw new NoSuchElementException();
            }
            return this.tempIterator.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.tempIterator == null) {
                throw new IllegalStateException();
            }
            this.tempIterator.remove();
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap
    public Object clone() {
        MultiHashMap cloned = (MultiHashMap) super.clone();
        for (Map.Entry entry : cloned.entrySet()) {
            Collection coll = (Collection) entry.getValue();
            Collection newColl = createCollection(coll);
            entry.setValue(newColl);
        }
        return cloned;
    }

    protected Collection createCollection(Collection coll) {
        if (coll == null) {
            return new ArrayList();
        }
        return new ArrayList(coll);
    }
}
