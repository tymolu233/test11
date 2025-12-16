package org.apache.commons.collections.map;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.collections.Factory;
import org.apache.commons.collections.Transformer;
import org.apache.commons.collections.functors.ConstantTransformer;
import org.apache.commons.collections.functors.FactoryTransformer;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/DefaultedMap.class */
public class DefaultedMap extends AbstractMapDecorator implements Map, Serializable {
    private static final long serialVersionUID = 19698628745827L;
    protected final Object value;

    public static Map decorate(Map map, Object defaultValue) {
        if (defaultValue instanceof Transformer) {
            defaultValue = ConstantTransformer.getInstance(defaultValue);
        }
        return new DefaultedMap(map, defaultValue);
    }

    public static Map decorate(Map map, Factory factory) {
        if (factory == null) {
            throw new IllegalArgumentException("Factory must not be null");
        }
        return new DefaultedMap(map, FactoryTransformer.getInstance(factory));
    }

    public static Map decorate(Map map, Transformer factory) {
        if (factory == null) {
            throw new IllegalArgumentException("Transformer must not be null");
        }
        return new DefaultedMap(map, factory);
    }

    public DefaultedMap(Object defaultValue) {
        super(new HashMap());
        this.value = defaultValue instanceof Transformer ? ConstantTransformer.getInstance(defaultValue) : defaultValue;
    }

    protected DefaultedMap(Map map, Object value) {
        super(map);
        this.value = value;
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        out.writeObject(this.map);
    }

    private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
        in.defaultReadObject();
        this.map = (Map) in.readObject();
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public Object get(Object key) {
        if (!this.map.containsKey(key)) {
            if (this.value instanceof Transformer) {
                return ((Transformer) this.value).transform(key);
            }
            return this.value;
        }
        return this.map.get(key);
    }
}
