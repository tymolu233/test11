package org.apache.commons.collections.functors;

import java.io.Serializable;
import org.apache.commons.collections.Predicate;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/IdentityPredicate.class */
public final class IdentityPredicate implements Predicate, Serializable {
    private static final long serialVersionUID = -89901658494523293L;
    private final Object iValue;

    public static Predicate getInstance(Object object) {
        if (object == null) {
            return NullPredicate.INSTANCE;
        }
        return new IdentityPredicate(object);
    }

    public IdentityPredicate(Object object) {
        this.iValue = object;
    }

    @Override // org.apache.commons.collections.Predicate
    public boolean evaluate(Object object) {
        return this.iValue == object;
    }

    public Object getValue() {
        return this.iValue;
    }
}
