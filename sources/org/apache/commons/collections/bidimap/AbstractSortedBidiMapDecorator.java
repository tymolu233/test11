package org.apache.commons.collections.bidimap;

import java.util.Comparator;
import java.util.SortedMap;
import org.apache.commons.collections.SortedBidiMap;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/bidimap/AbstractSortedBidiMapDecorator.class */
public abstract class AbstractSortedBidiMapDecorator extends AbstractOrderedBidiMapDecorator implements SortedBidiMap {
    public AbstractSortedBidiMapDecorator(SortedBidiMap map) {
        super(map);
    }

    protected SortedBidiMap getSortedBidiMap() {
        return (SortedBidiMap) this.map;
    }

    @Override // org.apache.commons.collections.SortedBidiMap
    public SortedBidiMap inverseSortedBidiMap() {
        return getSortedBidiMap().inverseSortedBidiMap();
    }

    @Override // java.util.SortedMap
    public Comparator comparator() {
        return getSortedBidiMap().comparator();
    }

    @Override // java.util.SortedMap
    public SortedMap subMap(Object fromKey, Object toKey) {
        return getSortedBidiMap().subMap(fromKey, toKey);
    }

    @Override // java.util.SortedMap
    public SortedMap headMap(Object toKey) {
        return getSortedBidiMap().headMap(toKey);
    }

    @Override // java.util.SortedMap
    public SortedMap tailMap(Object fromKey) {
        return getSortedBidiMap().tailMap(fromKey);
    }
}
