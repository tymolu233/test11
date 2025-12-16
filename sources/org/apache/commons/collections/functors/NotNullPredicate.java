package org.apache.commons.collections.functors;

import java.io.Serializable;
import org.apache.commons.collections.Predicate;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/NotNullPredicate.class */
public final class NotNullPredicate implements Predicate, Serializable {
    private static final long serialVersionUID = 7533784454832764388L;
    public static final Predicate INSTANCE = new NotNullPredicate();

    public static Predicate getInstance() {
        return INSTANCE;
    }

    private NotNullPredicate() {
    }

    @Override // org.apache.commons.collections.Predicate
    public boolean evaluate(Object object) {
        return object != null;
    }
}
