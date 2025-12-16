package org.apache.commons.collections.set;

import java.util.Comparator;
import java.util.SortedSet;
import org.apache.commons.collections.Transformer;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/set/TransformedSortedSet.class */
public class TransformedSortedSet extends TransformedSet implements SortedSet {
    private static final long serialVersionUID = -1675486811351124386L;

    public static SortedSet decorate(SortedSet set, Transformer transformer) {
        return new TransformedSortedSet(set, transformer);
    }

    protected TransformedSortedSet(SortedSet set, Transformer transformer) {
        super(set, transformer);
    }

    protected SortedSet getSortedSet() {
        return (SortedSet) this.collection;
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

    @Override // java.util.SortedSet
    public SortedSet subSet(Object fromElement, Object toElement) {
        SortedSet set = getSortedSet().subSet(fromElement, toElement);
        return new TransformedSortedSet(set, this.transformer);
    }

    @Override // java.util.SortedSet
    public SortedSet headSet(Object toElement) {
        SortedSet set = getSortedSet().headSet(toElement);
        return new TransformedSortedSet(set, this.transformer);
    }

    @Override // java.util.SortedSet
    public SortedSet tailSet(Object fromElement) {
        SortedSet set = getSortedSet().tailSet(fromElement);
        return new TransformedSortedSet(set, this.transformer);
    }
}
