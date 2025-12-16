package org.apache.commons.collections.map;

import org.apache.commons.collections.MapIterator;
import org.apache.commons.collections.OrderedMap;
import org.apache.commons.collections.OrderedMapIterator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/AbstractOrderedMapDecorator.class */
public abstract class AbstractOrderedMapDecorator extends AbstractMapDecorator implements OrderedMap {
    protected AbstractOrderedMapDecorator() {
    }

    public AbstractOrderedMapDecorator(OrderedMap map) {
        super(map);
    }

    protected OrderedMap getOrderedMap() {
        return (OrderedMap) this.map;
    }

    @Override // org.apache.commons.collections.OrderedMap
    public Object firstKey() {
        return getOrderedMap().firstKey();
    }

    @Override // org.apache.commons.collections.OrderedMap
    public Object lastKey() {
        return getOrderedMap().lastKey();
    }

    @Override // org.apache.commons.collections.OrderedMap
    public Object nextKey(Object key) {
        return getOrderedMap().nextKey(key);
    }

    @Override // org.apache.commons.collections.OrderedMap
    public Object previousKey(Object key) {
        return getOrderedMap().previousKey(key);
    }

    @Override // org.apache.commons.collections.IterableMap
    public MapIterator mapIterator() {
        return getOrderedMap().mapIterator();
    }

    @Override // org.apache.commons.collections.OrderedMap
    public OrderedMapIterator orderedMapIterator() {
        return getOrderedMap().orderedMapIterator();
    }
}
