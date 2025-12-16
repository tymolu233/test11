package org.apache.commons.collections.map;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.apache.commons.collections.IterableMap;
import org.apache.commons.collections.KeyValue;
import org.apache.commons.collections.MapIterator;
import org.apache.commons.collections.iterators.EmptyIterator;
import org.apache.commons.collections.iterators.EmptyMapIterator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/AbstractHashedMap.class */
public class AbstractHashedMap extends AbstractMap implements IterableMap {
    protected static final String NO_NEXT_ENTRY = "No next() entry in the iteration";
    protected static final String NO_PREVIOUS_ENTRY = "No previous() entry in the iteration";
    protected static final String REMOVE_INVALID = "remove() can only be called once after next()";
    protected static final String GETKEY_INVALID = "getKey() can only be called after next() and before remove()";
    protected static final String GETVALUE_INVALID = "getValue() can only be called after next() and before remove()";
    protected static final String SETVALUE_INVALID = "setValue() can only be called after next() and before remove()";
    protected static final int DEFAULT_CAPACITY = 16;
    protected static final int DEFAULT_THRESHOLD = 12;
    protected static final float DEFAULT_LOAD_FACTOR = 0.75f;
    protected static final int MAXIMUM_CAPACITY = 1073741824;
    protected static final Object NULL = new Object();
    protected transient float loadFactor;
    protected transient int size;
    protected transient HashEntry[] data;
    protected transient int threshold;
    protected transient int modCount;
    protected transient EntrySet entrySet;
    protected transient KeySet keySet;
    protected transient Values values;

    protected AbstractHashedMap() {
    }

    protected AbstractHashedMap(int initialCapacity, float loadFactor, int threshold) {
        this.loadFactor = loadFactor;
        this.data = new HashEntry[initialCapacity];
        this.threshold = threshold;
        init();
    }

    protected AbstractHashedMap(int initialCapacity) {
        this(initialCapacity, DEFAULT_LOAD_FACTOR);
    }

    protected AbstractHashedMap(int initialCapacity, float loadFactor) {
        if (initialCapacity < 1) {
            throw new IllegalArgumentException("Initial capacity must be greater than 0");
        }
        if (loadFactor <= 0.0f || Float.isNaN(loadFactor)) {
            throw new IllegalArgumentException("Load factor must be greater than 0");
        }
        this.loadFactor = loadFactor;
        int initialCapacity2 = calculateNewCapacity(initialCapacity);
        this.threshold = calculateThreshold(initialCapacity2, loadFactor);
        this.data = new HashEntry[initialCapacity2];
        init();
    }

    protected AbstractHashedMap(Map map) {
        this(Math.max(2 * map.size(), 16), DEFAULT_LOAD_FACTOR);
        putAll(map);
    }

