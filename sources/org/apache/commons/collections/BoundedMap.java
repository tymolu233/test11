package org.apache.commons.collections;

import java.util.Map;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/BoundedMap.class */
public interface BoundedMap extends Map {
    boolean isFull();

    int maxSize();
}
