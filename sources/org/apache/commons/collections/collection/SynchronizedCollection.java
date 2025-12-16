package org.apache.commons.collections.collection;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/collection/SynchronizedCollection.class */
public class SynchronizedCollection implements Collection, Serializable {
    private static final long serialVersionUID = 2412805092710877986L;
    protected final Collection collection;
    protected final Object lock;

    public static Collection decorate(Collection coll) {
        return new SynchronizedCollection(coll);
    }

    protected SynchronizedCollection(Collection collection) {
        if (collection == null) {
            throw new IllegalArgumentException("Collection must not be null");
        }
        this.collection = collection;
        this.lock = this;
    }

    protected SynchronizedCollection(Collection collection, Object lock) {
        if (collection == null) {
            throw new IllegalArgumentException("Collection must not be null");
        }
        this.collection = collection;
        this.lock = lock;
    }

    @Override // java.util.Collection
    public boolean add(Object object) {
        boolean zAdd;
        synchronized (this.lock) {
            zAdd = this.collection.add(object);
        }
        return zAdd;
    }

    @Override // java.util.Collection
    public boolean addAll(Collection coll) {
        boolean zAddAll;
        synchronized (this.lock) {
            zAddAll = this.collection.addAll(coll);
        }
        return zAddAll;
    }

    @Override // java.util.Collection
    public void clear() {
        synchronized (this.lock) {
            this.collection.clear();
        }
    }

    @Override // java.util.Collection
    public boolean contains(Object object) {
        boolean zContains;
        synchronized (this.lock) {
            zContains = this.collection.contains(object);
        }
        return zContains;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection coll) {
        boolean zContainsAll;
        synchronized (this.lock) {
            zContainsAll = this.collection.containsAll(coll);
        }
        return zContainsAll;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.lock) {
            zIsEmpty = this.collection.isEmpty();
        }
        return zIsEmpty;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.collection.iterator();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        Object[] array;
        synchronized (this.lock) {
            array = this.collection.toArray();
        }
        return array;
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] object) {
        Object[] array;
        synchronized (this.lock) {
            array = this.collection.toArray(object);
        }
        return array;
    }

    @Override // java.util.Collection
    public boolean remove(Object object) {
        boolean zRemove;
        synchronized (this.lock) {
            zRemove = this.collection.remove(object);
        }
        return zRemove;
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection coll) {
        boolean zRemoveAll;
        synchronized (this.lock) {
            zRemoveAll = this.collection.removeAll(coll);
        }
        return zRemoveAll;
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection coll) {
        boolean zRetainAll;
        synchronized (this.lock) {
            zRetainAll = this.collection.retainAll(coll);
        }
        return zRetainAll;
    }

    @Override // java.util.Collection
    public int size() {
        int size;
        synchronized (this.lock) {
            size = this.collection.size();
        }
        return size;
    }

    @Override // java.util.Collection
    public boolean equals(Object object) {
        synchronized (this.lock) {
            if (object == this) {
                return true;
            }
            return this.collection.equals(object);
        }
    }

    @Override // java.util.Collection
    public int hashCode() {
        int iHashCode;
        synchronized (this.lock) {
            iHashCode = this.collection.hashCode();
        }
        return iHashCode;
    }

    public String toString() {
        String string;
        synchronized (this.lock) {
            string = this.collection.toString();
        }
        return string;
    }
}
