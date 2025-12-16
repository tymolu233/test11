package org.apache.commons.collections.map;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.apache.commons.collections.IterableMap;
import org.apache.commons.collections.MapIterator;
import org.apache.commons.collections.keyvalue.MultiKey;
import org.apache.commons.collections.map.AbstractHashedMap;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/MultiKeyMap.class */
public class MultiKeyMap implements IterableMap, Serializable {
    private static final long serialVersionUID = -1788199231038721040L;
    protected final AbstractHashedMap map;

    public static MultiKeyMap decorate(AbstractHashedMap map) {
        if (map == null) {
            throw new IllegalArgumentException("Map must not be null");
        }
        if (map.size() > 0) {
            throw new IllegalArgumentException("Map must be empty");
        }
        return new MultiKeyMap(map);
    }

    public MultiKeyMap() {
        this.map = new HashedMap();
    }

    protected MultiKeyMap(AbstractHashedMap map) {
        this.map = map;
    }

    public Object get(Object key1, Object key2) {
        int hashCode = hash(key1, key2);
        AbstractHashedMap.HashEntry hashEntry = this.map.data[this.map.hashIndex(hashCode, this.map.data.length)];
        while (true) {
            AbstractHashedMap.HashEntry entry = hashEntry;
            if (entry != null) {
                if (entry.hashCode == hashCode && isEqualKey(entry, key1, key2)) {
                    return entry.getValue();
                }
                hashEntry = entry.next;
            } else {
                return null;
            }
        }
    }

    public boolean containsKey(Object key1, Object key2) {
        int hashCode = hash(key1, key2);
        AbstractHashedMap.HashEntry hashEntry = this.map.data[this.map.hashIndex(hashCode, this.map.data.length)];
        while (true) {
            AbstractHashedMap.HashEntry entry = hashEntry;
            if (entry != null) {
                if (entry.hashCode == hashCode && isEqualKey(entry, key1, key2)) {
                    return true;
                }
                hashEntry = entry.next;
            } else {
                return false;
            }
        }
    }

    public Object put(Object key1, Object key2, Object value) {
        int hashCode = hash(key1, key2);
        int index = this.map.hashIndex(hashCode, this.map.data.length);
        AbstractHashedMap.HashEntry hashEntry = this.map.data[index];
        while (true) {
            AbstractHashedMap.HashEntry entry = hashEntry;
            if (entry != null) {
                if (entry.hashCode == hashCode && isEqualKey(entry, key1, key2)) {
                    Object oldValue = entry.getValue();
                    this.map.updateEntry(entry, value);
                    return oldValue;
                }
                hashEntry = entry.next;
            } else {
                this.map.addMapping(index, hashCode, new MultiKey(key1, key2), value);
                return null;
            }
        }
    }

    @Override // java.util.Map
    public Object remove(Object key1, Object key2) {
        int hashCode = hash(key1, key2);
        int index = this.map.hashIndex(hashCode, this.map.data.length);
        AbstractHashedMap.HashEntry previous = null;
        for (AbstractHashedMap.HashEntry entry = this.map.data[index]; entry != null; entry = entry.next) {
            if (entry.hashCode == hashCode && isEqualKey(entry, key1, key2)) {
                Object oldValue = entry.getValue();
                this.map.removeMapping(entry, index, previous);
                return oldValue;
            }
            previous = entry;
        }
        return null;
    }

    protected int hash(Object key1, Object key2) {
        int h = 0;
        if (key1 != null) {
            h = 0 ^ key1.hashCode();
        }
        if (key2 != null) {
            h ^= key2.hashCode();
        }
        int h2 = h + ((h << 9) ^ (-1));
        int h3 = h2 ^ (h2 >>> 14);
        int h4 = h3 + (h3 << 4);
        return h4 ^ (h4 >>> 10);
    }

