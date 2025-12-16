package org.apache.commons.collections;

import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/FastTreeMap.class */
public class FastTreeMap extends TreeMap {
    protected TreeMap map;
    protected boolean fast = false;

    /* renamed from: org.apache.commons.collections.FastTreeMap$1 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/FastTreeMap$1.class */
    static class C01951 {
    }

    public FastTreeMap() {
        this.map = null;
        this.map = new TreeMap();
    }

    public FastTreeMap(Comparator comparator) {
        this.map = null;
        this.map = new TreeMap(comparator);
    }

    public FastTreeMap(Map map) {
        this.map = null;
        this.map = new TreeMap(map);
    }

    public FastTreeMap(SortedMap map) {
        this.map = null;
        this.map = new TreeMap(map);
    }

    public boolean getFast() {
        return this.fast;
    }

    public void setFast(boolean fast) {
        this.fast = fast;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
    public Object get(Object key) {
        Object obj;
        if (this.fast) {
            return this.map.get(key);
        }
        synchronized (this.map) {
            obj = this.map.get(key);
        }
        return obj;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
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

    @Override // java.util.AbstractMap, java.util.Map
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

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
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

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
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

    @Override // java.util.TreeMap, java.util.SortedMap
    public Comparator comparator() {
        Comparator comparator;
        if (this.fast) {
            return this.map.comparator();
        }
        synchronized (this.map) {
            comparator = this.map.comparator();
        }
        return comparator;
    }

    @Override // java.util.TreeMap, java.util.SortedMap
    public Object firstKey() {
        Object objFirstKey;
        if (this.fast) {
            return this.map.firstKey();
        }
        synchronized (this.map) {
            objFirstKey = this.map.firstKey();
        }
        return objFirstKey;
    }

    @Override // java.util.TreeMap, java.util.SortedMap
    public Object lastKey() {
        Object objLastKey;
        if (this.fast) {
            return this.map.lastKey();
        }
        synchronized (this.map) {
            objLastKey = this.map.lastKey();
        }
        return objLastKey;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
    public Object put(Object key, Object value) {
        Object objPut;
        Object result;
        if (this.fast) {
            synchronized (this) {
                TreeMap temp = (TreeMap) this.map.clone();
                result = temp.put(key, value);
                this.map = temp;
            }
            return result;
        }
        synchronized (this.map) {
            objPut = this.map.put(key, value);
        }
        return objPut;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map in) {
        if (this.fast) {
            synchronized (this) {
                TreeMap temp = (TreeMap) this.map.clone();
                temp.putAll(in);
                this.map = temp;
            }
            return;
        }
        synchronized (this.map) {
            this.map.putAll(in);
        }
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object key) {
        Object objRemove;
        Object result;
        if (this.fast) {
            synchronized (this) {
                TreeMap temp = (TreeMap) this.map.clone();
                result = temp.remove(key);
                this.map = temp;
            }
            return result;
        }
        synchronized (this.map) {
            objRemove = this.map.remove(key);
        }
        return objRemove;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (this.fast) {
            synchronized (this) {
                this.map = new TreeMap();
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
        Map mo = (Map) o;
        if (this.fast) {
            if (mo.size() != this.map.size()) {
                return false;
            }
            for (Map.Entry e : this.map.entrySet()) {
                Object key = e.getKey();
                Object value = e.getValue();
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
            for (Map.Entry e2 : this.map.entrySet()) {
                Object key2 = e2.getKey();
                Object value2 = e2.getValue();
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
            Iterator i2 = this.map.entrySet().iterator();
            while (i2.hasNext()) {
                h += i2.next().hashCode();
            }
            return h;
        }
        synchronized (this.map) {
            int h2 = 0;
            Iterator i3 = this.map.entrySet().iterator();
            while (i3.hasNext()) {
                h2 += i3.next().hashCode();
            }
            i = h2;
        }
        return i;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap
    public Object clone() {
        FastTreeMap results;
        if (this.fast) {
            results = new FastTreeMap((SortedMap) this.map);
        } else {
            synchronized (this.map) {
                results = new FastTreeMap((SortedMap) this.map);
            }
        }
        results.setFast(getFast());
        return results;
    }

    @Override // java.util.TreeMap, java.util.NavigableMap, java.util.SortedMap
    public SortedMap headMap(Object key) {
        SortedMap sortedMapHeadMap;
        if (this.fast) {
            return this.map.headMap(key);
        }
        synchronized (this.map) {
            sortedMapHeadMap = this.map.headMap(key);
        }
        return sortedMapHeadMap;
    }

    @Override // java.util.TreeMap, java.util.NavigableMap, java.util.SortedMap
    public SortedMap subMap(Object fromKey, Object toKey) {
        SortedMap sortedMapSubMap;
        if (this.fast) {
            return this.map.subMap(fromKey, toKey);
        }
        synchronized (this.map) {
            sortedMapSubMap = this.map.subMap(fromKey, toKey);
        }
        return sortedMapSubMap;
    }

    @Override // java.util.TreeMap, java.util.NavigableMap, java.util.SortedMap
    public SortedMap tailMap(Object key) {
        SortedMap sortedMapTailMap;
        if (this.fast) {
            return this.map.tailMap(key);
        }
        synchronized (this.map) {
            sortedMapTailMap = this.map.tailMap(key);
        }
        return sortedMapTailMap;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public Set entrySet() {
        return new EntrySet(this, null);
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public Set keySet() {
        return new KeySet(this, null);
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public Collection values() {
        return new Values(this, null);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/FastTreeMap$CollectionView.class */
    private abstract class CollectionView implements Collection {
        private final FastTreeMap this$0;

        protected abstract Collection get(Map map);

        protected abstract Object iteratorNext(Map.Entry entry);

        public CollectionView(FastTreeMap fastTreeMap) {
            this.this$0 = fastTreeMap;
        }

        @Override // java.util.Collection
        public void clear() {
            if (this.this$0.fast) {
                synchronized (this.this$0) {
                    this.this$0.map = new TreeMap();
                }
                return;
            }
            synchronized (this.this$0.map) {
                get(this.this$0.map).clear();
            }
        }

        @Override // java.util.Collection
        public boolean remove(Object o) {
            boolean zRemove;
            boolean r;
            if (this.this$0.fast) {
                synchronized (this.this$0) {
                    TreeMap temp = (TreeMap) this.this$0.map.clone();
                    r = get(temp).remove(o);
                    this.this$0.map = temp;
                }
                return r;
            }
            synchronized (this.this$0.map) {
                zRemove = get(this.this$0.map).remove(o);
            }
            return zRemove;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection o) {
            boolean zRemoveAll;
            boolean r;
            if (this.this$0.fast) {
                synchronized (this.this$0) {
                    TreeMap temp = (TreeMap) this.this$0.map.clone();
                    r = get(temp).removeAll(o);
                    this.this$0.map = temp;
                }
                return r;
            }
            synchronized (this.this$0.map) {
                zRemoveAll = get(this.this$0.map).removeAll(o);
            }
            return zRemoveAll;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection o) {
            boolean zRetainAll;
            boolean r;
            if (this.this$0.fast) {
                synchronized (this.this$0) {
                    TreeMap temp = (TreeMap) this.this$0.map.clone();
                    r = get(temp).retainAll(o);
                    this.this$0.map = temp;
                }
                return r;
            }
            synchronized (this.this$0.map) {
                zRetainAll = get(this.this$0.map).retainAll(o);
            }
            return zRetainAll;
        }

        @Override // java.util.Collection
        public int size() {
            int size;
            if (this.this$0.fast) {
                return get(this.this$0.map).size();
            }
            synchronized (this.this$0.map) {
                size = get(this.this$0.map).size();
            }
            return size;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            boolean zIsEmpty;
            if (this.this$0.fast) {
                return get(this.this$0.map).isEmpty();
            }
            synchronized (this.this$0.map) {
                zIsEmpty = get(this.this$0.map).isEmpty();
            }
            return zIsEmpty;
        }

        @Override // java.util.Collection
        public boolean contains(Object o) {
            boolean zContains;
            if (this.this$0.fast) {
                return get(this.this$0.map).contains(o);
            }
            synchronized (this.this$0.map) {
                zContains = get(this.this$0.map).contains(o);
            }
            return zContains;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection o) {
            boolean zContainsAll;
            if (this.this$0.fast) {
                return get(this.this$0.map).containsAll(o);
            }
            synchronized (this.this$0.map) {
                zContainsAll = get(this.this$0.map).containsAll(o);
            }
            return zContainsAll;
        }

        @Override // java.util.Collection
        public Object[] toArray(Object[] o) {
            Object[] array;
            if (this.this$0.fast) {
                return get(this.this$0.map).toArray(o);
            }
            synchronized (this.this$0.map) {
                array = get(this.this$0.map).toArray(o);
            }
            return array;
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            Object[] array;
            if (this.this$0.fast) {
                return get(this.this$0.map).toArray();
            }
            synchronized (this.this$0.map) {
                array = get(this.this$0.map).toArray();
            }
            return array;
        }

        @Override // java.util.Collection
        public boolean equals(Object o) {
            boolean zEquals;
            if (o == this) {
                return true;
            }
            if (this.this$0.fast) {
                return get(this.this$0.map).equals(o);
            }
            synchronized (this.this$0.map) {
                zEquals = get(this.this$0.map).equals(o);
            }
            return zEquals;
        }

        @Override // java.util.Collection
        public int hashCode() {
            int iHashCode;
            if (this.this$0.fast) {
                return get(this.this$0.map).hashCode();
            }
            synchronized (this.this$0.map) {
                iHashCode = get(this.this$0.map).hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Collection
        public boolean add(Object o) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection c) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new CollectionViewIterator(this);
        }

        /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/FastTreeMap$CollectionView$CollectionViewIterator.class */
        private class CollectionViewIterator implements Iterator {
            private Map expected;
            private Map.Entry lastReturned = null;
            private Iterator iterator;
            private final CollectionView this$1;

            public CollectionViewIterator(CollectionView collectionView) {
                this.this$1 = collectionView;
                this.expected = collectionView.this$0.map;
                this.iterator = this.expected.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.expected != this.this$1.this$0.map) {
                    throw new ConcurrentModificationException();
                }
                return this.iterator.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                if (this.expected != this.this$1.this$0.map) {
                    throw new ConcurrentModificationException();
                }
                this.lastReturned = (Map.Entry) this.iterator.next();
                return this.this$1.iteratorNext(this.lastReturned);
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.lastReturned != null) {
                    if (this.this$1.this$0.fast) {
                        synchronized (this.this$1.this$0) {
                            if (this.expected == this.this$1.this$0.map) {
                                this.this$1.this$0.remove(this.lastReturned.getKey());
                                this.lastReturned = null;
                                this.expected = this.this$1.this$0.map;
                            } else {
                                throw new ConcurrentModificationException();
                            }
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

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/FastTreeMap$KeySet.class */
    private class KeySet extends CollectionView implements Set {
        private final FastTreeMap this$0;

        private KeySet(FastTreeMap fastTreeMap) {
            super(fastTreeMap);
            this.this$0 = fastTreeMap;
        }

        KeySet(FastTreeMap x0, C01951 x1) {
            this(x0);
        }

        @Override // org.apache.commons.collections.FastTreeMap.CollectionView
        protected Collection get(Map map) {
            return map.keySet();
        }

        @Override // org.apache.commons.collections.FastTreeMap.CollectionView
        protected Object iteratorNext(Map.Entry entry) {
            return entry.getKey();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/FastTreeMap$Values.class */
    private class Values extends CollectionView {
        private final FastTreeMap this$0;

        private Values(FastTreeMap fastTreeMap) {
            super(fastTreeMap);
            this.this$0 = fastTreeMap;
        }

        Values(FastTreeMap x0, C01951 x1) {
            this(x0);
        }

        @Override // org.apache.commons.collections.FastTreeMap.CollectionView
        protected Collection get(Map map) {
            return map.values();
        }

        @Override // org.apache.commons.collections.FastTreeMap.CollectionView
        protected Object iteratorNext(Map.Entry entry) {
            return entry.getValue();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/FastTreeMap$EntrySet.class */
    private class EntrySet extends CollectionView implements Set {
        private final FastTreeMap this$0;

        private EntrySet(FastTreeMap fastTreeMap) {
            super(fastTreeMap);
            this.this$0 = fastTreeMap;
        }

        EntrySet(FastTreeMap x0, C01951 x1) {
            this(x0);
        }

        @Override // org.apache.commons.collections.FastTreeMap.CollectionView
        protected Collection get(Map map) {
            return map.entrySet();
        }

        @Override // org.apache.commons.collections.FastTreeMap.CollectionView
        protected Object iteratorNext(Map.Entry entry) {
            return entry;
        }
    }
}
