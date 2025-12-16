package org.apache.commons.collections.bag;

import java.util.Set;
import org.apache.commons.collections.Bag;
import org.apache.commons.collections.collection.AbstractCollectionDecorator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/bag/AbstractBagDecorator.class */
public abstract class AbstractBagDecorator extends AbstractCollectionDecorator implements Bag {
    protected AbstractBagDecorator() {
    }

    protected AbstractBagDecorator(Bag bag) {
        super(bag);
    }

    protected Bag getBag() {
        return (Bag) getCollection();
    }

    @Override // org.apache.commons.collections.Bag
    public int getCount(Object object) {
        return getBag().getCount(object);
    }

    @Override // org.apache.commons.collections.Bag
    public boolean add(Object object, int count) {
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
}
