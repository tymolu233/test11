package org.apache.commons.collections;

import java.util.Iterator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/MapIterator.class */
public interface MapIterator extends Iterator {
    @Override // java.util.Iterator
    boolean hasNext();

    @Override // java.util.Iterator
    Object next();

    Object getKey();

    Object getValue();

    @Override // java.util.Iterator
    void remove();

    Object setValue(Object obj);
}