    protected boolean isEqualKey(AbstractHashedMap.HashEntry entry, Object key1, Object key2) {
        MultiKey multi = (MultiKey) entry.getKey();
        return multi.size() == 2 && (key1 != null ? key1.equals(multi.getKey(0)) : multi.getKey(0) == null) && (key2 != null ? key2.equals(multi.getKey(1)) : multi.getKey(1) == null);
    }

    public Object get(Object key1, Object key2, Object key3) {
        int hashCode = hash(key1, key2, key3);
        AbstractHashedMap.HashEntry hashEntry = this.map.data[this.map.hashIndex(hashCode, this.map.data.length)];
        while (true) {
            AbstractHashedMap.HashEntry entry = hashEntry;
            if (entry != null) {
                if (entry.hashCode == hashCode && isEqualKey(entry, key1, key2, key3)) {
                    return entry.getValue();
                }
                hashEntry = entry.next;
            } else {
                return null;
            }
        }
    }

    public boolean containsKey(Object key1, Object key2, Object key3) {
        int hashCode = hash(key1, key2, key3);
        AbstractHashedMap.HashEntry hashEntry = this.map.data[this.map.hashIndex(hashCode, this.map.data.length)];
        while (true) {
            AbstractHashedMap.HashEntry entry = hashEntry;
            if (entry != null) {
                if (entry.hashCode == hashCode && isEqualKey(entry, key1, key2, key3)) {
                    return true;
                }
                hashEntry = entry.next;
            } else {
                return false;
            }
        }
    }

    public Object put(Object key1, Object key2, Object key3, Object value) {
        int hashCode = hash(key1, key2, key3);
        int index = this.map.hashIndex(hashCode, this.map.data.length);
        AbstractHashedMap.HashEntry hashEntry = this.map.data[index];
        while (true) {
            AbstractHashedMap.HashEntry entry = hashEntry;
            if (entry != null) {
                if (entry.hashCode == hashCode && isEqualKey(entry, key1, key2, key3)) {
                    Object oldValue = entry.getValue();
                    this.map.updateEntry(entry, value);
                    return oldValue;
                }
                hashEntry = entry.next;
            } else {
                this.map.addMapping(index, hashCode, new MultiKey(key1, key2, key3), value);
                return null;
            }
        }
    }

    public Object remove(Object key1, Object key2, Object key3) {
        int hashCode = hash(key1, key2, key3);
        int index = this.map.hashIndex(hashCode, this.map.data.length);
        AbstractHashedMap.HashEntry previous = null;
        for (AbstractHashedMap.HashEntry entry = this.map.data[index]; entry != null; entry = entry.next) {
            if (entry.hashCode == hashCode && isEqualKey(entry, key1, key2, key3)) {
                Object oldValue = entry.getValue();
                this.map.removeMapping(entry, index, previous);
                return oldValue;
            }
            previous = entry;
        }
        return null;
    }

    protected int hash(Object key1, Object key2, Object key3) {
        int h = 0;
        if (key1 != null) {
            h = 0 ^ key1.hashCode();
        }
        if (key2 != null) {
            h ^= key2.hashCode();
        }
        if (key3 != null) {
            h ^= key3.hashCode();
        }
        int h2 = h + ((h << 9) ^ (-1));
        int h3 = h2 ^ (h2 >>> 14);
        int h4 = h3 + (h3 << 4);
        return h4 ^ (h4 >>> 10);
    }

    protected boolean isEqualKey(AbstractHashedMap.HashEntry entry, Object key1, Object key2, Object key3) {
        MultiKey multi = (MultiKey) entry.getKey();
        return multi.size() == 3 && (key1 != null ? key1.equals(multi.getKey(0)) : multi.getKey(0) == null) && (key2 != null ? key2.equals(multi.getKey(1)) : multi.getKey(1) == null) && (key3 != null ? key3.equals(multi.getKey(2)) : multi.getKey(2) == null);
    }

