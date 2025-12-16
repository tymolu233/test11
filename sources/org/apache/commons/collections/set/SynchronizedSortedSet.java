package org.apache.commons.collections.set;

import java.util.Comparator;
import java.util.SortedSet;
import org.apache.commons.collections.collection.SynchronizedCollection;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/set/SynchronizedSortedSet.class */
public class SynchronizedSortedSet extends SynchronizedCollection implements SortedSet {
    private static final long serialVersionUID = 2775582861954500111L;

    public static SortedSet decorate(SortedSet set) {
        return new SynchronizedSortedSet(set);
    }

    protected SynchronizedSortedSet(SortedSet set) {
        super(set);
    }

    protected SynchronizedSortedSet(SortedSet set, Object lock) {
        super(set, lock);
    }

    protected SortedSet getSortedSet() {
        return (SortedSet) this.collection;
    }

    @Override // java.util.SortedSet
    public SortedSet subSet(Object fromElement, Object toElement) {
        SynchronizedSortedSet synchronizedSortedSet;
        synchronized (this.lock) {
            SortedSet set = getSortedSet().subSet(fromElement, toElement);
            synchronizedSortedSet = new SynchronizedSortedSet(set, this.lock);
        }
        return synchronizedSortedSet;
    }

    @Override // java.util.SortedSet
    public SortedSet headSet(Object toElement) {
        SynchronizedSortedSet synchronizedSortedSet;
        synchronized (this.lock) {
            SortedSet set = getSortedSet().headSet(toElement);
            synchronizedSortedSet = new SynchronizedSortedSet(set, this.lock);
        }
        return synchronizedSortedSet;
    }

    @Override // java.util.SortedSet
    public SortedSet tailSet(Object fromElement) {
        SynchronizedSortedSet synchronizedSortedSet;
        synchronized (this.lock) {
            SortedSet set = getSortedSet().tailSet(fromElement);
            synchronizedSortedSet = new SynchronizedSortedSet(set, this.lock);
        }
        return synchronizedSortedSet;
    }

    @Override // java.util.SortedSet
    public Object first() {
        Object objFirst;
        synchronized (this.lock) {
            objFirst = getSortedSet().first();
        }
        return objFirst;
    }

    @Override // java.util.SortedSet
    public Object last() {
        Object objLast;
        synchronized (this.lock) {
            objLast = getSortedSet().last();
        }
        return objLast;
    }

    @Override // java.util.SortedSet
    public Comparator comparator() {
        Comparator comparator;
        synchronized (this.lock) {
            comparator = getSortedSet().comparator();
        }
        return comparator;
    }
}
