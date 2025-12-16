package org.apache.commons.beanutils;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/WeakFastHashMap.class */
class WeakFastHashMap<K, V> extends HashMap<K, V> {
    private Map<K, V> map;
    private boolean fast = false;

    public WeakFastHashMap() {
        this.map = null;
        this.map = createMap();
    }

    public WeakFastHashMap(int capacity) {
        this.map = null;
        this.map = createMap(capacity);
    }

    public WeakFastHashMap(int capacity, float factor) {
        this.map = null;
        this.map = createMap(capacity, factor);
    }

    public WeakFastHashMap(Map<? extends K, ? extends V> map) {
        this.map = null;
        this.map = createMap(map);
    }

    public boolean getFast() {
        return this.fast;
    }

    public void setFast(boolean fast) {
        this.fast = fast;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V get(Object key) {
        V v;
        if (this.fast) {
            return this.map.get(key);
        }
        synchronized (this.map) {
            v = this.map.get(key);
        }
        return v;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public int size() {
        int size;
        if (this.fast) {
            return this.map.size();
        }
        synchronized (this.map) {
            size = this.map.size();
        }
        return size;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        boolean zIsEmpty;
        if (this.fast) {
            return this.map.isEmpty();
        }
        synchronized (this.map) {
            zIsEmpty = this.map.isEmpty();
        }
        return zIsEmpty;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        boolean zContainsKey;
        if (this.fast) {
            return this.map.containsKey(key);
        }
        synchronized (this.map) {
            zContainsKey = this.map.containsKey(key);
        }
        return zContainsKey;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object value) {
        boolean zContainsValue;
        if (this.fast) {
            return this.map.containsValue(value);
        }
        synchronized (this.map) {
            zContainsValue = this.map.containsValue(value);
        }
        return zContainsValue;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K key, V value) {
        V vPut;
        V result;
        if (this.fast) {
            synchronized (this) {
                Map<K, V> temp = cloneMap(this.map);
                result = temp.put(key, value);
                this.map = temp;
            }
            return result;
        }
        synchronized (this.map) {
            vPut = this.map.put(key, value);
        }
        return vPut;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> in) {
        if (this.fast) {
            synchronized (this) {
                Map<K, V> temp = cloneMap(this.map);
                temp.putAll(in);
                this.map = temp;
            }
            return;
        }
        synchronized (this.map) {
            this.map.putAll(in);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(Object key) {
        V vRemove;
        V result;
        if (this.fast) {
            synchronized (this) {
                Map<K, V> temp = cloneMap(this.map);
                result = temp.remove(key);
                this.map = temp;
            }
            return result;
        }
        synchronized (this.map) {
            vRemove = this.map.remove(key);
        }
        return vRemove;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (this.fast) {
            synchronized (this) {
                this.map = createMap();
            }
        } else {
            synchronized (this.map) {
                this.map.clear();
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Map)) {
            return false;
        }
        Map<?, ?> mo = (Map) o;
        if (this.fast) {
            if (mo.size() != this.map.size()) {
                return false;
            }
            for (Map.Entry<K, V> e : this.map.entrySet()) {
                K key = e.getKey();
                V value = e.getValue();
                if (value == null) {
                    if (mo.get(key) != null || !mo.containsKey(key)) {
                        return false;
                    }
                } else if (!value.equals(mo.get(key))) {
                    return false;
                }
            }
            return true;
        }
        synchronized (this.map) {
            if (mo.size() != this.map.size()) {
                return false;
            }
            for (Map.Entry<K, V> e2 : this.map.entrySet()) {
                K key2 = e2.getKey();
                V value2 = e2.getValue();
                if (value2 == null) {
                    if (mo.get(key2) != null || !mo.containsKey(key2)) {
                        return false;
                    }
                } else if (!value2.equals(mo.get(key2))) {
                    return false;
                }
            }
            return true;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int i;
        if (this.fast) {
            int h = 0;
            for (Map.Entry<K, V> e : this.map.entrySet()) {
                h += e.hashCode();
            }
            return h;
        }
        synchronized (this.map) {
            int h2 = 0;
            for (Map.Entry<K, V> e2 : this.map.entrySet()) {
                h2 += e2.hashCode();
            }
            i = h2;
        }
        return i;
    }

    @Override // java.util.HashMap, java.util.AbstractMap
    public Object clone() {
        WeakFastHashMap<K, V> results;
        if (this.fast) {
            results = new WeakFastHashMap<>(this.map);
        } else {
            synchronized (this.map) {
                results = new WeakFastHashMap<>(this.map);
            }
        }
        results.setFast(getFast());
        return results;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return new EntrySet();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        return new KeySet();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        return new Values();
    }

    protected Map<K, V> createMap() {
        return new WeakHashMap();
    }

    protected Map<K, V> createMap(int capacity) {
        return new WeakHashMap(capacity);
    }

    protected Map<K, V> createMap(int capacity, float factor) {
        return new WeakHashMap(capacity, factor);
    }

    protected Map<K, V> createMap(Map<? extends K, ? extends V> map) {
        return new WeakHashMap(map);
    }

    protected Map<K, V> cloneMap(Map<? extends K, ? extends V> map) {
        return createMap(map);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/WeakFastHashMap$CollectionView.class */
    private abstract class CollectionView<E> implements Collection<E> {
        protected abstract Collection<E> get(Map<K, V> map);

        protected abstract E iteratorNext(Map.Entry<K, V> entry);

        public CollectionView() {
        }

        @Override // java.util.Collection
        public void clear() {
            if (!WeakFastHashMap.this.fast) {
                synchronized (WeakFastHashMap.this.map) {
                    get(WeakFastHashMap.this.map).clear();
                }
            } else {
                synchronized (WeakFastHashMap.this) {
                    WeakFastHashMap.this.map = WeakFastHashMap.this.createMap();
                }
            }
        }

        @Override // java.util.Collection
        public boolean remove(Object o) {
            boolean zRemove;
            boolean r;
            if (!WeakFastHashMap.this.fast) {
                synchronized (WeakFastHashMap.this.map) {
                    zRemove = get(WeakFastHashMap.this.map).remove(o);
                }
                return zRemove;
            }
            synchronized (WeakFastHashMap.this) {
                Map<K, V> temp = WeakFastHashMap.this.cloneMap(WeakFastHashMap.this.map);
                r = get(temp).remove(o);
                WeakFastHashMap.this.map = temp;
            }
            return r;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> o) {
            boolean zRemoveAll;
            boolean r;
            if (!WeakFastHashMap.this.fast) {
                synchronized (WeakFastHashMap.this.map) {
                    zRemoveAll = get(WeakFastHashMap.this.map).removeAll(o);
                }
                return zRemoveAll;
            }
            synchronized (WeakFastHashMap.this) {
                Map<K, V> temp = WeakFastHashMap.this.cloneMap(WeakFastHashMap.this.map);
                r = get(temp).removeAll(o);
                WeakFastHashMap.this.map = temp;
            }
            return r;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> o) {
            boolean zRetainAll;
            boolean r;
            if (!WeakFastHashMap.this.fast) {
                synchronized (WeakFastHashMap.this.map) {
                    zRetainAll = get(WeakFastHashMap.this.map).retainAll(o);
                }
                return zRetainAll;
            }
            synchronized (WeakFastHashMap.this) {
                Map<K, V> temp = WeakFastHashMap.this.cloneMap(WeakFastHashMap.this.map);
                r = get(temp).retainAll(o);
                WeakFastHashMap.this.map = temp;
            }
            return r;
        }

        @Override // java.util.Collection
        public int size() {
            int size;
            if (!WeakFastHashMap.this.fast) {
                synchronized (WeakFastHashMap.this.map) {
                    size = get(WeakFastHashMap.this.map).size();
                }
                return size;
            }
            return get(WeakFastHashMap.this.map).size();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            boolean zIsEmpty;
            if (!WeakFastHashMap.this.fast) {
                synchronized (WeakFastHashMap.this.map) {
                    zIsEmpty = get(WeakFastHashMap.this.map).isEmpty();
                }
                return zIsEmpty;
            }
            return get(WeakFastHashMap.this.map).isEmpty();
        }

        @Override // java.util.Collection
        public boolean contains(Object o) {
            boolean zContains;
            if (!WeakFastHashMap.this.fast) {
                synchronized (WeakFastHashMap.this.map) {
                    zContains = get(WeakFastHashMap.this.map).contains(o);
                }
                return zContains;
            }
            return get(WeakFastHashMap.this.map).contains(o);
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> o) {
            boolean zContainsAll;
            if (!WeakFastHashMap.this.fast) {
                synchronized (WeakFastHashMap.this.map) {
                    zContainsAll = get(WeakFastHashMap.this.map).containsAll(o);
                }
                return zContainsAll;
            }
            return get(WeakFastHashMap.this.map).containsAll(o);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            T[] tArr2;
            if (!WeakFastHashMap.this.fast) {
                synchronized (WeakFastHashMap.this.map) {
                    tArr2 = (T[]) get(WeakFastHashMap.this.map).toArray(tArr);
                }
                return tArr2;
            }
            return (T[]) get(WeakFastHashMap.this.map).toArray(tArr);
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            Object[] array;
            if (!WeakFastHashMap.this.fast) {
                synchronized (WeakFastHashMap.this.map) {
                    array = get(WeakFastHashMap.this.map).toArray();
                }
                return array;
            }
            return get(WeakFastHashMap.this.map).toArray();
        }

        @Override // java.util.Collection
        public boolean equals(Object o) {
            boolean zEquals;
            if (o != this) {
                if (!WeakFastHashMap.this.fast) {
                    synchronized (WeakFastHashMap.this.map) {
                        zEquals = get(WeakFastHashMap.this.map).equals(o);
                    }
                    return zEquals;
                }
                return get(WeakFastHashMap.this.map).equals(o);
            }
            return true;
        }

        @Override // java.util.Collection
        public int hashCode() {
            int iHashCode;
            if (!WeakFastHashMap.this.fast) {
                synchronized (WeakFastHashMap.this.map) {
                    iHashCode = get(WeakFastHashMap.this.map).hashCode();
                }
                return iHashCode;
            }
            return get(WeakFastHashMap.this.map).hashCode();
        }

        @Override // java.util.Collection
        public boolean add(E o) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends E> c) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<E> iterator() {
            return new CollectionViewIterator();
        }

        /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/WeakFastHashMap$CollectionView$CollectionViewIterator.class */
        private class CollectionViewIterator implements Iterator<E> {
            private Map<K, V> expected;
            private Map.Entry<K, V> lastReturned = null;
            private final Iterator<Map.Entry<K, V>> iterator;

            public CollectionViewIterator() {
                this.expected = WeakFastHashMap.this.map;
                this.iterator = this.expected.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.expected != WeakFastHashMap.this.map) {
                    throw new ConcurrentModificationException();
                }
                return this.iterator.hasNext();
            }

            @Override // java.util.Iterator
            public E next() {
                if (this.expected != WeakFastHashMap.this.map) {
                    throw new ConcurrentModificationException();
                }
                this.lastReturned = this.iterator.next();
                return (E) CollectionView.this.iteratorNext(this.lastReturned);
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.lastReturned != null) {
                    if (WeakFastHashMap.this.fast) {
                        synchronized (WeakFastHashMap.this) {
                            if (this.expected != WeakFastHashMap.this.map) {
                                throw new ConcurrentModificationException();
                            }
                            WeakFastHashMap.this.remove(this.lastReturned.getKey());
                            this.lastReturned = null;
                            this.expected = WeakFastHashMap.this.map;
                        }
                        return;
                    }
                    this.iterator.remove();
                    this.lastReturned = null;
                    return;
                }
                throw new IllegalStateException();
            }
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/WeakFastHashMap$KeySet.class */
    private class KeySet extends WeakFastHashMap<K, V>.CollectionView<K> implements Set<K> {
        private KeySet() {
            super();
        }

        @Override // org.apache.commons.beanutils.WeakFastHashMap.CollectionView
        protected Collection<K> get(Map<K, V> map) {
            return map.keySet();
        }

        @Override // org.apache.commons.beanutils.WeakFastHashMap.CollectionView
        protected K iteratorNext(Map.Entry<K, V> entry) {
            return entry.getKey();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/WeakFastHashMap$Values.class */
    private class Values extends WeakFastHashMap<K, V>.CollectionView<V> {
        private Values() {
            super();
        }

        @Override // org.apache.commons.beanutils.WeakFastHashMap.CollectionView
        protected Collection<V> get(Map<K, V> map) {
            return map.values();
        }

        @Override // org.apache.commons.beanutils.WeakFastHashMap.CollectionView
        protected V iteratorNext(Map.Entry<K, V> entry) {
            return entry.getValue();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/WeakFastHashMap$EntrySet.class */
    private class EntrySet extends WeakFastHashMap<K, V>.CollectionView<Map.Entry<K, V>> implements Set<Map.Entry<K, V>> {
        private EntrySet() {
            super();
        }

        @Override // org.apache.commons.beanutils.WeakFastHashMap.CollectionView
        protected Collection<Map.Entry<K, V>> get(Map<K, V> map) {
            return map.entrySet();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.apache.commons.beanutils.WeakFastHashMap.CollectionView
        public Map.Entry<K, V> iteratorNext(Map.Entry<K, V> entry) {
            return entry;
        }
    }
}