    protected void init() {
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object key) {
        Object key2 = convertKey(key);
        int hashCode = hash(key2);
        HashEntry hashEntry = this.data[hashIndex(hashCode, this.data.length)];
        while (true) {
            HashEntry entry = hashEntry;
            if (entry != null) {
                if (entry.hashCode == hashCode && isEqualKey(key2, entry.key)) {
                    return entry.getValue();
                }
                hashEntry = entry.next;
            } else {
                return null;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        Object key2 = convertKey(key);
        int hashCode = hash(key2);
        HashEntry hashEntry = this.data[hashIndex(hashCode, this.data.length)];
        while (true) {
            HashEntry entry = hashEntry;
            if (entry != null) {
                if (entry.hashCode == hashCode && isEqualKey(key2, entry.key)) {
                    return true;
                }
                hashEntry = entry.next;
            } else {
                return false;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0032, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x006e, code lost:
    
        r6 = r6 + 1;
     */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean containsValue(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = r5
            if (r0 != 0) goto L3b
            r0 = 0
            r6 = r0
            r0 = r4
            org.apache.commons.collections.map.AbstractHashedMap$HashEntry[] r0 = r0.data
            int r0 = r0.length
            r7 = r0
        Lc:
            r0 = r6
            r1 = r7
            if (r0 >= r1) goto L38
            r0 = r4
            org.apache.commons.collections.map.AbstractHashedMap$HashEntry[] r0 = r0.data
            r1 = r6
            r0 = r0[r1]
            r8 = r0
        L19:
            r0 = r8
            if (r0 == 0) goto L32
            r0 = r8
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L28
            r0 = 1
            return r0
        L28:
            r0 = r8
            org.apache.commons.collections.map.AbstractHashedMap$HashEntry r0 = r0.next
            r8 = r0
            goto L19
        L32:
            int r6 = r6 + 1
            goto Lc
        L38:
            goto L74
        L3b:
            r0 = 0
            r6 = r0
            r0 = r4
            org.apache.commons.collections.map.AbstractHashedMap$HashEntry[] r0 = r0.data
            int r0 = r0.length
            r7 = r0
        L43:
            r0 = r6
            r1 = r7
            if (r0 >= r1) goto L74
            r0 = r4
            org.apache.commons.collections.map.AbstractHashedMap$HashEntry[] r0 = r0.data
            r1 = r6
            r0 = r0[r1]
            r8 = r0
        L50:
            r0 = r8
            if (r0 == 0) goto L6e
            r0 = r4
            r1 = r5
            r2 = r8
            java.lang.Object r2 = r2.getValue()
            boolean r0 = r0.isEqualValue(r1, r2)
            if (r0 == 0) goto L64
            r0 = 1
            return r0
        L64:
            r0 = r8
            org.apache.commons.collections.map.AbstractHashedMap$HashEntry r0 = r0.next
            r8 = r0
            goto L50
        L6e:
            int r6 = r6 + 1
            goto L43
        L74:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections.map.AbstractHashedMap.containsValue(java.lang.Object):boolean");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object key, Object value) {
        Object key2 = convertKey(key);
        int hashCode = hash(key2);
        int index = hashIndex(hashCode, this.data.length);
        HashEntry hashEntry = this.data[index];
        while (true) {
            HashEntry entry = hashEntry;
            if (entry != null) {
                if (entry.hashCode == hashCode && isEqualKey(key2, entry.key)) {
                    Object oldValue = entry.getValue();
                    updateEntry(entry, value);
                    return oldValue;
                }
                hashEntry = entry.next;
            } else {
                addMapping(index, hashCode, key2, value);
                return null;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        int mapSize = map.size();
        if (mapSize == 0) {
            return;
        }
        int newSize = (int) (((this.size + mapSize) / this.loadFactor) + 1.0f);
        ensureCapacity(calculateNewCapacity(newSize));
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object key) {
        Object key2 = convertKey(key);
        int hashCode = hash(key2);
        int index = hashIndex(hashCode, this.data.length);
        HashEntry previous = null;
        for (HashEntry entry = this.data[index]; entry != null; entry = entry.next) {
            if (entry.hashCode == hashCode && isEqualKey(key2, entry.key)) {
                Object oldValue = entry.getValue();
                removeMapping(entry, index, previous);
                return oldValue;
            }
            previous = entry;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.modCount++;
        HashEntry[] data = this.data;
        for (int i = data.length - 1; i >= 0; i--) {
            data[i] = null;
        }
        this.size = 0;
    }

    protected Object convertKey(Object key) {
        return key == null ? NULL : key;
    }

    protected int hash(Object key) {
        int h = key.hashCode();
        int h2 = h + ((h << 9) ^ (-1));
        int h3 = h2 ^ (h2 >>> 14);
        int h4 = h3 + (h3 << 4);
        return h4 ^ (h4 >>> 10);
    }

    protected boolean isEqualKey(Object key1, Object key2) {
        return key1 == key2 || key1.equals(key2);
    }

    protected boolean isEqualValue(Object value1, Object value2) {
        return value1 == value2 || value1.equals(value2);
    }

    protected int hashIndex(int hashCode, int dataSize) {
        return hashCode & (dataSize - 1);
    }

    protected HashEntry getEntry(Object key) {
        Object key2 = convertKey(key);
        int hashCode = hash(key2);
        HashEntry hashEntry = this.data[hashIndex(hashCode, this.data.length)];
        while (true) {
            HashEntry entry = hashEntry;
            if (entry != null) {
                if (entry.hashCode == hashCode && isEqualKey(key2, entry.key)) {
                    return entry;
                }
                hashEntry = entry.next;
            } else {
                return null;
            }
        }
    }

    protected void updateEntry(HashEntry entry, Object newValue) {
        entry.setValue(newValue);
    }

    protected void reuseEntry(HashEntry entry, int hashIndex, int hashCode, Object key, Object value) {
        entry.next = this.data[hashIndex];
        entry.hashCode = hashCode;
        entry.key = key;
        entry.value = value;
    }

    protected void addMapping(int hashIndex, int hashCode, Object key, Object value) {
        this.modCount++;
        HashEntry entry = createEntry(this.data[hashIndex], hashCode, key, value);
        addEntry(entry, hashIndex);
        this.size++;
        checkCapacity();
    }

    protected HashEntry createEntry(HashEntry next, int hashCode, Object key, Object value) {
        return new HashEntry(next, hashCode, key, value);
    }

    protected void addEntry(HashEntry entry, int hashIndex) {
        this.data[hashIndex] = entry;
    }

    protected void removeMapping(HashEntry entry, int hashIndex, HashEntry previous) {
        this.modCount++;
        removeEntry(entry, hashIndex, previous);
        this.size--;
        destroyEntry(entry);
    }

    protected void removeEntry(HashEntry entry, int hashIndex, HashEntry previous) {
        if (previous == null) {
            this.data[hashIndex] = entry.next;
        } else {
            previous.next = entry.next;
        }
    }

    protected void destroyEntry(HashEntry entry) {
        entry.next = null;
        entry.key = null;
        entry.value = null;
    }

    protected void checkCapacity() {
        int newCapacity;
        if (this.size >= this.threshold && (newCapacity = this.data.length * 2) <= 1073741824) {
            ensureCapacity(newCapacity);
        }
    }

    protected void ensureCapacity(int newCapacity) {
        int oldCapacity = this.data.length;
        if (newCapacity <= oldCapacity) {
            return;
        }
        if (this.size == 0) {
            this.threshold = calculateThreshold(newCapacity, this.loadFactor);
            this.data = new HashEntry[newCapacity];
            return;
        }
        HashEntry[] oldEntries = this.data;
        HashEntry[] newEntries = new HashEntry[newCapacity];
        this.modCount++;
        for (int i = oldCapacity - 1; i >= 0; i--) {
            HashEntry entry = oldEntries[i];
            if (entry != null) {
                oldEntries[i] = null;
                do {
                    HashEntry next = entry.next;
                    int index = hashIndex(entry.hashCode, newCapacity);
                    entry.next = newEntries[index];
                    newEntries[index] = entry;
                    entry = next;
                } while (entry != null);
            }
        }
        this.threshold = calculateThreshold(newCapacity, this.loadFactor);
        this.data = newEntries;
    }

    protected int calculateNewCapacity(int proposedCapacity) {
        int newCapacity = 1;
        if (proposedCapacity > 1073741824) {
            newCapacity = 1073741824;
        } else {
            while (newCapacity < proposedCapacity) {
                newCapacity <<= 1;
            }
            if (newCapacity > 1073741824) {
                newCapacity = 1073741824;
            }
        }
        return newCapacity;
    }

    protected int calculateThreshold(int newCapacity, float factor) {
        return (int) (newCapacity * factor);
    }

    protected HashEntry entryNext(HashEntry entry) {
        return entry.next;
    }

    protected int entryHashCode(HashEntry entry) {
        return entry.hashCode;
    }

    protected Object entryKey(HashEntry entry) {
        return entry.key;
    }

    protected Object entryValue(HashEntry entry) {
        return entry.value;
    }

    @Override // org.apache.commons.collections.IterableMap
    public MapIterator mapIterator() {
        if (this.size == 0) {
            return EmptyMapIterator.INSTANCE;
        }
        return new HashMapIterator(this);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/AbstractHashedMap$HashMapIterator.class */
    protected static class HashMapIterator extends HashIterator implements MapIterator {
        protected HashMapIterator(AbstractHashedMap parent) {
            super(parent);
        }

        @Override // java.util.Iterator, org.apache.commons.collections.MapIterator
        public Object next() {
            return super.nextEntry().getKey();
        }

        @Override // org.apache.commons.collections.MapIterator
        public Object getKey() {
            HashEntry current = currentEntry();
            if (current == null) {
                throw new IllegalStateException(AbstractHashedMap.GETKEY_INVALID);
            }
            return current.getKey();
        }

        @Override // org.apache.commons.collections.MapIterator
        public Object getValue() {
            HashEntry current = currentEntry();
            if (current == null) {
                throw new IllegalStateException(AbstractHashedMap.GETVALUE_INVALID);
            }
            return current.getValue();
        }

        @Override // org.apache.commons.collections.MapIterator
        public Object setValue(Object value) {
            HashEntry current = currentEntry();
            if (current == null) {
                throw new IllegalStateException(AbstractHashedMap.SETVALUE_INVALID);
            }
            return current.setValue(value);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.entrySet == null) {
            this.entrySet = new EntrySet(this);
        }
        return this.entrySet;
    }

    protected Iterator createEntrySetIterator() {
        if (size() == 0) {
            return EmptyIterator.INSTANCE;
        }
        return new EntrySetIterator(this);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/AbstractHashedMap$EntrySet.class */
    protected static class EntrySet extends AbstractSet {
        protected final AbstractHashedMap parent;

        protected EntrySet(AbstractHashedMap parent) {
            this.parent = parent;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.parent.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.parent.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object entry) {
            if (entry instanceof Map.Entry) {
                Map.Entry e = (Map.Entry) entry;
                Map.Entry match = this.parent.getEntry(e.getKey());
                return match != null && match.equals(e);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry) || !contains(obj)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            this.parent.remove(key);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return this.parent.createEntrySetIterator();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/AbstractHashedMap$EntrySetIterator.class */
    protected static class EntrySetIterator extends HashIterator {
        protected EntrySetIterator(AbstractHashedMap parent) {
            super(parent);
        }

        @Override // java.util.Iterator
        public Object next() {
            return super.nextEntry();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        if (this.keySet == null) {
            this.keySet = new KeySet(this);
        }
        return this.keySet;
    }

    protected Iterator createKeySetIterator() {
        if (size() == 0) {
            return EmptyIterator.INSTANCE;
        }
        return new KeySetIterator(this);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/AbstractHashedMap$KeySet.class */
    protected static class KeySet extends AbstractSet {
        protected final AbstractHashedMap parent;

        protected KeySet(AbstractHashedMap parent) {
            this.parent = parent;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.parent.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.parent.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object key) {
            return this.parent.containsKey(key);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object key) {
            boolean result = this.parent.containsKey(key);
            this.parent.remove(key);
            return result;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return this.parent.createKeySetIterator();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/AbstractHashedMap$KeySetIterator.class */
    protected static class KeySetIterator extends EntrySetIterator {
        protected KeySetIterator(AbstractHashedMap parent) {
            super(parent);
        }

        @Override // org.apache.commons.collections.map.AbstractHashedMap.EntrySetIterator, java.util.Iterator
        public Object next() {
            return super.nextEntry().getKey();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        if (this.values == null) {
            this.values = new Values(this);
        }
        return this.values;
    }

    protected Iterator createValuesIterator() {
        if (size() == 0) {
            return EmptyIterator.INSTANCE;
        }
        return new ValuesIterator(this);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/AbstractHashedMap$Values.class */
    protected static class Values extends AbstractCollection {
        protected final AbstractHashedMap parent;

        protected Values(AbstractHashedMap parent) {
            this.parent = parent;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.parent.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.parent.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object value) {
            return this.parent.containsValue(value);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return this.parent.createValuesIterator();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/AbstractHashedMap$ValuesIterator.class */
    protected static class ValuesIterator extends HashIterator {
        protected ValuesIterator(AbstractHashedMap parent) {
            super(parent);
        }

        @Override // java.util.Iterator
        public Object next() {
            return super.nextEntry().getValue();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/AbstractHashedMap$HashEntry.class */
    protected static class HashEntry implements Map.Entry, KeyValue {
        protected HashEntry next;
        protected int hashCode;
        protected Object key;
        protected Object value;

        protected HashEntry(HashEntry next, int hashCode, Object key, Object value) {
            this.next = next;
            this.hashCode = hashCode;
            this.key = key;
            this.value = value;
        }

        @Override // java.util.Map.Entry, org.apache.commons.collections.KeyValue
        public Object getKey() {
            if (this.key == AbstractHashedMap.NULL) {
                return null;
            }
            return this.key;
        }

        @Override // java.util.Map.Entry, org.apache.commons.collections.KeyValue
        public Object getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object value) {
            Object old = this.value;
            this.value = value;
            return old;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry other = (Map.Entry) obj;
            if (getKey() != null ? getKey().equals(other.getKey()) : other.getKey() == null) {
                if (getValue() != null ? getValue().equals(other.getValue()) : other.getValue() == null) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return (getKey() == null ? 0 : getKey().hashCode()) ^ (getValue() == null ? 0 : getValue().hashCode());
        }

        public String toString() {
            return new StringBuffer().append(getKey()).append('=').append(getValue()).toString();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/AbstractHashedMap$HashIterator.class */
    protected static abstract class HashIterator implements Iterator {
        protected final AbstractHashedMap parent;
        protected int hashIndex;
        protected HashEntry last;
        protected HashEntry next;
        protected int expectedModCount;

        protected HashIterator(AbstractHashedMap parent) {
            HashEntry next;
            this.parent = parent;
            HashEntry[] data = parent.data;
            int i = data.length;
            HashEntry hashEntry = null;
            while (true) {
                next = hashEntry;
                if (i <= 0 || next != null) {
                    break;
                }
                i--;
                hashEntry = data[i];
            }
            this.next = next;
            this.hashIndex = i;
            this.expectedModCount = parent.modCount;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.next != null;
        }

        protected HashEntry nextEntry() {
            HashEntry n;
            if (this.parent.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            HashEntry newCurrent = this.next;
            if (newCurrent == null) {
                throw new NoSuchElementException(AbstractHashedMap.NO_NEXT_ENTRY);
            }
            HashEntry[] data = this.parent.data;
            int i = this.hashIndex;
            HashEntry hashEntry = newCurrent.next;
            while (true) {
                n = hashEntry;
                if (n != null || i <= 0) {
                    break;
                }
                i--;
                hashEntry = data[i];
            }
            this.next = n;
            this.hashIndex = i;
            this.last = newCurrent;
            return newCurrent;
        }

        protected HashEntry currentEntry() {
            return this.last;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.last == null) {
                throw new IllegalStateException(AbstractHashedMap.REMOVE_INVALID);
            }
            if (this.parent.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            this.parent.remove(this.last.getKey());
            this.last = null;
            this.expectedModCount = this.parent.modCount;
        }

        public String toString() {
            if (this.last != null) {
                return new StringBuffer().append("Iterator[").append(this.last.getKey()).append("=").append(this.last.getValue()).append("]").toString();
            }
            return "Iterator[]";
        }
    }

    protected void doWriteObject(ObjectOutputStream out) throws IOException {
        out.writeFloat(this.loadFactor);
        out.writeInt(this.data.length);
        out.writeInt(this.size);
        MapIterator it = mapIterator();
        while (it.hasNext()) {
            out.writeObject(it.next());
            out.writeObject(it.getValue());
        }
    }

    protected void doReadObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        this.loadFactor = in.readFloat();
        int capacity = in.readInt();
        int size = in.readInt();
        init();
        this.threshold = calculateThreshold(capacity, this.loadFactor);
        this.data = new HashEntry[capacity];
        for (int i = 0; i < size; i++) {
            Object key = in.readObject();
            Object value = in.readObject();
            put(key, value);
        }
    }

    @Override // java.util.AbstractMap
    protected Object clone() {
        try {
            AbstractHashedMap cloned = (AbstractHashedMap) super.clone();
            cloned.data = new HashEntry[this.data.length];
            cloned.entrySet = null;
            cloned.keySet = null;
            cloned.values = null;
            cloned.modCount = 0;
            cloned.size = 0;
            cloned.init();
            cloned.putAll(this);
            return cloned;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (map.size() != size()) {
            return false;
        }
        MapIterator it = mapIterator();
        while (it.hasNext()) {
            try {
                Object key = it.next();
                Object value = it.getValue();
                if (value == null) {
                    if (map.get(key) != null || !map.containsKey(key)) {
                        return false;
                    }
                } else if (!value.equals(map.get(key))) {
                    return false;
                }
            } catch (ClassCastException e) {
                return false;
            } catch (NullPointerException e2) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int total = 0;
        Iterator it = createEntrySetIterator();
        while (it.hasNext()) {
            total += it.next().hashCode();
        }
        return total;
    }

    @Override // java.util.AbstractMap
    public String toString() {
        if (size() == 0) {
            return "{}";
        }
        StringBuffer buf = new StringBuffer(32 * size());
        buf.append('{');
        MapIterator it = mapIterator();
        boolean hasNext = it.hasNext();
        while (hasNext) {
            Object key = it.next();
            Object value = it.getValue();
            buf.append(key == this ? "(this Map)" : key).append('=').append(value == this ? "(this Map)" : value);
            hasNext = it.hasNext();
            if (hasNext) {
                buf.append(',').append(' ');
            }
        }
        buf.append('}');
        return buf.toString();
    }
}