    public Object get(Object key1, Object key2, Object key3, Object key4) {
        int hashCode = hash(key1, key2, key3, key4);
        AbstractHashedMap.HashEntry hashEntry = this.map.data[this.map.hashIndex(hashCode, this.map.data.length)];
        while (true) {
            AbstractHashedMap.HashEntry entry = hashEntry;
            if (entry != null) {
                if (entry.hashCode == hashCode && isEqualKey(entry, key1, key2, key3, key4)) {
                    return entry.getValue();
                }
                hashEntry = entry.next;
            } else {
                return null;
            }
        }
    }

    public boolean containsKey(Object key1, Object key2, Object key3, Object key4) {
        int hashCode = hash(key1, key2, key3, key4);
        AbstractHashedMap.HashEntry hashEntry = this.map.data[this.map.hashIndex(hashCode, this.map.data.length)];
        while (true) {
            AbstractHashedMap.HashEntry entry = hashEntry;
            if (entry != null) {
                if (entry.hashCode == hashCode && isEqualKey(entry, key1, key2, key3, key4)) {
                    return true;
                }
                hashEntry = entry.next;
            } else {
                return false;
            }
        }
    }

    public Object put(Object key1, Object key2, Object key3, Object key4, Object value) {
        int hashCode = hash(key1, key2, key3, key4);
        int index = this.map.hashIndex(hashCode, this.map.data.length);
        AbstractHashedMap.HashEntry hashEntry = this.map.data[index];
        while (true) {
            AbstractHashedMap.HashEntry entry = hashEntry;
            if (entry != null) {
                if (entry.hashCode == hashCode && isEqualKey(entry, key1, key2, key3, key4)) {
                    Object oldValue = entry.getValue();
                    this.map.updateEntry(entry, value);
                    return oldValue;
                }
                hashEntry = entry.next;
            } else {
                this.map.addMapping(index, hashCode, new MultiKey(key1, key2, key3, key4), value);
                return null;
            }
        }
    }

    public Object remove(Object key1, Object key2, Object key3, Object key4) {
        int hashCode = hash(key1, key2, key3, key4);
        int index = this.map.hashIndex(hashCode, this.map.data.length);
        AbstractHashedMap.HashEntry previous = null;
        for (AbstractHashedMap.HashEntry entry = this.map.data[index]; entry != null; entry = entry.next) {
            if (entry.hashCode == hashCode && isEqualKey(entry, key1, key2, key3, key4)) {
                Object oldValue = entry.getValue();
                this.map.removeMapping(entry, index, previous);
                return oldValue;
            }
            previous = entry;
        }
        return null;
    }

    protected int hash(Object key1, Object key2, Object key3, Object key4) {
        int h = 0;
        if (key1 != null) {
            h = 0 ^ key1.hashCode();
        }
        if (key2 != null) {
            h ^= key2.hashCode();
        }
        if (key3 != null) {
            h ^= key3.hashCode();
        }
        if (key4 != null) {
            h ^= key4.hashCode();
        }
        int h2 = h + ((h << 9) ^ (-1));
        int h3 = h2 ^ (h2 >>> 14);
        int h4 = h3 + (h3 << 4);
        return h4 ^ (h4 >>> 10);
    }

    protected boolean isEqualKey(AbstractHashedMap.HashEntry entry, Object key1, Object key2, Object key3, Object key4) {
        MultiKey multi = (MultiKey) entry.getKey();
        return multi.size() == 4 && (key1 != null ? key1.equals(multi.getKey(0)) : multi.getKey(0) == null) && (key2 != null ? key2.equals(multi.getKey(1)) : multi.getKey(1) == null) && (key3 != null ? key3.equals(multi.getKey(2)) : multi.getKey(2) == null) && (key4 != null ? key4.equals(multi.getKey(3)) : multi.getKey(3) == null);
    }

