package org.apache.commons.collections;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/ReferenceMap.class */
public class ReferenceMap extends AbstractMap {
    private static final long serialVersionUID = -3370601314380922368L;
    public static final int HARD = 0;
    public static final int SOFT = 1;
    public static final int WEAK = 2;
    private int keyType;
    private int valueType;
    private float loadFactor;
    private boolean purgeValues;
    private transient ReferenceQueue queue;
    private transient Entry[] table;
    private transient int size;
    private transient int threshold;
    private volatile transient int modCount;
    private transient Set keySet;
    private transient Set entrySet;
    private transient Collection values;

    public ReferenceMap() {
        this(0, 1);
    }

    public ReferenceMap(int keyType, int valueType, boolean purgeValues) {
        this(keyType, valueType);
        this.purgeValues = purgeValues;
    }

    public ReferenceMap(int keyType, int valueType) {
        this(keyType, valueType, 16, 0.75f);
    }

    public ReferenceMap(int keyType, int valueType, int capacity, float loadFactor, boolean purgeValues) {
        this(keyType, valueType, capacity, loadFactor);
        this.purgeValues = purgeValues;
    }

    public ReferenceMap(int keyType, int valueType, int capacity, float loadFactor) {
        this.purgeValues = false;
        this.queue = new ReferenceQueue();
        verify("keyType", keyType);
        verify("valueType", valueType);
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        if (loadFactor <= 0.0f || loadFactor >= 1.0f) {
            throw new IllegalArgumentException("Load factor must be greater than 0 and less than 1.");
        }
        this.keyType = keyType;
        this.valueType = valueType;
        int i = 1;
        while (true) {
            int v = i;
            if (v >= capacity) {
                this.table = new Entry[v];
                this.loadFactor = loadFactor;
                this.threshold = (int) (v * loadFactor);
                return;
            }
            i = v * 2;
        }
    }

    private static void verify(String name, int type) {
        if (type < 0 || type > 2) {
            throw new IllegalArgumentException(new StringBuffer().append(name).append(" must be HARD, SOFT, WEAK.").toString());
        }
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        out.writeInt(this.table.length);
        for (Map.Entry entry : entrySet()) {
            out.writeObject(entry.getKey());
            out.writeObject(entry.getValue());
        }
        out.writeObject(null);
    }

