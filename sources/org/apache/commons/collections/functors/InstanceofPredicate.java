package org.apache.commons.collections.functors;

import java.io.Serializable;
import org.apache.commons.collections.Predicate;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/InstanceofPredicate.class */
public final class InstanceofPredicate implements Predicate, Serializable {
    private static final long serialVersionUID = -6682656911025165584L;
    private final Class iType;

    public static Predicate getInstance(Class type) {
        if (type == null) {
            throw new IllegalArgumentException("The type to check instanceof must not be null");
        }
        return new InstanceofPredicate(type);
    }

    public InstanceofPredicate(Class type) {
        this.iType = type;
    }

    @Override // org.apache.commons.collections.Predicate
    public boolean evaluate(Object object) {
        return this.iType.isInstance(object);
    }

    public Class getType() {
        return this.iType;
    }
}
