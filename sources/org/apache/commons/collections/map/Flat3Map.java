package org.apache.commons.collections.map;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.apache.commons.collections.IterableMap;
import org.apache.commons.collections.MapIterator;
import org.apache.commons.collections.ResettableIterator;
import org.apache.commons.collections.iterators.EmptyIterator;
import org.apache.commons.collections.iterators.EmptyMapIterator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/Flat3Map.class */
public class Flat3Map implements IterableMap, Serializable, Cloneable {
    private static final long serialVersionUID = -6701087419741928296L;
    private transient int size;
    private transient int hash1;
    private transient int hash2;
    private transient int hash3;
    private transient Object key1;
    private transient Object key2;
    private transient Object key3;
    private transient Object value1;
    private transient Object value2;
    private transient Object value3;
    private transient AbstractHashedMap delegateMap;

    public Flat3Map() {
    }

    public Flat3Map(Map map) {
        putAll(map);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object get(java.lang.Object r4) {
        /*
            r3 = this;
            r0 = r3
            org.apache.commons.collections.map.AbstractHashedMap r0 = r0.delegateMap
            if (r0 == 0) goto L10
            r0 = r3
            org.apache.commons.collections.map.AbstractHashedMap r0 = r0.delegateMap
            r1 = r4
            java.lang.Object r0 = r0.get(r1)
            return r0
        L10:
            r0 = r4
            if (r0 != 0) goto L5b
            r0 = r3
            int r0 = r0.size
            switch(r0) {
                case 1: goto L4c;
                case 2: goto L40;
                case 3: goto L34;
                default: goto L58;
            }
        L34:
            r0 = r3
            java.lang.Object r0 = r0.key3
            if (r0 != 0) goto L40
            r0 = r3
            java.lang.Object r0 = r0.value3
            return r0
        L40:
            r0 = r3
            java.lang.Object r0 = r0.key2
            if (r0 != 0) goto L4c
            r0 = r3
            java.lang.Object r0 = r0.value2
            return r0
        L4c:
            r0 = r3
            java.lang.Object r0 = r0.key1
            if (r0 != 0) goto L58
            r0 = r3
            java.lang.Object r0 = r0.value1
            return r0
        L58:
            goto Lcc
        L5b:
            r0 = r3
            int r0 = r0.size
            if (r0 <= 0) goto Lcc
            r0 = r4
            int r0 = r0.hashCode()
            r5 = r0
            r0 = r3
            int r0 = r0.size
            switch(r0) {
                case 1: goto Lb4;
                case 2: goto L9c;
                case 3: goto L84;
                default: goto Lcc;
            }
        L84:
            r0 = r3
            int r0 = r0.hash3
            r1 = r5
            if (r0 != r1) goto L9c
            r0 = r4
            r1 = r3
            java.lang.Object r1 = r1.key3
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L9c
            r0 = r3
            java.lang.Object r0 = r0.value3
            return r0
        L9c:
            r0 = r3
            int r0 = r0.hash2
            r1 = r5
            if (r0 != r1) goto Lb4
            r0 = r4
            r1 = r3
            java.lang.Object r1 = r1.key2
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lb4
            r0 = r3
            java.lang.Object r0 = r0.value2
            return r0
        Lb4:
            r0 = r3
            int r0 = r0.hash1
            r1 = r5
            if (r0 != r1) goto Lcc
            r0 = r4
            r1 = r3
            java.lang.Object r1 = r1.key1
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lcc
            r0 = r3
            java.lang.Object r0 = r0.value1
            return r0
        Lcc:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections.map.Flat3Map.get(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.Map
    public int size() {
        if (this.delegateMap != null) {
            return this.delegateMap.size();
        }
        return this.size;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean containsKey(java.lang.Object r4) {
        /*
            r3 = this;
            r0 = r3
            org.apache.commons.collections.map.AbstractHashedMap r0 = r0.delegateMap
            if (r0 == 0) goto L10
            r0 = r3
            org.apache.commons.collections.map.AbstractHashedMap r0 = r0.delegateMap
            r1 = r4
            boolean r0 = r0.containsKey(r1)
            return r0
        L10:
            r0 = r4
            if (r0 != 0) goto L52
            r0 = r3
            int r0 = r0.size
            switch(r0) {
                case 1: goto L46;
                case 2: goto L3d;
                case 3: goto L34;
                default: goto L4f;
            }
        L34:
            r0 = r3
            java.lang.Object r0 = r0.key3
            if (r0 != 0) goto L3d
            r0 = 1
            return r0
        L3d:
            r0 = r3
            java.lang.Object r0 = r0.key2
            if (r0 != 0) goto L46
            r0 = 1
            return r0
        L46:
            r0 = r3
            java.lang.Object r0 = r0.key1
            if (r0 != 0) goto L4f
            r0 = 1
            return r0
        L4f:
            goto Lbb
        L52:
            r0 = r3
            int r0 = r0.size
            if (r0 <= 0) goto Lbb
            r0 = r4
            int r0 = r0.hashCode()
            r5 = r0
            r0 = r3
            int r0 = r0.size
            switch(r0) {
                case 1: goto La6;
                case 2: goto L91;
                case 3: goto L7c;
                default: goto Lbb;
            }
        L7c:
            r0 = r3
            int r0 = r0.hash3
            r1 = r5
            if (r0 != r1) goto L91
            r0 = r4
            r1 = r3
            java.lang.Object r1 = r1.key3
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L91
            r0 = 1
            return r0
        L91:
            r0 = r3
            int r0 = r0.hash2
            r1 = r5
            if (r0 != r1) goto La6
            r0 = r4
            r1 = r3
            java.lang.Object r1 = r1.key2
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La6
            r0 = 1
            return r0
        La6:
            r0 = r3
            int r0 = r0.hash1
            r1 = r5
            if (r0 != r1) goto Lbb
            r0 = r4
            r1 = r3
            java.lang.Object r1 = r1.key1
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lbb
            r0 = 1
            return r0
        Lbb:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections.map.Flat3Map.containsKey(java.lang.Object):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean containsValue(java.lang.Object r4) {
        /*
            r3 = this;
            r0 = r3
            org.apache.commons.collections.map.AbstractHashedMap r0 = r0.delegateMap
            if (r0 == 0) goto L10
            r0 = r3
            org.apache.commons.collections.map.AbstractHashedMap r0 = r0.delegateMap
            r1 = r4
            boolean r0 = r0.containsValue(r1)
            return r0
        L10:
            r0 = r4
            if (r0 != 0) goto L52
            r0 = r3
            int r0 = r0.size
            switch(r0) {
                case 1: goto L46;
                case 2: goto L3d;
                case 3: goto L34;
                default: goto L4f;
            }
        L34:
            r0 = r3
            java.lang.Object r0 = r0.value3
            if (r0 != 0) goto L3d
            r0 = 1
            return r0
        L3d:
            r0 = r3
            java.lang.Object r0 = r0.value2
            if (r0 != 0) goto L46
            r0 = 1
            return r0
        L46:
            r0 = r3
            java.lang.Object r0 = r0.value1
            if (r0 != 0) goto L4f
            r0 = 1
            return r0
        L4f:
            goto L97
        L52:
            r0 = r3
            int r0 = r0.size
            switch(r0) {
                case 1: goto L8a;
                case 2: goto L7d;
                case 3: goto L70;
                default: goto L97;
            }
        L70:
            r0 = r4
            r1 = r3
            java.lang.Object r1 = r1.value3
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L7d
            r0 = 1
            return r0
        L7d:
            r0 = r4
            r1 = r3
            java.lang.Object r1 = r1.value2
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L8a
            r0 = 1
            return r0
        L8a:
            r0 = r4
            r1 = r3
            java.lang.Object r1 = r1.value1
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L97
            r0 = 1
            return r0
        L97:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections.map.Flat3Map.containsValue(java.lang.Object):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e6  */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object put(java.lang.Object r5, java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections.map.Flat3Map.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        int size = map.size();
        if (size == 0) {
            return;
        }
        if (this.delegateMap != null) {
            this.delegateMap.putAll(map);
            return;
        }
        if (size < 4) {
            for (Map.Entry entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
            return;
        }
        convertToMap();
        this.delegateMap.putAll(map);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void convertToMap() {
        this.delegateMap = createDelegateMap();
        switch (this.size) {
            case 1:
                this.delegateMap.put(this.key1, this.value1);
                break;
            case 2:
                this.delegateMap.put(this.key2, this.value2);
                this.delegateMap.put(this.key1, this.value1);
                break;
            case 3:
                this.delegateMap.put(this.key3, this.value3);
                this.delegateMap.put(this.key2, this.value2);
                this.delegateMap.put(this.key1, this.value1);
                break;
        }
        this.size = 0;
        this.hash3 = 0;
        this.hash2 = 0;
        this.hash1 = 0;
        this.key3 = null;
        this.key2 = null;
        this.key1 = null;
        this.value3 = null;
        this.value2 = null;
        this.value1 = null;
    }

    protected AbstractHashedMap createDelegateMap() {
        return new HashedMap();
    }

    @Override // java.util.Map
    public Object remove(Object key) {
        if (this.delegateMap != null) {
            return this.delegateMap.remove(key);
        }
        if (this.size == 0) {
            return null;
        }
        if (key == null) {
            switch (this.size) {
                case 1:
                    if (this.key1 == null) {
                        Object old = this.value1;
                        this.hash1 = 0;
                        this.key1 = null;
                        this.value1 = null;
                        this.size = 0;
                        return old;
                    }
                    return null;
                case 2:
                    if (this.key2 == null) {
                        Object old2 = this.value2;
                        this.hash2 = 0;
                        this.key2 = null;
                        this.value2 = null;
                        this.size = 1;
                        return old2;
                    }
                    if (this.key1 == null) {
                        Object old3 = this.value1;
                        this.hash1 = this.hash2;
                        this.key1 = this.key2;
                        this.value1 = this.value2;
                        this.hash2 = 0;
                        this.key2 = null;
                        this.value2 = null;
                        this.size = 1;
                        return old3;
                    }
                    return null;
                case 3:
                    if (this.key3 == null) {
                        Object old4 = this.value3;
                        this.hash3 = 0;
                        this.key3 = null;
                        this.value3 = null;
                        this.size = 2;
                        return old4;
                    }
                    if (this.key2 == null) {
                        Object old5 = this.value2;
                        this.hash2 = this.hash3;
                        this.key2 = this.key3;
                        this.value2 = this.value3;
                        this.hash3 = 0;
                        this.key3 = null;
                        this.value3 = null;
                        this.size = 2;
                        return old5;
                    }
                    if (this.key1 == null) {
                        Object old6 = this.value1;
                        this.hash1 = this.hash3;
                        this.key1 = this.key3;
                        this.value1 = this.value3;
                        this.hash3 = 0;
                        this.key3 = null;
                        this.value3 = null;
                        this.size = 2;
                        return old6;
                    }
                    return null;
                default:
                    return null;
            }
        }
        if (this.size > 0) {
            int hashCode = key.hashCode();
            switch (this.size) {
                case 1:
                    if (this.hash1 == hashCode && key.equals(this.key1)) {
                        Object old7 = this.value1;
                        this.hash1 = 0;
                        this.key1 = null;
                        this.value1 = null;
                        this.size = 0;
                        return old7;
                    }
                    return null;
                case 2:
                    if (this.hash2 == hashCode && key.equals(this.key2)) {
                        Object old8 = this.value2;
                        this.hash2 = 0;
                        this.key2 = null;
                        this.value2 = null;
                        this.size = 1;
                        return old8;
                    }
                    if (this.hash1 == hashCode && key.equals(this.key1)) {
                        Object old9 = this.value1;
                        this.hash1 = this.hash2;
                        this.key1 = this.key2;
                        this.value1 = this.value2;
                        this.hash2 = 0;
                        this.key2 = null;
                        this.value2 = null;
                        this.size = 1;
                        return old9;
                    }
                    return null;
                case 3:
                    if (this.hash3 == hashCode && key.equals(this.key3)) {
                        Object old10 = this.value3;
                        this.hash3 = 0;
                        this.key3 = null;
                        this.value3 = null;
                        this.size = 2;
                        return old10;
                    }
                    if (this.hash2 == hashCode && key.equals(this.key2)) {
                        Object old11 = this.value2;
                        this.hash2 = this.hash3;
                        this.key2 = this.key3;
                        this.value2 = this.value3;
                        this.hash3 = 0;
                        this.key3 = null;
                        this.value3 = null;
                        this.size = 2;
                        return old11;
                    }
                    if (this.hash1 == hashCode && key.equals(this.key1)) {
                        Object old12 = this.value1;
                        this.hash1 = this.hash3;
                        this.key1 = this.key3;
                        this.value1 = this.value3;
                        this.hash3 = 0;
                        this.key3 = null;
                        this.value3 = null;
                        this.size = 2;
                        return old12;
                    }
                    return null;
                default:
                    return null;
            }
        }
        return null;
    }

    @Override // java.util.Map
    public void clear() {
        if (this.delegateMap != null) {
            this.delegateMap.clear();
            this.delegateMap = null;
            return;
        }
        this.size = 0;
        this.hash3 = 0;
        this.hash2 = 0;
        this.hash1 = 0;
        this.key3 = null;
        this.key2 = null;
        this.key1 = null;
        this.value3 = null;
        this.value2 = null;
        this.value1 = null;
    }

    @Override // org.apache.commons.collections.IterableMap
    public MapIterator mapIterator() {
        if (this.delegateMap != null) {
            return this.delegateMap.mapIterator();
        }
        if (this.size == 0) {
            return EmptyMapIterator.INSTANCE;
        }
        return new FlatMapIterator(this);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/Flat3Map$FlatMapIterator.class */
    static class FlatMapIterator implements MapIterator, ResettableIterator {
        private final Flat3Map parent;
        private int nextIndex = 0;
        private boolean canRemove = false;

        FlatMapIterator(Flat3Map parent) {
            this.parent = parent;
        }

        @Override // org.apache.commons.collections.MapIterator, java.util.Iterator
        public boolean hasNext() {
            return this.nextIndex < this.parent.size;
        }

        @Override // org.apache.commons.collections.MapIterator, java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No next() entry in the iteration");
            }
            this.canRemove = true;
            this.nextIndex++;
            return getKey();
        }

        @Override // org.apache.commons.collections.MapIterator, java.util.Iterator
        public void remove() {
            if (!this.canRemove) {
                throw new IllegalStateException("remove() can only be called once after next()");
            }
            this.parent.remove(getKey());
            this.nextIndex--;
            this.canRemove = false;
        }

        @Override // org.apache.commons.collections.MapIterator
        public Object getKey() {
            if (this.canRemove) {
                switch (this.nextIndex) {
                    case 1:
                        return this.parent.key1;
                    case 2:
                        return this.parent.key2;
                    case 3:
                        return this.parent.key3;
                    default:
                        throw new IllegalStateException("Invalid map index");
                }
            }
            throw new IllegalStateException("getKey() can only be called after next() and before remove()");
        }

        @Override // org.apache.commons.collections.MapIterator
        public Object getValue() {
            if (this.canRemove) {
                switch (this.nextIndex) {
                    case 1:
                        return this.parent.value1;
                    case 2:
                        return this.parent.value2;
                    case 3:
                        return this.parent.value3;
                    default:
                        throw new IllegalStateException("Invalid map index");
                }
            }
            throw new IllegalStateException("getValue() can only be called after next() and before remove()");
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // org.apache.commons.collections.MapIterator
        public Object setValue(Object value) {
            if (!this.canRemove) {
                throw new IllegalStateException("setValue() can only be called after next() and before remove()");
            }
            Object old = getValue();
            switch (this.nextIndex) {
                case 1:
                    this.parent.value1 = value;
                    break;
                case 2:
                    this.parent.value2 = value;
                    this.parent.value1 = value;
                    break;
                case 3:
                    this.parent.value3 = value;
                    this.parent.value2 = value;
                    this.parent.value1 = value;
                    break;
            }
            return old;
        }

        @Override // org.apache.commons.collections.ResettableIterator
        public void reset() {
            this.nextIndex = 0;
            this.canRemove = false;
        }

        public String toString() {
            if (this.canRemove) {
                return new StringBuffer().append("Iterator[").append(getKey()).append("=").append(getValue()).append("]").toString();
            }
            return "Iterator[]";
        }
    }

    @Override // java.util.Map
    public Set entrySet() {
        if (this.delegateMap != null) {
            return this.delegateMap.entrySet();
        }
        return new EntrySet(this);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/Flat3Map$EntrySet.class */
    static class EntrySet extends AbstractSet {
        private final Flat3Map parent;

        EntrySet(Flat3Map parent) {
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
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            boolean result = this.parent.containsKey(key);
            this.parent.remove(key);
            return result;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            if (this.parent.delegateMap != null) {
                return this.parent.delegateMap.entrySet().iterator();
            }
            if (this.parent.size() == 0) {
                return EmptyIterator.INSTANCE;
            }
            return new EntrySetIterator(this.parent);
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/Flat3Map$EntrySetIterator.class */
    static class EntrySetIterator implements Iterator, Map.Entry {
        private final Flat3Map parent;
        private int nextIndex = 0;
        private boolean canRemove = false;

        EntrySetIterator(Flat3Map parent) {
            this.parent = parent;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.nextIndex < this.parent.size;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No next() entry in the iteration");
            }
            this.canRemove = true;
            this.nextIndex++;
            return this;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.canRemove) {
                throw new IllegalStateException("remove() can only be called once after next()");
            }
            this.parent.remove(getKey());
            this.nextIndex--;
            this.canRemove = false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            if (this.canRemove) {
                switch (this.nextIndex) {
                    case 1:
                        return this.parent.key1;
                    case 2:
                        return this.parent.key2;
                    case 3:
                        return this.parent.key3;
                    default:
                        throw new IllegalStateException("Invalid map index");
                }
            }
            throw new IllegalStateException("getKey() can only be called after next() and before remove()");
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            if (this.canRemove) {
                switch (this.nextIndex) {
                    case 1:
                        return this.parent.value1;
                    case 2:
                        return this.parent.value2;
                    case 3:
                        return this.parent.value3;
                    default:
                        throw new IllegalStateException("Invalid map index");
                }
            }
            throw new IllegalStateException("getValue() can only be called after next() and before remove()");
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object value) {
            if (!this.canRemove) {
                throw new IllegalStateException("setValue() can only be called after next() and before remove()");
            }
            Object old = getValue();
            switch (this.nextIndex) {
                case 1:
                    this.parent.value1 = value;
                    break;
                case 2:
                    this.parent.value2 = value;
                    break;
                case 3:
                    this.parent.value3 = value;
                    break;
            }
            return old;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.canRemove || !(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry other = (Map.Entry) obj;
            Object key = getKey();
            Object value = getValue();
            if (key != null ? key.equals(other.getKey()) : other.getKey() == null) {
                if (value != null ? value.equals(other.getValue()) : other.getValue() == null) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.canRemove) {
                return 0;
            }
            Object key = getKey();
            Object value = getValue();
            return (key == null ? 0 : key.hashCode()) ^ (value == null ? 0 : value.hashCode());
        }

        public String toString() {
            if (this.canRemove) {
                return new StringBuffer().append(getKey()).append("=").append(getValue()).toString();
            }
            return "";
        }
    }

    @Override // java.util.Map
    public Set keySet() {
        if (this.delegateMap != null) {
            return this.delegateMap.keySet();
        }
        return new KeySet(this);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/Flat3Map$KeySet.class */
    static class KeySet extends AbstractSet {
        private final Flat3Map parent;

        KeySet(Flat3Map parent) {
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
            if (this.parent.delegateMap != null) {
                return this.parent.delegateMap.keySet().iterator();
            }
            if (this.parent.size() == 0) {
                return EmptyIterator.INSTANCE;
            }
            return new KeySetIterator(this.parent);
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/Flat3Map$KeySetIterator.class */
    static class KeySetIterator extends EntrySetIterator {
        KeySetIterator(Flat3Map parent) {
            super(parent);
        }

        @Override // org.apache.commons.collections.map.Flat3Map.EntrySetIterator, java.util.Iterator
        public Object next() {
            super.next();
            return getKey();
        }
    }

    @Override // java.util.Map
    public Collection values() {
        if (this.delegateMap != null) {
            return this.delegateMap.values();
        }
        return new Values(this);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/Flat3Map$Values.class */
    static class Values extends AbstractCollection {
        private final Flat3Map parent;

        Values(Flat3Map parent) {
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
            if (this.parent.delegateMap != null) {
                return this.parent.delegateMap.values().iterator();
            }
            if (this.parent.size() == 0) {
                return EmptyIterator.INSTANCE;
            }
            return new ValuesIterator(this.parent);
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/Flat3Map$ValuesIterator.class */
    static class ValuesIterator extends EntrySetIterator {
        ValuesIterator(Flat3Map parent) {
            super(parent);
        }

        @Override // org.apache.commons.collections.map.Flat3Map.EntrySetIterator, java.util.Iterator
        public Object next() {
            super.next();
            return getValue();
        }
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        out.writeInt(size());
        MapIterator it = mapIterator();
        while (it.hasNext()) {
            out.writeObject(it.next());
            out.writeObject(it.getValue());
        }
    }

    private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
        in.defaultReadObject();
        int count = in.readInt();
        if (count > 3) {
            this.delegateMap = createDelegateMap();
        }
        for (int i = count; i > 0; i--) {
            put(in.readObject(), in.readObject());
        }
    }

    public Object clone() {
        try {
            Flat3Map cloned = (Flat3Map) super.clone();
            if (cloned.delegateMap != null) {
                cloned.delegateMap = (HashedMap) cloned.delegateMap.clone();
            }
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new InternalError();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d5  */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r4) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections.map.Flat3Map.equals(java.lang.Object):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int hashCode() {
        /*
            r4 = this;
            r0 = r4
            org.apache.commons.collections.map.AbstractHashedMap r0 = r0.delegateMap
            if (r0 == 0) goto Lf
            r0 = r4
            org.apache.commons.collections.map.AbstractHashedMap r0 = r0.delegateMap
            int r0 = r0.hashCode()
            return r0
        Lf:
            r0 = 0
            r5 = r0
            r0 = r4
            int r0 = r0.size
            switch(r0) {
                case 1: goto L64;
                case 2: goto L4a;
                case 3: goto L30;
                default: goto L7e;
            }
        L30:
            r0 = r5
            r1 = r4
            int r1 = r1.hash3
            r2 = r4
            java.lang.Object r2 = r2.value3
            if (r2 != 0) goto L40
            r2 = 0
            goto L47
        L40:
            r2 = r4
            java.lang.Object r2 = r2.value3
            int r2 = r2.hashCode()
        L47:
            r1 = r1 ^ r2
            int r0 = r0 + r1
            r5 = r0
        L4a:
            r0 = r5
            r1 = r4
            int r1 = r1.hash2
            r2 = r4
            java.lang.Object r2 = r2.value2
            if (r2 != 0) goto L5a
            r2 = 0
            goto L61
        L5a:
            r2 = r4
            java.lang.Object r2 = r2.value2
            int r2 = r2.hashCode()
        L61:
            r1 = r1 ^ r2
            int r0 = r0 + r1
            r5 = r0
        L64:
            r0 = r5
            r1 = r4
            int r1 = r1.hash1
            r2 = r4
            java.lang.Object r2 = r2.value1
            if (r2 != 0) goto L74
            r2 = 0
            goto L7b
        L74:
            r2 = r4
            java.lang.Object r2 = r2.value1
            int r2 = r2.hashCode()
        L7b:
            r1 = r1 ^ r2
            int r0 = r0 + r1
            r5 = r0
        L7e:
            r0 = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections.map.Flat3Map.hashCode():int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections.map.Flat3Map.toString():java.lang.String");
    }
}