    private void readObject(ObjectInputStream inp) throws ClassNotFoundException, IOException {
        inp.defaultReadObject();
        this.table = new Entry[inp.readInt()];
        this.threshold = (int) (this.table.length * this.loadFactor);
        this.queue = new ReferenceQueue();
        Object object = inp.readObject();
        while (true) {
            Object key = object;
            if (key != null) {
                Object value = inp.readObject();
                put(key, value);
                object = inp.readObject();
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object toReference(int type, Object referent, int hash) {
        switch (type) {
            case 0:
                return referent;
            case 1:
                return new SoftRef(hash, referent, this.queue);
            case 2:
                return new WeakRef(hash, referent, this.queue);
            default:
                throw new Error();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Entry getEntry(Object key) {
        if (key == null) {
            return null;
        }
        int hash = key.hashCode();
        int index = indexFor(hash);
        Entry entry = this.table[index];
        while (true) {
            Entry entry2 = entry;
            if (entry2 != null) {
                if (entry2.hash != hash || !key.equals(entry2.getKey())) {
                    entry = entry2.next;
                } else {
                    return entry2;
                }
            } else {
                return null;
            }
        }
    }

    private int indexFor(int hash) {
        int hash2 = hash + ((hash << 15) ^ (-1));
        int hash3 = hash2 ^ (hash2 >>> 10);
        int hash4 = hash3 + (hash3 << 3);
        int hash5 = hash4 ^ (hash4 >>> 6);
        int hash6 = hash5 + ((hash5 << 11) ^ (-1));
        return (hash6 ^ (hash6 >>> 16)) & (this.table.length - 1);
    }

    private void resize() {
        Entry[] old = this.table;
        this.table = new Entry[old.length * 2];
        for (int i = 0; i < old.length; i++) {
            Entry next = old[i];
            while (next != null) {
                Entry entry = next;
                next = next.next;
                int index = indexFor(entry.hash);
                entry.next = this.table[index];
                this.table[index] = entry;
            }
            old[i] = null;
        }
        this.threshold = (int) (this.table.length * this.loadFactor);
    }

    private void purge() {
        Reference referencePoll = this.queue.poll();
        while (true) {
            Reference ref = referencePoll;
            if (ref != null) {
                purge(ref);
                referencePoll = this.queue.poll();
            } else {
                return;
            }
        }
    }

    private void purge(Reference ref) {
        int hash = ref.hashCode();
        int index = indexFor(hash);
        Entry previous = null;
        Entry entry = this.table[index];
        while (true) {
            Entry entry2 = entry;
            if (entry2 != null) {
                if (entry2.purge(ref)) {
                    if (previous == null) {
                        this.table[index] = entry2.next;
                    } else {
                        previous.next = entry2.next;
                    }
                    this.size--;
                    return;
                }
                previous = entry2;
                entry = entry2.next;
            } else {
                return;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        purge();
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        purge();
        return this.size == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        purge();
        Entry entry = getEntry(key);
        return (entry == null || entry.getValue() == null) ? false : true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object key) {
        purge();
        Entry entry = getEntry(key);
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object key, Object value) {
        if (key == null) {
            throw new NullPointerException("null keys not allowed");
        }
        if (value == null) {
            throw new NullPointerException("null values not allowed");
        }
        purge();
        if (this.size + 1 > this.threshold) {
            resize();
        }
        int hash = key.hashCode();
        int index = indexFor(hash);
        Entry entry = this.table[index];
        while (true) {
            Entry entry2 = entry;
            if (entry2 != null) {
                if (hash == entry2.hash && key.equals(entry2.getKey())) {
                    Object result = entry2.getValue();
                    entry2.setValue(value);
                    return result;
                }
                entry = entry2.next;
            } else {
                this.size++;
                this.modCount++;
                this.table[index] = new Entry(this, toReference(this.keyType, key, hash), hash, toReference(this.valueType, value, hash), this.table[index]);
                return null;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object key) {
        if (key == null) {
            return null;
        }
        purge();
        int hash = key.hashCode();
        int index = indexFor(hash);
        Entry previous = null;
        Entry entry = this.table[index];
        while (true) {
            Entry entry2 = entry;
            if (entry2 != null) {
                if (hash == entry2.hash && key.equals(entry2.getKey())) {
                    if (previous == null) {
                        this.table[index] = entry2.next;
                    } else {
                        previous.next = entry2.next;
                    }
                    this.size--;
                    this.modCount++;
                    return entry2.getValue();
                }
                previous = entry2;
                entry = entry2.next;
            } else {
                return null;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.table, (Object) null);
        this.size = 0;
        while (this.queue.poll() != null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.entrySet != null) {
            return this.entrySet;
        }
        this.entrySet = new AbstractSet(this) { // from class: org.apache.commons.collections.ReferenceMap.1
            private final ReferenceMap this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.this$0.size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                this.this$0.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object o) {
                if (o == null || !(o instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry e = (Map.Entry) o;
                Entry e2 = this.this$0.getEntry(e.getKey());
                return e2 != null && e.equals(e2);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object o) {
                boolean r = contains(o);
                if (r) {
                    Map.Entry e = (Map.Entry) o;
                    this.this$0.remove(e.getKey());
                }
                return r;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new EntryIterator(this.this$0);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray() {
                return toArray(new Object[0]);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray(Object[] arr) {
                ArrayList list = new ArrayList();
                Iterator iterator = iterator();
                while (iterator.hasNext()) {
                    Entry e = (Entry) iterator.next();
                    list.add(new org.apache.commons.collections.keyvalue.DefaultMapEntry(e.getKey(), e.getValue()));
                }
                return list.toArray(arr);
            }
        };
        return this.entrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        if (this.keySet != null) {
            return this.keySet;
        }
        this.keySet = new AbstractSet(this) { // from class: org.apache.commons.collections.ReferenceMap.2
            private final ReferenceMap this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.this$0.size();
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
                Object r = this.this$0.remove(o);
                return r != null;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                this.this$0.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray() {
                return toArray(new Object[0]);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray(Object[] array) {
                Collection c = new ArrayList(size());
                Iterator it = iterator();
                while (it.hasNext()) {
                    c.add(it.next());
                }
                return c.toArray(array);
            }
        };
        return this.keySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        if (this.values != null) {
            return this.values;
        }
        this.values = new AbstractCollection(this) { // from class: org.apache.commons.collections.ReferenceMap.3
            private final ReferenceMap this$0;

            {
                this.this$0 = this;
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

            @Override // java.util.AbstractCollection, java.util.Collection
            public Object[] toArray() {
                return toArray(new Object[0]);
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public Object[] toArray(Object[] array) {
                Collection c = new ArrayList(size());
                Iterator it = iterator();
                while (it.hasNext()) {
                    c.add(it.next());
                }
                return c.toArray(array);
            }
        };
        return this.values;
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/ReferenceMap$Entry.class */
    private class Entry implements Map.Entry, KeyValue {
        Object key;
        Object value;
        int hash;
        Entry next;
        private final ReferenceMap this$0;

        public Entry(ReferenceMap referenceMap, Object key, int hash, Object value, Entry next) {
            this.this$0 = referenceMap;
            this.key = key;
            this.hash = hash;
            this.value = value;
            this.next = next;
        }

        @Override // java.util.Map.Entry, org.apache.commons.collections.KeyValue
        public Object getKey() {
            return this.this$0.keyType > 0 ? ((Reference) this.key).get() : this.key;
        }

        @Override // java.util.Map.Entry, org.apache.commons.collections.KeyValue
        public Object getValue() {
            return this.this$0.valueType > 0 ? ((Reference) this.value).get() : this.value;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object object) {
            Object old = getValue();
            if (this.this$0.valueType > 0) {
                ((Reference) this.value).clear();
            }
            this.value = this.this$0.toReference(this.this$0.valueType, object, this.hash);
            return old;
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
            Map.Entry entry = (Map.Entry) o;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return key != null && value != null && key.equals(getKey()) && value.equals(getValue());
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object v = getValue();
            return this.hash ^ (v == null ? 0 : v.hashCode());
        }

        public String toString() {
            return new StringBuffer().append(getKey()).append("=").append(getValue()).toString();
        }

        boolean purge(Reference ref) {
            boolean r = (this.this$0.keyType > 0 && this.key == ref) || (this.this$0.valueType > 0 && this.value == ref);
            if (r) {
                if (this.this$0.keyType > 0) {
                    ((Reference) this.key).clear();
                }
                if (this.this$0.valueType <= 0) {
                    if (this.this$0.purgeValues) {
                        this.value = null;
                    }
                } else {
                    ((Reference) this.value).clear();
                }
            }
            return r;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/ReferenceMap$EntryIterator.class */
    private class EntryIterator implements Iterator {
        int index;
        Entry entry;
        Entry previous;
        Object nextKey;
        Object nextValue;
        Object currentKey;
        Object currentValue;
        int expectedModCount;
        private final ReferenceMap this$0;

        public EntryIterator(ReferenceMap referenceMap) {
            this.this$0 = referenceMap;
            this.index = referenceMap.size() != 0 ? referenceMap.table.length : 0;
            this.expectedModCount = referenceMap.modCount;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            checkMod();
            while (nextNull()) {
                Entry e = this.entry;
                int i = this.index;
                while (e == null && i > 0) {
                    i--;
                    e = this.this$0.table[i];
                }
                this.entry = e;
                this.index = i;
                if (e == null) {
                    this.currentKey = null;
                    this.currentValue = null;
                    return false;
                }
                this.nextKey = e.getKey();
                this.nextValue = e.getValue();
                if (nextNull()) {
                    this.entry = this.entry.next;
                }
            }
            return true;
        }

        private void checkMod() {
            if (this.this$0.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        private boolean nextNull() {
            return this.nextKey == null || this.nextValue == null;
        }

        protected Entry nextEntry() {
            checkMod();
            if (nextNull() && !hasNext()) {
                throw new NoSuchElementException();
            }
            this.previous = this.entry;
            this.entry = this.entry.next;
            this.currentKey = this.nextKey;
            this.currentValue = this.nextValue;
            this.nextKey = null;
            this.nextValue = null;
            return this.previous;
        }

        @Override // java.util.Iterator
        public Object next() {
            return nextEntry();
        }

        @Override // java.util.Iterator
        public void remove() {
            checkMod();
            if (this.previous == null) {
                throw new IllegalStateException();
            }
            this.this$0.remove(this.currentKey);
            this.previous = null;
            this.currentKey = null;
            this.currentValue = null;
            this.expectedModCount = this.this$0.modCount;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/ReferenceMap$ValueIterator.class */
    private class ValueIterator extends EntryIterator {
        private final ReferenceMap this$0;

        private ValueIterator(ReferenceMap referenceMap) {
            super(referenceMap);
            this.this$0 = referenceMap;
        }

        ValueIterator(ReferenceMap x0, C01971 x1) {
            this(x0);
        }

        @Override // org.apache.commons.collections.ReferenceMap.EntryIterator, java.util.Iterator
        public Object next() {
            return nextEntry().getValue();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/ReferenceMap$KeyIterator.class */
    private class KeyIterator extends EntryIterator {
        private final ReferenceMap this$0;

        private KeyIterator(ReferenceMap referenceMap) {
            super(referenceMap);
            this.this$0 = referenceMap;
        }

        KeyIterator(ReferenceMap x0, C01971 x1) {
            this(x0);
        }

        @Override // org.apache.commons.collections.ReferenceMap.EntryIterator, java.util.Iterator
        public Object next() {
            return nextEntry().getKey();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/ReferenceMap$SoftRef.class */
    private static class SoftRef extends SoftReference {
        private int hash;

        public SoftRef(int hash, Object r, ReferenceQueue q) {
            super(r, q);
            this.hash = hash;
        }

        public int hashCode() {
            return this.hash;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/ReferenceMap$WeakRef.class */
    private static class WeakRef extends WeakReference {
        private int hash;

        public WeakRef(int hash, Object r, ReferenceQueue q) {
            super(r, q);
            this.hash = hash;
        }

        public int hashCode() {
            return this.hash;
        }
    }
}
