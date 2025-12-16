package org.apache.commons.collections.bidimap;

import org.apache.commons.collections.BidiMap;
import org.apache.commons.collections.MapIterator;
import org.apache.commons.collections.map.AbstractMapDecorator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/bidimap/AbstractBidiMapDecorator.class */
public abstract class AbstractBidiMapDecorator extends AbstractMapDecorator implements BidiMap {
    protected AbstractBidiMapDecorator(BidiMap map) {
        super(map);
    }

    protected BidiMap getBidiMap() {
        return (BidiMap) this.map;
    }

    @Override // org.apache.commons.collections.BidiMap, org.apache.commons.collections.IterableMap
    public MapIterator mapIterator() {
        return getBidiMap().mapIterator();
    }

    @Override // org.apache.commons.collections.BidiMap
    public Object getKey(Object value) {
        return getBidiMap().getKey(value);
    }

    @Override // org.apache.commons.collections.BidiMap
    public Object removeValue(Object value) {
        return getBidiMap().removeValue(value);
    }

    @Override // org.apache.commons.collections.BidiMap
    public BidiMap inverseBidiMap() {
        return getBidiMap().inverseBidiMap();
    }
}