    public Object get(Object key1, Object key2, Object key3, Object key4, Object key5) {
        int hashCode = hash(key1, key2, key3, key4, key5);
        AbstractHashedMap.HashEntry hashEntry = this.map.data[this.map.hashIndex(hashCode, this.map.data.length)];
        while (true) {
            AbstractHashedMap.HashEntry entry = hashEntry;
            if (entry != null) {
                if (entry.hashCode == hashCode && isEqualKey(entry, key1, key2, key3, key4, key5)) {
                    return entry.getValue();
                }
                hashEntry = entry.next;
            } else {
                return null;
            }
        }
    }

    public boolean containsKey(Object key1, Object key2, Object key3, Object key4, Object key5) {
        int hashCode = hash(key1, key2, key3, key4, key5);
        AbstractHashedMap.HashEntry hashEntry = this.map.data[this.map.hashIndex(hashCode, this.map.data.length)];
        while (true) {
            AbstractHashedMap.HashEntry entry = hashEntry;
            if (entry != null) {
                if (entry.hashCode == hashCode && isEqualKey(entry, key1, key2, key3, key4, key5)) {
                    return true;
                }
                hashEntry = entry.next;
            } else {
                return false;
            }
        }
    }

    public Object put(Object key1, Object key2, Object key3, Object key4, Object key5, Object value) {
        int hashCode = hash(key1, key2, key3, key4, key5);
        int index = this.map.hashIndex(hashCode, this.map.data.length);
        AbstractHashedMap.HashEntry hashEntry = this.map.data[index];
        while (true) {
            AbstractHashedMap.HashEntry entry = hashEntry;
            if (entry != null) {
                if (entry.hashCode == hashCode && isEqualKey(entry, key1, key2, key3, key4, key5)) {
                    Object oldValue = entry.getValue();
                    this.map.updateEntry(entry, value);
                    return oldValue;
                }
                hashEntry = entry.next;
            } else {
                this.map.addMapping(index, hashCode, new MultiKey(key1, key2, key3, key4, key5), value);
                return null;
            }
        }
    }

    public Object remove(Object key1, Object key2, Object key3, Object key4, Object key5) {
        int hashCode = hash(key1, key2, key3, key4, key5);
        int index = this.map.hashIndex(hashCode, this.map.data.length);
        AbstractHashedMap.HashEntry previous = null;
        for (AbstractHashedMap.HashEntry entry = this.map.data[index]; entry != null; entry = entry.next) {
            if (entry.hashCode == hashCode && isEqualKey(entry, key1, key2, key3, key4, key5)) {
                Object oldValue = entry.getValue();
                this.map.removeMapping(entry, index, previous);
                return oldValue;
            }
            previous = entry;
        }
        return null;
    }

    protected int hash(Object key1, Object key2, Object key3, Object key4, Object key5) {
        int h = 0;
        if (key1 != null) {
            h = 0 ^ key1.hashCode();
        }
        if (key2 != null) {
            h ^= key2.hashCode();
        }
        if (key3 != null) {
            h ^= key3.hashCode();
        }
        if (key4 != null) {
            h ^= key4.hashCode();
        }
        if (key5 != null) {
            h ^= key5.hashCode();
        }
        int h2 = h + ((h << 9) ^ (-1));
        int h3 = h2 ^ (h2 >>> 14);
        int h4 = h3 + (h3 << 4);
        return h4 ^ (h4 >>> 10);
    }

    protected boolean isEqualKey(AbstractHashedMap.HashEntry entry, Object key1, Object key2, Object key3, Object key4, Object key5) {
        MultiKey multi = (MultiKey) entry.getKey();
        return multi.size() == 5 && (key1 != null ? key1.equals(multi.getKey(0)) : multi.getKey(0) == null) && (key2 != null ? key2.equals(multi.getKey(1)) : multi.getKey(1) == null) && (key3 != null ? key3.equals(multi.getKey(2)) : multi.getKey(2) == null) && (key4 != null ? key4.equals(multi.getKey(3)) : multi.getKey(3) == null) && (key5 != null ? key5.equals(multi.getKey(4)) : multi.getKey(4) == null);
    }

