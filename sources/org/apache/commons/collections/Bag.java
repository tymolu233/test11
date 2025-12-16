package org.apache.commons.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/Bag.class */
public interface Bag extends Collection {
    int getCount(Object obj);

    @Override // java.util.Collection
    boolean add(Object obj);

    boolean add(Object obj, int i);

    @Override // java.util.Collection
    boolean remove(Object obj);

    boolean remove(Object obj, int i);

    Set uniqueSet();

    @Override // java.util.Collection
    int size();

    @Override // java.util.Collection
    boolean containsAll(Collection collection);

    @Override // java.util.Collection
    boolean removeAll(Collection collection);

    @Override // java.util.Collection
    boolean retainAll(Collection collection);

    @Override // java.util.Collection, java.lang.Iterable
    Iterator iterator();
}
