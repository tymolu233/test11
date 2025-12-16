package org.apache.commons.collections.bag;

import java.util.Comparator;
import org.apache.commons.collections.Bag;
import org.apache.commons.collections.SortedBag;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/bag/SynchronizedSortedBag.class */
public class SynchronizedSortedBag extends SynchronizedBag implements SortedBag {
    private static final long serialVersionUID = 722374056718497858L;

    public static SortedBag decorate(SortedBag bag) {
        return new SynchronizedSortedBag(bag);
    }

    protected SynchronizedSortedBag(SortedBag bag) {
        super(bag);
    }

    protected SynchronizedSortedBag(Bag bag, Object lock) {
        super(bag, lock);
    }

    protected SortedBag getSortedBag() {
        return (SortedBag) this.collection;
    }

    @Override // org.apache.commons.collections.SortedBag
    public synchronized Object first() {
        Object objFirst;
        synchronized (this.lock) {
            objFirst = getSortedBag().first();
        }
        return objFirst;
    }

    @Override // org.apache.commons.collections.SortedBag
    public synchronized Object last() {
        Object objLast;
        synchronized (this.lock) {
            objLast = getSortedBag().last();
        }
        return objLast;
    }

    @Override // org.apache.commons.collections.SortedBag
    public synchronized Comparator comparator() {
        Comparator comparator;
        synchronized (this.lock) {
            comparator = getSortedBag().comparator();
        }
        return comparator;
    }
}
