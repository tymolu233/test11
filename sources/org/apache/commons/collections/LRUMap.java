package org.apache.commons.collections;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/LRUMap.class */
public class LRUMap extends SequencedHashMap implements Externalizable {
    private int maximumSize;
    private static final long serialVersionUID = 2197433140769957051L;

    public LRUMap() {
        this(100);
    }

    public LRUMap(int i) {
        super(i);
        this.maximumSize = 0;
        this.maximumSize = i;
    }

    @Override // org.apache.commons.collections.SequencedHashMap, java.util.Map
    public Object get(Object key) {
        if (!containsKey(key)) {
            return null;
        }
        Object value = remove(key);
        super.put(key, value);
        return value;
    }

    @Override // org.apache.commons.collections.SequencedHashMap, java.util.Map
    public Object put(Object key, Object value) {
        int mapSize = size();
        if (mapSize >= this.maximumSize && !containsKey(key)) {
            removeLRU();
        }
        Object retval = super.put(key, value);
        return retval;
    }

    protected void removeLRU() {
        Object key = getFirstKey();
        Object value = super.get(key);
        remove(key);
        processRemovedLRU(key, value);
    }

    protected void processRemovedLRU(Object key, Object value) {
    }

    @Override // org.apache.commons.collections.SequencedHashMap, java.io.Externalizable
    public void readExternal(ObjectInput in) throws ClassNotFoundException, IOException {
        this.maximumSize = in.readInt();
        int size = in.readInt();
        for (int i = 0; i < size; i++) {
            Object key = in.readObject();
            Object value = in.readObject();
            put(key, value);
        }
    }

    @Override // org.apache.commons.collections.SequencedHashMap, java.io.Externalizable
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeInt(this.maximumSize);
        out.writeInt(size());
        for (Object key : keySet()) {
            out.writeObject(key);
            Object value = super.get(key);
            out.writeObject(value);
        }
    }

    public int getMaximumSize() {
        return this.maximumSize;
    }

    public void setMaximumSize(int maximumSize) {
        this.maximumSize = maximumSize;
        while (size() > maximumSize) {
            removeLRU();
        }
    }
}
