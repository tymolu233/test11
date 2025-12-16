package org.apache.commons.collections.functors;

import java.io.Serializable;
import org.apache.commons.collections.Predicate;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/FalsePredicate.class */
public final class FalsePredicate implements Predicate, Serializable {
    private static final long serialVersionUID = 7533784454832764388L;
    public static final Predicate INSTANCE = new FalsePredicate();

    public static Predicate getInstance() {
        return INSTANCE;
    }

    private FalsePredicate() {
    }

    @Override // org.apache.commons.collections.Predicate
    public boolean evaluate(Object object) {
        return false;
    }
}
