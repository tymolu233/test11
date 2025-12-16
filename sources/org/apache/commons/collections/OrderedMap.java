package org.apache.commons.collections;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/OrderedMap.class */
public interface OrderedMap extends IterableMap {
    OrderedMapIterator orderedMapIterator();

    Object firstKey();

    Object lastKey();

    Object nextKey(Object obj);

    Object previousKey(Object obj);
}
