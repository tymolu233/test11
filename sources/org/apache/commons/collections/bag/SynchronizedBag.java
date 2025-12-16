package org.apache.commons.collections.bag;

import java.util.Set;
import org.apache.commons.collections.Bag;
import org.apache.commons.collections.collection.SynchronizedCollection;
import org.apache.commons.collections.set.SynchronizedSet;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/bag/SynchronizedBag.class */
public class SynchronizedBag extends SynchronizedCollection implements Bag {
    private static final long serialVersionUID = 8084674570753837109L;

    public static Bag decorate(Bag bag) {
        return new SynchronizedBag(bag);
    }

    protected SynchronizedBag(Bag bag) {
        super(bag);
    }

    protected SynchronizedBag(Bag bag, Object lock) {
        super(bag, lock);
    }

    protected Bag getBag() {
        return (Bag) this.collection;
    }

    @Override // org.apache.commons.collections.Bag
    public boolean add(Object object, int count) {
        boolean zAdd;
        synchronized (this.lock) {
            zAdd = getBag().add(object, count);
        }
        return zAdd;
    }

    @Override // org.apache.commons.collections.Bag
    public boolean remove(Object object, int count) {
        boolean zRemove;
        synchronized (this.lock) {
            zRemove = getBag().remove(object, count);
        }
        return zRemove;
    }

    @Override // org.apache.commons.collections.Bag
    public Set uniqueSet() {
        SynchronizedBagSet synchronizedBagSet;
        synchronized (this.lock) {
            Set set = getBag().uniqueSet();
            synchronizedBagSet = new SynchronizedBagSet(this, set, this.lock);
        }
        return synchronizedBagSet;
    }

    @Override // org.apache.commons.collections.Bag
    public int getCount(Object object) {
        int count;
        synchronized (this.lock) {
            count = getBag().getCount(object);
        }
        return count;
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/bag/SynchronizedBag$SynchronizedBagSet.class */
    class SynchronizedBagSet extends SynchronizedSet {
        private final SynchronizedBag this$0;

        SynchronizedBagSet(SynchronizedBag synchronizedBag, Set set, Object lock) {
            super(set, lock);
            this.this$0 = synchronizedBag;
        }
    }
}
