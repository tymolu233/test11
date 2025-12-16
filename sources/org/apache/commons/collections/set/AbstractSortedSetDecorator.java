package org.apache.commons.collections.set;

import java.util.Comparator;
import java.util.Set;
import java.util.SortedSet;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/set/AbstractSortedSetDecorator.class */
public abstract class AbstractSortedSetDecorator extends AbstractSetDecorator implements SortedSet {
    protected AbstractSortedSetDecorator() {
    }

    protected AbstractSortedSetDecorator(Set set) {
        super(set);
    }

    protected SortedSet getSortedSet() {
        return (SortedSet) getCollection();
    }

    @Override // java.util.SortedSet
    public SortedSet subSet(Object fromElement, Object toElement) {
        return getSortedSet().subSet(fromElement, toElement);
    }

    @Override // java.util.SortedSet
    public SortedSet headSet(Object toElement) {
        return getSortedSet().headSet(toElement);
    }

    @Override // java.util.SortedSet
    public SortedSet tailSet(Object fromElement) {
        return getSortedSet().tailSet(fromElement);
    }

    @Override // java.util.SortedSet
    public Object first() {
        return getSortedSet().first();
    }

    @Override // java.util.SortedSet
    public Object last() {
        return getSortedSet().last();
    }

    @Override // java.util.SortedSet
    public Comparator comparator() {
        return getSortedSet().comparator();
    }
}
