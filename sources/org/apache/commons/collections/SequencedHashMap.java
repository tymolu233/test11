package org.apache.commons.collections;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.apache.commons.collections.list.UnmodifiableList;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/SequencedHashMap.class */
public class SequencedHashMap implements Map, Cloneable, Externalizable {
    private Entry sentinel;
    private HashMap entries;
    private transient long modCount;
    private static final int KEY = 0;
    private static final int VALUE = 1;
    private static final int ENTRY = 2;
    private static final int REMOVED_MASK = Integer.MIN_VALUE;
    private static final long serialVersionUID = 3380552487888102930L;

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/SequencedHashMap$Entry.class */
    private static class Entry implements Map.Entry, KeyValue {
        private final Object key;
        private Object value;
        Entry next = null;
        Entry prev = null;

        public Entry(Object key, Object value) {
            this.key = key;
            this.value = value;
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
        public Object setValue(Object value) {
            Object oldValue = this.value;
            this.value = value;
            return oldValue;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return (getKey() == null ? 0 : getKey().hashCode()) ^ (getValue() == null ? 0 : getValue().hashCode());
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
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

        public String toString() {
            return new StringBuffer().append("[").append(getKey()).append("=").append(getValue()).append("]").toString();
        }
    }

    private static final Entry createSentinel() {
        Entry s = new Entry(null, null);
        s.prev = s;
        s.next = s;
        return s;
    }

    public SequencedHashMap() {
        this.modCount = 0L;
        this.sentinel = createSentinel();
        this.entries = new HashMap();
    }

    public SequencedHashMap(int initialSize) {
        this.modCount = 0L;
        this.sentinel = createSentinel();
        this.entries = new HashMap(initialSize);
    }

    public SequencedHashMap(int initialSize, float loadFactor) {
        this.modCount = 0L;
        this.sentinel = createSentinel();
        this.entries = new HashMap(initialSize, loadFactor);
    }

    public SequencedHashMap(Map m) {
        this();
        putAll(m);
    }

    private void removeEntry(Entry entry) {
        entry.next.prev = entry.prev;
        entry.prev.next = entry.next;
    }

    private void insertEntry(Entry entry) {
        entry.next = this.sentinel;
        entry.prev = this.sentinel.prev;
        this.sentinel.prev.next = entry;
        this.sentinel.prev = entry;
    }

    @Override // java.util.Map
    public int size() {
        return this.entries.size();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.sentinel.next == this.sentinel;
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return this.entries.containsKey(key);
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        if (value == null) {
            Entry entry = this.sentinel.next;
            while (true) {
                Entry pos = entry;
                if (pos != this.sentinel) {
                    if (pos.getValue() != null) {
                        entry = pos.next;
                    } else {
                        return true;
                    }
                } else {
                    return false;
                }
            }
        } else {
            Entry entry2 = this.sentinel.next;
            while (true) {
                Entry pos2 = entry2;
                if (pos2 != this.sentinel) {
                    if (!value.equals(pos2.getValue())) {
                        entry2 = pos2.next;
                    } else {
                        return true;
                    }
                } else {
                    return false;
                }
            }
        }
    }

    @Override // java.util.Map
    public Object get(Object o) {
        Entry entry = (Entry) this.entries.get(o);
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    public Map.Entry getFirst() {
        if (isEmpty()) {
            return null;
        }
        return this.sentinel.next;
    }

    public Object getFirstKey() {
        return this.sentinel.next.getKey();
    }

    public Object getFirstValue() {
        return this.sentinel.next.getValue();
    }

    public Map.Entry getLast() {
        if (isEmpty()) {
            return null;
        }
        return this.sentinel.prev;
    }

    public Object getLastKey() {
        return this.sentinel.prev.getKey();
    }

    public Object getLastValue() {
        return this.sentinel.prev.getValue();
    }

    @Override // java.util.Map
    public Object put(Object key, Object value) {
        this.modCount++;
        Object oldValue = null;
        Entry e = (Entry) this.entries.get(key);
        if (e != null) {
            removeEntry(e);
            oldValue = e.setValue(value);
        } else {
            e = new Entry(key, value);
            this.entries.put(key, e);
        }
        insertEntry(e);
        return oldValue;
    }

    @Override // java.util.Map
    public Object remove(Object key) {
        Entry e = removeImpl(key);
        if (e == null) {
            return null;
        }
        return e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Entry removeImpl(Object key) {
        Entry e = (Entry) this.entries.remove(key);
        if (e == null) {
            return null;
        }
        this.modCount++;
        removeEntry(e);
        return e;
    }

    @Override // java.util.Map
    public void putAll(Map t) {
        for (Map.Entry entry : t.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public void clear() {
        this.modCount++;
        this.entries.clear();
        this.sentinel.next = this.sentinel;
        this.sentinel.prev = this.sentinel;
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        return entrySet().equals(((Map) obj).entrySet());
    }

    @Override // java.util.Map
    public int hashCode() {
        return entrySet().hashCode();
    }

    public String toString() {
        StringBuffer buf = new StringBuffer();
        buf.append('[');
        Entry entry = this.sentinel.next;
        while (true) {
            Entry pos = entry;
            if (pos != this.sentinel) {
                buf.append(pos.getKey());
                buf.append('=');
                buf.append(pos.getValue());
                if (pos.next != this.sentinel) {
                    buf.append(',');
                }
                entry = pos.next;
            } else {
                buf.append(']');
                return buf.toString();
            }
        }
    }

    @Override // java.util.Map
    public Set keySet() {
        return new AbstractSet(this) { // from class: org.apache.commons.collections.SequencedHashMap.1
            private final SequencedHashMap this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new OrderedIterator(this.this$0, 0);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object o) {
                Entry e = this.this$0.removeImpl(o);
                return e != null;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                this.this$0.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.this$0.size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return this.this$0.isEmpty();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object o) {
                return this.this$0.containsKey(o);
            }
        };
    }

    @Override // java.util.Map
    public Collection values() {
        return new AbstractCollection(this) { // from class: org.apache.commons.collections.SequencedHashMap.2
            private final SequencedHashMap this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            public Iterator iterator() {
                return new OrderedIterator(this.this$0, 1);
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public boolean remove(Object value) {
                if (value == null) {
                    Entry entry = this.this$0.sentinel.next;
                    while (true) {
                        Entry pos = entry;
                        if (pos != this.this$0.sentinel) {
                            if (pos.getValue() == null) {
                                this.this$0.removeImpl(pos.getKey());
                                return true;
                            }
                            entry = pos.next;
                        } else {
                            return false;
                        }
                    }
                } else {
                    Entry entry2 = this.this$0.sentinel.next;
                    while (true) {
                        Entry pos2 = entry2;
                        if (pos2 != this.this$0.sentinel) {
                            if (value.equals(pos2.getValue())) {
                                this.this$0.removeImpl(pos2.getKey());
                                return true;
                            }
                            entry2 = pos2.next;
                        } else {
                            return false;
                        }
                    }
                }
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public void clear() {
                this.this$0.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public int size() {
                return this.this$0.size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public boolean isEmpty() {
                return this.this$0.isEmpty();
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public boolean contains(Object o) {
                return this.this$0.containsValue(o);
            }
        };
    }

    @Override // java.util.Map
    public Set entrySet() {
        return new AbstractSet(this) { // from class: org.apache.commons.collections.SequencedHashMap.3
            private final SequencedHashMap this$0;

            {
                this.this$0 = this;
            }

            private Entry findEntry(Object o) {
                if (o == null || !(o instanceof Map.Entry)) {
                    return null;
                }
                Map.Entry e = (Map.Entry) o;
                Entry entry = (Entry) this.this$0.entries.get(e.getKey());
                if (entry != null && entry.equals(e)) {
                    return entry;
                }
                return null;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new OrderedIterator(this.this$0, 2);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object o) {
                Entry e = findEntry(o);
                return (e == null || this.this$0.removeImpl(e.getKey()) == null) ? false : true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                this.this$0.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.this$0.size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return this.this$0.isEmpty();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object o) {
                return findEntry(o) != null;
            }
        };
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/SequencedHashMap$OrderedIterator.class */
    private class OrderedIterator implements Iterator {
        private int returnType;
        private Entry pos;
        private transient long expectedModCount;
        private final SequencedHashMap this$0;

        public OrderedIterator(SequencedHashMap sequencedHashMap, int returnType) {
            this.this$0 = sequencedHashMap;
            this.pos = this.this$0.sentinel;
            this.expectedModCount = this.this$0.modCount;
            this.returnType = returnType | Integer.MIN_VALUE;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.pos.next != this.this$0.sentinel;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.this$0.modCount == this.expectedModCount) {
                if (this.pos.next == this.this$0.sentinel) {
                    throw new NoSuchElementException();
                }
                this.returnType &= Integer.MAX_VALUE;
                this.pos = this.pos.next;
                switch (this.returnType) {
                    case 0:
                        return this.pos.getKey();
                    case 1:
                        return this.pos.getValue();
                    case 2:
                        return this.pos;
                    default:
                        throw new Error(new StringBuffer().append("bad iterator type: ").append(this.returnType).toString());
                }
            }
            throw new ConcurrentModificationException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if ((this.returnType & Integer.MIN_VALUE) != 0) {
                throw new IllegalStateException("remove() must follow next()");
            }
            if (this.this$0.modCount == this.expectedModCount) {
                this.this$0.removeImpl(this.pos.getKey());
                this.expectedModCount++;
                this.returnType |= Integer.MIN_VALUE;
                return;
            }
            throw new ConcurrentModificationException();
        }
    }

    public Object clone() throws CloneNotSupportedException {
        SequencedHashMap map = (SequencedHashMap) super.clone();
        map.sentinel = createSentinel();
        map.entries = new HashMap();
        map.putAll(this);
        return map;
    }

    private Map.Entry getEntry(int index) {
        Entry pos = this.sentinel;
        if (index < 0) {
            throw new ArrayIndexOutOfBoundsException(new StringBuffer().append(index).append(" < 0").toString());
        }
        int i = -1;
        while (i < index - 1 && pos.next != this.sentinel) {
            i++;
            pos = pos.next;
        }
        if (pos.next == this.sentinel) {
            throw new ArrayIndexOutOfBoundsException(new StringBuffer().append(index).append(" >= ").append(i + 1).toString());
        }
        return pos.next;
    }

    public Object get(int index) {
        return getEntry(index).getKey();
    }

    public Object getValue(int index) {
        return getEntry(index).getValue();
    }

    public int indexOf(Object key) {
        Entry e = (Entry) this.entries.get(key);
        if (e == null) {
            return -1;
        }
        int pos = 0;
        while (e.prev != this.sentinel) {
            pos++;
            e = e.prev;
        }
        return pos;
    }

    public Iterator iterator() {
        return keySet().iterator();
    }

    public int lastIndexOf(Object key) {
        return indexOf(key);
    }

    public List sequence() {
        List l = new ArrayList(size());
        Iterator iter = keySet().iterator();
        while (iter.hasNext()) {
            l.add(iter.next());
        }
        return UnmodifiableList.decorate(l);
    }

    public Object remove(int index) {
        return remove(get(index));
    }

    public void readExternal(ObjectInput in) throws ClassNotFoundException, IOException {
        int size = in.readInt();
        for (int i = 0; i < size; i++) {
            Object key = in.readObject();
            Object value = in.readObject();
            put(key, value);
        }
    }

    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeInt(size());
        Entry entry = this.sentinel.next;
        while (true) {
            Entry pos = entry;
            if (pos != this.sentinel) {
                out.writeObject(pos.getKey());
                out.writeObject(pos.getValue());
                entry = pos.next;
            } else {
                return;
            }
        }
    }
}
