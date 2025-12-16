package org.apache.commons.collections.map;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/ReferenceIdentityMap.class */
public class ReferenceIdentityMap extends AbstractReferenceMap implements Serializable {
    private static final long serialVersionUID = -1266190134568365852L;

    public ReferenceIdentityMap() {
        super(0, 1, 16, 0.75f, false);
    }

    public ReferenceIdentityMap(int keyType, int valueType) {
        super(keyType, valueType, 16, 0.75f, false);
    }

    public ReferenceIdentityMap(int keyType, int valueType, boolean purgeValues) {
        super(keyType, valueType, 16, 0.75f, purgeValues);
    }

    public ReferenceIdentityMap(int keyType, int valueType, int capacity, float loadFactor) {
        super(keyType, valueType, capacity, loadFactor, false);
    }

    public ReferenceIdentityMap(int keyType, int valueType, int capacity, float loadFactor, boolean purgeValues) {
        super(keyType, valueType, capacity, loadFactor, purgeValues);
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap
    protected int hash(Object key) {
        return System.identityHashCode(key);
    }

    @Override // org.apache.commons.collections.map.AbstractReferenceMap
    protected int hashEntry(Object key, Object value) {
        return System.identityHashCode(key) ^ System.identityHashCode(value);
    }

    @Override // org.apache.commons.collections.map.AbstractReferenceMap, org.apache.commons.collections.map.AbstractHashedMap
    protected boolean isEqualKey(Object key1, Object key2) {
        return key1 == (this.keyType > 0 ? ((Reference) key2).get() : key2);
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap
    protected boolean isEqualValue(Object value1, Object value2) {
        return value1 == value2;
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        doWriteObject(out);
    }

    private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
        in.defaultReadObject();
        doReadObject(in);
    }
}
