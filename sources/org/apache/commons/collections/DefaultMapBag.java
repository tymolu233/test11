package org.apache.commons.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.collections.set.UnmodifiableSet;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/DefaultMapBag.class */
public abstract class DefaultMapBag implements Bag {
    private Map _map = null;
    private int _total = 0;
    private int _mods = 0;

    public DefaultMapBag() {
    }

    protected DefaultMapBag(Map map) {
        setMap(map);
    }

    @Override // org.apache.commons.collections.Bag, java.util.Collection
    public boolean add(Object object) {
        return add(object, 1);
    }

    @Override // org.apache.commons.collections.Bag
    public boolean add(Object object, int nCopies) {
        this._mods++;
        if (nCopies > 0) {
            int count = nCopies + getCount(object);
            this._map.put(object, new Integer(count));
            this._total += nCopies;
            return count == nCopies;
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean addAll(Collection coll) {
        boolean changed = false;
        Iterator i = coll.iterator();
        while (i.hasNext()) {
            boolean added = add(i.next());
            changed = changed || added;
        }
        return changed;
    }

    @Override // java.util.Collection
    public void clear() {
        this._mods++;
        this._map.clear();
        this._total = 0;
    }

    @Override // java.util.Collection
    public boolean contains(Object object) {
        return this._map.containsKey(object);
    }

    @Override // org.apache.commons.collections.Bag, java.util.Collection
    public boolean containsAll(Collection coll) {
        return containsAll((Bag) new HashBag(coll));
    }

    public boolean containsAll(Bag other) {
        boolean result = true;
        for (Object current : other.uniqueSet()) {
            boolean contains = getCount(current) >= other.getCount(current);
            result = result && contains;
        }
        return result;
    }

    @Override // java.util.Collection
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Bag)) {
            return false;
        }
        Bag other = (Bag) object;
        if (other.size() != size()) {
            return false;
        }
        for (Object element : this._map.keySet()) {
            if (other.getCount(element) != getCount(element)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this._map.hashCode();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this._map.isEmpty();
    }

    @Override // org.apache.commons.collections.Bag, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new BagIterator(this, extractList().iterator());
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/DefaultMapBag$BagIterator.class */
    static class BagIterator implements Iterator {
        private DefaultMapBag _parent;
        private Iterator _support;
        private Object _current;
        private int _mods;

        public BagIterator(DefaultMapBag parent, Iterator support) {
            this._parent = null;
            this._support = null;
            this._current = null;
            this._mods = 0;
            this._parent = parent;
            this._support = support;
            this._current = null;
            this._mods = parent.modCount();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this._support.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this._parent.modCount() != this._mods) {
                throw new ConcurrentModificationException();
            }
            this._current = this._support.next();
            return this._current;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this._parent.modCount() != this._mods) {
                throw new ConcurrentModificationException();
            }
            this._support.remove();
            this._parent.remove(this._current, 1);
            this._mods++;
        }
    }

    @Override // org.apache.commons.collections.Bag, java.util.Collection
    public boolean remove(Object object) {
        return remove(object, getCount(object));
    }

    @Override // org.apache.commons.collections.Bag
    public boolean remove(Object object, int nCopies) {
        boolean result;
        this._mods++;
        int count = getCount(object);
        if (nCopies <= 0) {
            result = false;
        } else if (count > nCopies) {
            this._map.put(object, new Integer(count - nCopies));
            result = true;
            this._total -= nCopies;
        } else {
            result = this._map.remove(object) != null;
            this._total -= count;
        }
        return result;
    }

    @Override // org.apache.commons.collections.Bag, java.util.Collection
    public boolean removeAll(Collection coll) {
        boolean result = false;
        if (coll != null) {
            Iterator i = coll.iterator();
            while (i.hasNext()) {
                boolean changed = remove(i.next(), 1);
                result = result || changed;
            }
        }
        return result;
    }

    @Override // org.apache.commons.collections.Bag, java.util.Collection
    public boolean retainAll(Collection coll) {
        return retainAll((Bag) new HashBag(coll));
    }

    public boolean retainAll(Bag other) {
        boolean result = false;
        Bag excess = new HashBag();
        for (Object current : uniqueSet()) {
            int myCount = getCount(current);
            int otherCount = other.getCount(current);
            if (1 <= otherCount && otherCount <= myCount) {
                excess.add(current, myCount - otherCount);
            } else {
                excess.add(current, myCount);
            }
        }
        if (!excess.isEmpty()) {
            result = removeAll(excess);
        }
        return result;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return extractList().toArray();
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        return extractList().toArray(array);
    }

    @Override // org.apache.commons.collections.Bag
    public int getCount(Object object) {
        int result = 0;
        Integer count = MapUtils.getInteger(this._map, object);
        if (count != null) {
            result = count.intValue();
        }
        return result;
    }

    @Override // org.apache.commons.collections.Bag
    public Set uniqueSet() {
        return UnmodifiableSet.decorate(this._map.keySet());
    }

    @Override // org.apache.commons.collections.Bag, java.util.Collection
    public int size() {
        return this._total;
    }

    protected int calcTotalSize() {
        this._total = extractList().size();
        return this._total;
    }

    protected void setMap(Map map) {
        if (map == null || !map.isEmpty()) {
            throw new IllegalArgumentException("The map must be non-null and empty");
        }
        this._map = map;
    }

    protected Map getMap() {
        return this._map;
    }

    private List extractList() {
        List result = new ArrayList();
        for (Object current : uniqueSet()) {
            for (int index = getCount(current); index > 0; index--) {
                result.add(current);
            }
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int modCount() {
        return this._mods;
    }

    public String toString() {
        StringBuffer buf = new StringBuffer();
        buf.append("[");
        Iterator i = uniqueSet().iterator();
        while (i.hasNext()) {
            Object current = i.next();
            int count = getCount(current);
            buf.append(count);
            buf.append(":");
            buf.append(current);
            if (i.hasNext()) {
                buf.append(",");
            }
        }
        buf.append("]");
        return buf.toString();
    }
}