    public boolean removeAll(Object key1) {
        boolean modified = false;
        MapIterator it = mapIterator();
        while (it.hasNext()) {
            MultiKey multi = (MultiKey) it.next();
            if (multi.size() >= 1) {
                if (key1 == null) {
                    if (multi.getKey(0) == null) {
                        it.remove();
                        modified = true;
                    }
                } else if (key1.equals(multi.getKey(0))) {
                    it.remove();
                    modified = true;
                }
            }
        }
        return modified;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0048 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean removeAll(java.lang.Object r5, java.lang.Object r6) {
        /*
            r4 = this;
            r0 = 0
            r7 = r0
            r0 = r4
            org.apache.commons.collections.MapIterator r0 = r0.mapIterator()
            r8 = r0
        L8:
            r0 = r8
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L6d
            r0 = r8
            java.lang.Object r0 = r0.next()
            org.apache.commons.collections.keyvalue.MultiKey r0 = (org.apache.commons.collections.keyvalue.MultiKey) r0
            r9 = r0
            r0 = r9
            int r0 = r0.size()
            r1 = 2
            if (r0 < r1) goto L6a
            r0 = r5
            if (r0 != 0) goto L37
            r0 = r9
            r1 = 0
            java.lang.Object r0 = r0.getKey(r1)
            if (r0 != 0) goto L6a
            goto L44
        L37:
            r0 = r5
            r1 = r9
            r2 = 0
            java.lang.Object r1 = r1.getKey(r2)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L6a
        L44:
            r0 = r6
            if (r0 != 0) goto L54
            r0 = r9
            r1 = 1
            java.lang.Object r0 = r0.getKey(r1)
            if (r0 != 0) goto L6a
            goto L61
        L54:
            r0 = r6
            r1 = r9
            r2 = 1
            java.lang.Object r1 = r1.getKey(r2)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L6a
        L61:
            r0 = r8
            r0.remove()
            r0 = 1
            r7 = r0
        L6a:
            goto L8
        L6d:
            r0 = r7
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections.map.MultiKeyMap.removeAll(java.lang.Object, java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0049 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean removeAll(java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            r4 = this;
            r0 = 0
            r8 = r0
            r0 = r4
            org.apache.commons.collections.MapIterator r0 = r0.mapIterator()
            r9 = r0
        L9:
            r0 = r9
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L8c
            r0 = r9
            java.lang.Object r0 = r0.next()
            org.apache.commons.collections.keyvalue.MultiKey r0 = (org.apache.commons.collections.keyvalue.MultiKey) r0
            r10 = r0
            r0 = r10
            int r0 = r0.size()
            r1 = 3
            if (r0 < r1) goto L89
            r0 = r5
            if (r0 != 0) goto L38
            r0 = r10
            r1 = 0
            java.lang.Object r0 = r0.getKey(r1)
            if (r0 != 0) goto L89
            goto L45
        L38:
            r0 = r5
            r1 = r10
            r2 = 0
            java.lang.Object r1 = r1.getKey(r2)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L89
        L45:
            r0 = r6
            if (r0 != 0) goto L55
            r0 = r10
            r1 = 1
            java.lang.Object r0 = r0.getKey(r1)
            if (r0 != 0) goto L89
            goto L62
        L55:
            r0 = r6
            r1 = r10
            r2 = 1
            java.lang.Object r1 = r1.getKey(r2)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L89
        L62:
            r0 = r7
            if (r0 != 0) goto L72
            r0 = r10
            r1 = 2
            java.lang.Object r0 = r0.getKey(r1)
            if (r0 != 0) goto L89
            goto L7f
        L72:
            r0 = r7
            r1 = r10
            r2 = 2
            java.lang.Object r1 = r1.getKey(r2)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L89
        L7f:
            r0 = r9
            r0.remove()
            r0 = 1
            r8 = r0
        L89:
            goto L9
        L8c:
            r0 = r8
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections.map.MultiKeyMap.removeAll(java.lang.Object, java.lang.Object, java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0049 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean removeAll(java.lang.Object r5, java.lang.Object r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            r4 = this;
            r0 = 0
            r9 = r0
            r0 = r4
            org.apache.commons.collections.MapIterator r0 = r0.mapIterator()
            r10 = r0
        L9:
            r0 = r10
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto Lab
            r0 = r10
            java.lang.Object r0 = r0.next()
            org.apache.commons.collections.keyvalue.MultiKey r0 = (org.apache.commons.collections.keyvalue.MultiKey) r0
            r11 = r0
            r0 = r11
            int r0 = r0.size()
            r1 = 4
            if (r0 < r1) goto La8
            r0 = r5
            if (r0 != 0) goto L38
            r0 = r11
            r1 = 0
            java.lang.Object r0 = r0.getKey(r1)
            if (r0 != 0) goto La8
            goto L45
        L38:
            r0 = r5
            r1 = r11
            r2 = 0
            java.lang.Object r1 = r1.getKey(r2)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La8
        L45:
            r0 = r6
            if (r0 != 0) goto L55
            r0 = r11
            r1 = 1
            java.lang.Object r0 = r0.getKey(r1)
            if (r0 != 0) goto La8
            goto L62
        L55:
            r0 = r6
            r1 = r11
            r2 = 1
            java.lang.Object r1 = r1.getKey(r2)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La8
        L62:
            r0 = r7
            if (r0 != 0) goto L72
            r0 = r11
            r1 = 2
            java.lang.Object r0 = r0.getKey(r1)
            if (r0 != 0) goto La8
            goto L7f
        L72:
            r0 = r7
            r1 = r11
            r2 = 2
            java.lang.Object r1 = r1.getKey(r2)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La8
        L7f:
            r0 = r8
            if (r0 != 0) goto L90
            r0 = r11
            r1 = 3
            java.lang.Object r0 = r0.getKey(r1)
            if (r0 != 0) goto La8
            goto L9e
        L90:
            r0 = r8
            r1 = r11
            r2 = 3
            java.lang.Object r1 = r1.getKey(r2)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La8
        L9e:
            r0 = r10
            r0.remove()
            r0 = 1
            r9 = r0
        La8:
            goto L9
        Lab:
            r0 = r9
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections.map.MultiKeyMap.removeAll(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):boolean");
    }

    protected void checkKey(Object key) {
        if (key == null) {
            throw new NullPointerException("Key must not be null");
        }
        if (!(key instanceof MultiKey)) {
            throw new ClassCastException("Key must be a MultiKey");
        }
    }

    public Object clone() {
        return new MultiKeyMap((AbstractHashedMap) this.map.clone());
    }

    @Override // java.util.Map
    public Object put(Object key, Object value) {
        checkKey(key);
        return this.map.put(key, value);
    }

    @Override // java.util.Map
    public void putAll(Map mapToCopy) {
        for (Object key : mapToCopy.keySet()) {
            checkKey(key);
        }
        this.map.putAll(mapToCopy);
    }

    @Override // org.apache.commons.collections.IterableMap
    public MapIterator mapIterator() {
        return this.map.mapIterator();
    }

    @Override // java.util.Map
    public int size() {
        return this.map.size();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return this.map.containsKey(key);
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return this.map.containsValue(value);
    }

    @Override // java.util.Map
    public Object get(Object key) {
        return this.map.get(key);
    }

    @Override // java.util.Map
    public Object remove(Object key) {
        return this.map.remove(key);
    }

    @Override // java.util.Map
    public void clear() {
        this.map.clear();
    }

    @Override // java.util.Map
    public Set keySet() {
        return this.map.keySet();
    }

    @Override // java.util.Map
    public Collection values() {
        return this.map.values();
    }

    @Override // java.util.Map
    public Set entrySet() {
        return this.map.entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return this.map.equals(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.map.hashCode();
    }

    public String toString() {
        return this.map.toString();
    }
}
