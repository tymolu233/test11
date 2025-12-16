package org.apache.commons.collections.bag;

import java.util.Set;
import org.apache.commons.collections.Bag;
import org.apache.commons.collections.Predicate;
import org.apache.commons.collections.collection.PredicatedCollection;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/bag/PredicatedBag.class */
public class PredicatedBag extends PredicatedCollection implements Bag {
    private static final long serialVersionUID = -2575833140344736876L;

    public static Bag decorate(Bag bag, Predicate predicate) {
        return new PredicatedBag(bag, predicate);
    }

    protected PredicatedBag(Bag bag, Predicate predicate) {
        super(bag, predicate);
    }

    protected Bag getBag() {
        return (Bag) getCollection();
    }

    @Override // org.apache.commons.collections.Bag
    public boolean add(Object object, int count) {
        validate(object);
        return getBag().add(object, count);
    }

    @Override // org.apache.commons.collections.Bag
    public boolean remove(Object object, int count) {
        return getBag().remove(object, count);
    }

    @Override // org.apache.commons.collections.Bag
    public Set uniqueSet() {
        return getBag().uniqueSet();
    }

    @Override // org.apache.commons.collections.Bag
    public int getCount(Object object) {
        return getBag().getCount(object);
    }
}
