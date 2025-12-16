package org.apache.commons.collections.functors;

import java.io.Serializable;
import org.apache.commons.collections.Predicate;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/TruePredicate.class */
public final class TruePredicate implements Predicate, Serializable {
    private static final long serialVersionUID = 3374767158756189740L;
    public static final Predicate INSTANCE = new TruePredicate();

    public static Predicate getInstance() {
        return INSTANCE;
    }

    private TruePredicate() {
    }

    @Override // org.apache.commons.collections.Predicate
    public boolean evaluate(Object object) {
        return true;
    }
}
