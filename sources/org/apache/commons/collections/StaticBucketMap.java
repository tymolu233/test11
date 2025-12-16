package org.apache.commons.collections;

import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/StaticBucketMap.class */
public final class StaticBucketMap implements Map {
    private static final int DEFAULT_BUCKETS = 255;
    private Node[] m_buckets;
    private Lock[] m_locks;

    /* renamed from: org.apache.commons.collections.StaticBucketMap$1 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/StaticBucketMap$1.class */
    static class C02031 {
    }

    public StaticBucketMap() {
        this(255);
    }

    public StaticBucketMap(int numBuckets) {
        int size = Math.max(17, numBuckets);
        size = size % 2 == 0 ? size - 1 : size;
        this.m_buckets = new Node[size];
        this.m_locks = new Lock[size];
        for (int i = 0; i < size; i++) {
            this.m_locks[i] = new Lock(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getHash(Object key) {
        if (key == null) {
            return 0;
        }
        int hash = key.hashCode();
        int hash2 = hash + ((hash << 15) ^ (-1));
        int hash3 = hash2 ^ (hash2 >>> 10);
        int hash4 = hash3 + (hash3 << 3);
        int hash5 = hash4 ^ (hash4 >>> 6);
        int hash6 = hash5 + ((hash5 << 11) ^ (-1));
        int hash7 = (hash6 ^ (hash6 >>> 16)) % this.m_buckets.length;
        return hash7 < 0 ? hash7 * (-1) : hash7;
    }

    @Override // java.util.Map
    public Set keySet() {
        return new KeySet(this, null);
    }

    @Override // java.util.Map
    public int size() {
        int cnt = 0;
        for (int i = 0; i < this.m_buckets.length; i++) {
            cnt += this.m_locks[i].size;
        }
        return cnt;
    }

    @Override // java.util.Map
    public Object put(Object key, Object value) {
        int hash = getHash(key);
        synchronized (this.m_locks[hash]) {
            Node n = this.m_buckets[hash];
            if (n == null) {
                Node n2 = new Node(null);
                n2.key = key;
                n2.value = value;
                this.m_buckets[hash] = n2;
                this.m_locks[hash].size++;
                return null;
            }
            for (Node next = n; next != null; next = next.next) {
                n = next;
                if (n.key == key || (n.key != null && n.key.equals(key))) {
                    Object returnVal = n.value;
                    n.value = value;
                    return returnVal;
                }
            }
            Node newNode = new Node(null);
            newNode.key = key;
            newNode.value = value;
            n.next = newNode;
            this.m_locks[hash].size++;
            return null;
        }
    }

    @Override // java.util.Map
    public Object get(Object key) {
        int hash = getHash(key);
        synchronized (this.m_locks[hash]) {
            for (Node n = this.m_buckets[hash]; n != null; n = n.next) {
                if (n.key == key || (n.key != null && n.key.equals(key))) {
                    return n.value;
                }
            }
            return null;
        }
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        int hash = getHash(key);
        synchronized (this.m_locks[hash]) {
            for (Node n = this.m_buckets[hash]; n != null; n = n.next) {
                if (n.key == key || (n.key != null && n.key.equals(key))) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        for (int i = 0; i < this.m_buckets.length; i++) {
            synchronized (this.m_locks[i]) {
                for (Node n = this.m_buckets[i]; n != null; n = n.next) {
                    if (n.value == value || (n.value != null && n.value.equals(value))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // java.util.Map
    public Collection values() {
        return new Values(this, null);
    }

    @Override // java.util.Map
    public Set entrySet() {
        return new EntrySet(this, null);
    }

    @Override // java.util.Map
    public void putAll(Map other) {
        for (Object key : other.keySet()) {
            put(key, other.get(key));
        }
    }

    @Override // java.util.Map
    public Object remove(Object key) {
        int hash = getHash(key);
        synchronized (this.m_locks[hash]) {
            Node prev = null;
            for (Node n = this.m_buckets[hash]; n != null; n = n.next) {
                if (n.key == key || (n.key != null && n.key.equals(key))) {
                    if (null == prev) {
                        this.m_buckets[hash] = n.next;
                    } else {
                        prev.next = n.next;
                    }
                    this.m_locks[hash].size--;
                    return n.value;
                }
                prev = n;
            }
            return null;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final void clear() {
        for (int i = 0; i < this.m_buckets.length; i++) {
            Lock lock = this.m_locks[i];
            synchronized (lock) {
                this.m_buckets[i] = null;
                lock.size = 0;
            }
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map other = (Map) obj;
        return entrySet().equals(other.entrySet());
    }

    @Override // java.util.Map
    public final int hashCode() {
        int hashCode = 0;
        for (int i = 0; i < this.m_buckets.length; i++) {
            synchronized (this.m_locks[i]) {
                for (Node n = this.m_buckets[i]; n != null; n = n.next) {
                    hashCode += n.hashCode();
                }
            }
        }
        return hashCode;
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/StaticBucketMap$Node.class */
    private static final class Node implements Map.Entry, KeyValue {
        protected Object key;
        protected Object value;
        protected Node next;

        private Node() {
        }

        Node(C02031 x0) {
            this();
        }

        @Override // java.util.Map.Entry, org.apache.commons.collections.KeyValue
        public Object getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry, org.apache.commons.collections.KeyValue
        public Object getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return (this.key == null ? 0 : this.key.hashCode()) ^ (this.value == null ? 0 : this.value.hashCode());
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object o) {
            if (o == null) {
                return false;
            }
            if (o == this) {
                return true;
            }
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry e2 = (Map.Entry) o;
            if (this.key != null ? this.key.equals(e2.getKey()) : e2.getKey() == null) {
                if (this.value != null ? this.value.equals(e2.getValue()) : e2.getValue() == null) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object val) {
            Object retVal = this.value;
            this.value = val;
            return retVal;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/StaticBucketMap$Lock.class */
    private static final class Lock {
        public int size;

        private Lock() {
        }

        Lock(C02031 x0) {
            this();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/StaticBucketMap$EntryIterator.class */
    private class EntryIterator implements Iterator {
        private ArrayList current;
        private int bucket;
        private Map.Entry last;
        private final StaticBucketMap this$0;

        private EntryIterator(StaticBucketMap staticBucketMap) {
            this.this$0 = staticBucketMap;
            this.current = new ArrayList();
        }

        EntryIterator(StaticBucketMap x0, C02031 x1) {
            this(x0);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.current.size() > 0) {
                return true;
            }
            while (this.bucket < this.this$0.m_buckets.length) {
                synchronized (this.this$0.m_locks[this.bucket]) {
                    for (Node n = this.this$0.m_buckets[this.bucket]; n != null; n = n.next) {
                        this.current.add(n);
                    }
                    this.bucket++;
                    if (this.current.size() > 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        protected Map.Entry nextEntry() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.last = (Map.Entry) this.current.remove(this.current.size() - 1);
            return this.last;
        }

        @Override // java.util.Iterator
        public Object next() {
            return nextEntry();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.last == null) {
                throw new IllegalStateException();
            }
            this.this$0.remove(this.last.getKey());
            this.last = null;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/StaticBucketMap$ValueIterator.class */
    private class ValueIterator extends EntryIterator {
        private final StaticBucketMap this$0;

        private ValueIterator(StaticBucketMap staticBucketMap) {
            super(staticBucketMap, null);
            this.this$0 = staticBucketMap;
        }

        ValueIterator(StaticBucketMap x0, C02031 x1) {
            this(x0);
        }

        @Override // org.apache.commons.collections.StaticBucketMap.EntryIterator, java.util.Iterator
        public Object next() {
            return nextEntry().getValue();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/StaticBucketMap$KeyIterator.class */
    private class KeyIterator extends EntryIterator {
        private final StaticBucketMap this$0;

        private KeyIterator(StaticBucketMap staticBucketMap) {
            super(staticBucketMap, null);
            this.this$0 = staticBucketMap;
        }

        KeyIterator(StaticBucketMap x0, C02031 x1) {
            this(x0);
        }

        @Override // org.apache.commons.collections.StaticBucketMap.EntryIterator, java.util.Iterator
        public Object next() {
            return nextEntry().getKey();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/StaticBucketMap$EntrySet.class */
    private class EntrySet extends AbstractSet {
        private final StaticBucketMap this$0;

        private EntrySet(StaticBucketMap staticBucketMap) {
            this.this$0 = staticBucketMap;
        }

        EntrySet(StaticBucketMap x0, C02031 x1) {
            this(x0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.this$0.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new EntryIterator(this.this$0, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            Map.Entry entry = (Map.Entry) o;
            int hash = this.this$0.getHash(entry.getKey());
            synchronized (this.this$0.m_locks[hash]) {
                for (Node n = this.this$0.m_buckets[hash]; n != null; n = n.next) {
                    if (n.equals(entry)) {
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int hash = this.this$0.getHash(entry.getKey());
            synchronized (this.this$0.m_locks[hash]) {
                for (Node n = this.this$0.m_buckets[hash]; n != null; n = n.next) {
                    if (n.equals(entry)) {
                        this.this$0.remove(n.getKey());
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/StaticBucketMap$KeySet.class */
    private class KeySet extends AbstractSet {
        private final StaticBucketMap this$0;

        private KeySet(StaticBucketMap staticBucketMap) {
            this.this$0 = staticBucketMap;
        }

        KeySet(StaticBucketMap x0, C02031 x1) {
            this(x0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.this$0.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new KeyIterator(this.this$0, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            return this.this$0.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            int hash = this.this$0.getHash(o);
            synchronized (this.this$0.m_locks[hash]) {
                for (Node n = this.this$0.m_buckets[hash]; n != null; n = n.next) {
                    Object k = n.getKey();
                    if (k == o || (k != null && k.equals(o))) {
                        this.this$0.remove(k);
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/StaticBucketMap$Values.class */
    private class Values extends AbstractCollection {
        private final StaticBucketMap this$0;

        private Values(StaticBucketMap staticBucketMap) {
            this.this$0 = staticBucketMap;
        }

        Values(StaticBucketMap x0, C02031 x1) {
            this(x0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.this$0.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.this$0.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new ValueIterator(this.this$0, null);
        }
    }

    public void atomic(Runnable r) {
        if (r == null) {
            throw new NullPointerException();
        }
        atomic(r, 0);
    }

    private void atomic(Runnable r, int bucket) {
        if (bucket >= this.m_buckets.length) {
            r.run();
            return;
        }
        synchronized (this.m_locks[bucket]) {
            atomic(r, bucket + 1);
        }
    }
}
