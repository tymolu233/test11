package org.apache.commons.collections.bag;

import java.util.Set;
import org.apache.commons.collections.Bag;
import org.apache.commons.collections.Transformer;
import org.apache.commons.collections.collection.TransformedCollection;
import org.apache.commons.collections.set.TransformedSet;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/bag/TransformedBag.class */
public class TransformedBag extends TransformedCollection implements Bag {
    private static final long serialVersionUID = 5421170911299074185L;

    public static Bag decorate(Bag bag, Transformer transformer) {
        return new TransformedBag(bag, transformer);
    }

    protected TransformedBag(Bag bag, Transformer transformer) {
        super(bag, transformer);
    }

    protected Bag getBag() {
        return (Bag) this.collection;
    }

    @Override // org.apache.commons.collections.Bag
    public int getCount(Object object) {
        return getBag().getCount(object);
    }

    @Override // org.apache.commons.collections.Bag
    public boolean remove(Object object, int nCopies) {
        return getBag().remove(object, nCopies);
    }

    @Override // org.apache.commons.collections.Bag
    public boolean add(Object object, int nCopies) {
        return getBag().add(transform(object), nCopies);
    }

    @Override // org.apache.commons.collections.Bag
    public Set uniqueSet() {
        Set set = getBag().uniqueSet();
        return TransformedSet.decorate(set, this.transformer);
    }
}
