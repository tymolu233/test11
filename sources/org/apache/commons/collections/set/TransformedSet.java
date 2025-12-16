package org.apache.commons.collections.set;

import java.util.Set;
import org.apache.commons.collections.Transformer;
import org.apache.commons.collections.collection.TransformedCollection;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/set/TransformedSet.class */
public class TransformedSet extends TransformedCollection implements Set {
    private static final long serialVersionUID = 306127383500410386L;

    public static Set decorate(Set set, Transformer transformer) {
        return new TransformedSet(set, transformer);
    }

    protected TransformedSet(Set set, Transformer transformer) {
        super(set, transformer);
    }
}
