package org.apache.commons.collections.collection;

import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.collections.Predicate;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/collection/PredicatedCollection.class */
public class PredicatedCollection extends AbstractSerializableCollectionDecorator {
    private static final long serialVersionUID = -5259182142076705162L;
    protected final Predicate predicate;

    public static Collection decorate(Collection coll, Predicate predicate) {
        return new PredicatedCollection(coll, predicate);
    }

    protected PredicatedCollection(Collection coll, Predicate predicate) {
        super(coll);
        if (predicate == null) {
            throw new IllegalArgumentException("Predicate must not be null");
        }
        this.predicate = predicate;
        Iterator it = coll.iterator();
        while (it.hasNext()) {
            validate(it.next());
        }
    }

    protected void validate(Object object) {
        if (!this.predicate.evaluate(object)) {
            throw new IllegalArgumentException(new StringBuffer().append("Cannot add Object '").append(object).append("' - Predicate rejected it").toString());
        }
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection, org.apache.commons.collections.Bag
    public boolean add(Object object) {
        validate(object);
        return getCollection().add(object);
    }

    @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean addAll(Collection coll) {
        Iterator it = coll.iterator();
        while (it.hasNext()) {
            validate(it.next());
        }
        return getCollection().addAll(coll);
    }
}
