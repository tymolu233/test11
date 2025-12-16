package org.apache.commons.collections.collection;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/collection/AbstractCollectionDecorator.class */
public abstract class AbstractCollectionDecorator implements Collection {
    protected Collection collection;

    protected AbstractCollectionDecorator() {
    }

    protected AbstractCollectionDecorator(Collection coll) {
        if (coll == null) {
            throw new IllegalArgumentException("Collection must not be null");
        }
        this.collection = coll;
    }

    protected Collection getCollection() {
        return this.collection;
    }

    @Override // java.util.Collection, org.apache.commons.collections.Bag
    public boolean add(Object object) {
        return this.collection.add(object);
    }

    @Override // java.util.Collection
    public boolean addAll(Collection coll) {
        return this.collection.addAll(coll);
    }

    @Override // java.util.Collection
    public void clear() {
        this.collection.clear();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object object) {
        return this.collection.contains(object);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.collection.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable, org.apache.commons.collections.Bag
    public Iterator iterator() {
        return this.collection.iterator();
    }

    @Override // java.util.Collection, org.apache.commons.collections.Bag
    public boolean remove(Object object) {
        return this.collection.remove(object);
    }

    @Override // java.util.Collection
    public int size() {
        return this.collection.size();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return this.collection.toArray();
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] object) {
        return this.collection.toArray(object);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection coll) {
        return this.collection.containsAll(coll);
    }

    @Override // java.util.Collection, org.apache.commons.collections.Bag
    public boolean removeAll(Collection coll) {
        return this.collection.removeAll(coll);
    }

    @Override // java.util.Collection, org.apache.commons.collections.Bag
    public boolean retainAll(Collection coll) {
        return this.collection.retainAll(coll);
    }

    @Override // java.util.Collection
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        return this.collection.equals(object);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this.collection.hashCode();
    }

    public String toString() {
        return this.collection.toString();
    }
}
