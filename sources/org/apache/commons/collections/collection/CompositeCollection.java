package org.apache.commons.collections.collection;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.collections.iterators.EmptyIterator;
import org.apache.commons.collections.iterators.IteratorChain;
import org.apache.commons.collections.list.UnmodifiableList;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/collection/CompositeCollection.class */
public class CompositeCollection implements Collection {
    protected CollectionMutator mutator;
    protected Collection[] all;

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/collection/CompositeCollection$CollectionMutator.class */
    public interface CollectionMutator {
        boolean add(CompositeCollection compositeCollection, Collection[] collectionArr, Object obj);

        boolean addAll(CompositeCollection compositeCollection, Collection[] collectionArr, Collection collection);

        boolean remove(CompositeCollection compositeCollection, Collection[] collectionArr, Object obj);
    }

    public CompositeCollection() {
        this.all = new Collection[0];
    }

    public CompositeCollection(Collection coll) {
        this();
        addComposited(coll);
    }

    public CompositeCollection(Collection[] colls) {
        this();
        addComposited(colls);
    }

    @Override // java.util.Collection
    public int size() {
        int size = 0;
        for (int i = this.all.length - 1; i >= 0; i--) {
            size += this.all[i].size();
        }
        return size;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        for (int i = this.all.length - 1; i >= 0; i--) {
            if (!this.all[i].isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        for (int i = this.all.length - 1; i >= 0; i--) {
            if (this.all[i].contains(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        if (this.all.length == 0) {
            return EmptyIterator.INSTANCE;
        }
        IteratorChain chain = new IteratorChain();
        for (int i = 0; i < this.all.length; i++) {
            chain.addIterator(this.all[i].iterator());
        }
        return chain;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        Object[] result = new Object[size()];
        int i = 0;
        Iterator it = iterator();
        while (it.hasNext()) {
            result[i] = it.next();
            i++;
        }
        return result;
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        Object[] result;
        int size = size();
        if (array.length >= size) {
            result = array;
        } else {
            result = (Object[]) Array.newInstance(array.getClass().getComponentType(), size);
        }
        int offset = 0;
        for (int i = 0; i < this.all.length; i++) {
            Iterator it = this.all[i].iterator();
            while (it.hasNext()) {
                int i2 = offset;
                offset++;
                result[i2] = it.next();
            }
        }
        if (result.length > size) {
            result[size] = null;
        }
        return result;
    }

    @Override // java.util.Collection
    public boolean add(Object obj) {
        if (this.mutator == null) {
            throw new UnsupportedOperationException("add() is not supported on CompositeCollection without a CollectionMutator strategy");
        }
        return this.mutator.add(this, this.all, obj);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        if (this.mutator == null) {
            throw new UnsupportedOperationException("remove() is not supported on CompositeCollection without a CollectionMutator strategy");
        }
        return this.mutator.remove(this, this.all, obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection coll) {
        Iterator it = coll.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean addAll(Collection coll) {
        if (this.mutator == null) {
            throw new UnsupportedOperationException("addAll() is not supported on CompositeCollection without a CollectionMutator strategy");
        }
        return this.mutator.addAll(this, this.all, coll);
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection coll) {
        if (coll.size() == 0) {
            return false;
        }
        boolean changed = false;
        for (int i = this.all.length - 1; i >= 0; i--) {
            changed = this.all[i].removeAll(coll) || changed;
        }
        return changed;
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection coll) {
        boolean changed = false;
        for (int i = this.all.length - 1; i >= 0; i--) {
            changed = this.all[i].retainAll(coll) || changed;
        }
        return changed;
    }

    @Override // java.util.Collection
    public void clear() {
        for (int i = 0; i < this.all.length; i++) {
            this.all[i].clear();
        }
    }

    public void setMutator(CollectionMutator mutator) {
        this.mutator = mutator;
    }

    public void addComposited(Collection[] comps) {
        ArrayList list = new ArrayList(Arrays.asList(this.all));
        list.addAll(Arrays.asList(comps));
        this.all = (Collection[]) list.toArray(new Collection[list.size()]);
    }

    public void addComposited(Collection c) {
        addComposited(new Collection[]{c});
    }

    public void addComposited(Collection c, Collection d) {
        addComposited(new Collection[]{c, d});
    }

    public void removeComposited(Collection coll) {
        ArrayList list = new ArrayList(this.all.length);
        list.addAll(Arrays.asList(this.all));
        list.remove(coll);
        this.all = (Collection[]) list.toArray(new Collection[list.size()]);
    }

    public Collection toCollection() {
        return new ArrayList(this);
    }

    public Collection getCollections() {
        return UnmodifiableList.decorate(Arrays.asList(this.all));
    }
}
