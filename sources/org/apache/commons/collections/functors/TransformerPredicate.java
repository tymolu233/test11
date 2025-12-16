package org.apache.commons.collections.functors;

import java.io.Serializable;
import org.apache.commons.collections.FunctorException;
import org.apache.commons.collections.Predicate;
import org.apache.commons.collections.Transformer;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/TransformerPredicate.class */
public final class TransformerPredicate implements Predicate, Serializable {
    private static final long serialVersionUID = -2407966402920578741L;
    private final Transformer iTransformer;

    public static Predicate getInstance(Transformer transformer) {
        if (transformer == null) {
            throw new IllegalArgumentException("The transformer to call must not be null");
        }
        return new TransformerPredicate(transformer);
    }

    public TransformerPredicate(Transformer transformer) {
        this.iTransformer = transformer;
    }

    @Override // org.apache.commons.collections.Predicate
    public boolean evaluate(Object object) {
        Object result = this.iTransformer.transform(object);
        if (!(result instanceof Boolean)) {
            throw new FunctorException(new StringBuffer().append("Transformer must return an instanceof Boolean, it was a ").append(result == null ? "null object" : result.getClass().getName()).toString());
        }
        return ((Boolean) result).booleanValue();
    }

    public Transformer getTransformer() {
        return this.iTransformer;
    }
}
