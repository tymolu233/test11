package org.apache.commons.collections;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/PriorityQueue.class */
public interface PriorityQueue {
    void clear();

    boolean isEmpty();

    void insert(Object obj);

    Object peek();

    Object pop();
}
