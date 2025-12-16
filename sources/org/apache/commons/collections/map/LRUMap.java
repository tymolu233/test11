package org.apache.commons.collections.map;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import org.apache.commons.collections.BoundedMap;
import org.apache.commons.collections.map.AbstractHashedMap;
import org.apache.commons.collections.map.AbstractLinkedMap;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/LRUMap.class */
public class LRUMap extends AbstractLinkedMap implements BoundedMap, Serializable, Cloneable {
    private static final long serialVersionUID = -612114643488955218L;
    protected static final int DEFAULT_MAX_SIZE = 100;
    private transient int maxSize;
    private boolean scanUntilRemovable;

    public LRUMap() {
        this(100, 0.75f, false);
    }

    public LRUMap(int maxSize) {
        this(maxSize, 0.75f);
    }

    public LRUMap(int maxSize, boolean scanUntilRemovable) {
        this(maxSize, 0.75f, scanUntilRemovable);
    }

    public LRUMap(int maxSize, float loadFactor) {
        this(maxSize, loadFactor, false);
    }

    public LRUMap(int maxSize, float loadFactor, boolean scanUntilRemovable) {
        super(maxSize < 1 ? 16 : maxSize, loadFactor);
        if (maxSize < 1) {
            throw new IllegalArgumentException("LRUMap max size must be greater than 0");
        }
        this.maxSize = maxSize;
        this.scanUntilRemovable = scanUntilRemovable;
    }

    public LRUMap(Map map) {
        this(map, false);
    }

    public LRUMap(Map map, boolean scanUntilRemovable) {
        this(map.size(), 0.75f, scanUntilRemovable);
        putAll(map);
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap, java.util.AbstractMap, java.util.Map
    public Object get(Object key) {
        AbstractLinkedMap.LinkEntry entry = (AbstractLinkedMap.LinkEntry) getEntry(key);
        if (entry == null) {
            return null;
        }
        moveToMRU(entry);
        return entry.getValue();
    }

    protected void moveToMRU(AbstractLinkedMap.LinkEntry entry) {
        if (entry.after != this.header) {
            this.modCount++;
            entry.before.after = entry.after;
            entry.after.before = entry.before;
            entry.after = this.header;
            entry.before = this.header.before;
            this.header.before.after = entry;
            this.header.before = entry;
            return;
        }
        if (entry == this.header) {
            throw new IllegalStateException("Can't move header to MRU (please report this to commons-dev@jakarta.apache.org)");
        }
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap
    protected void updateEntry(AbstractHashedMap.HashEntry entry, Object newValue) {
        moveToMRU((AbstractLinkedMap.LinkEntry) entry);
        entry.setValue(newValue);
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap
    protected void addMapping(int hashIndex, int hashCode, Object key, Object value) {
        if (isFull()) {
            AbstractLinkedMap.LinkEntry reuse = this.header.after;
            boolean removeLRUEntry = false;
            if (this.scanUntilRemovable) {
                while (true) {
                    if (reuse == this.header || reuse == null) {
                        break;
                    }
                    if (removeLRU(reuse)) {
                        removeLRUEntry = true;
                        break;
                    }
                    reuse = reuse.after;
                }
                if (reuse == null) {
                    throw new IllegalStateException(new StringBuffer().append("Entry.after=null, header.after").append(this.header.after).append(" header.before").append(this.header.before).append(" key=").append(key).append(" value=").append(value).append(" size=").append(this.size).append(" maxSize=").append(this.maxSize).append(" Please check that your keys are immutable, and that you have used synchronization properly.").append(" If so, then please report this to commons-dev@jakarta.apache.org as a bug.").toString());
                }
            } else {
                removeLRUEntry = removeLRU(reuse);
            }
            if (removeLRUEntry) {
                if (reuse == null) {
                    throw new IllegalStateException(new StringBuffer().append("reuse=null, header.after=").append(this.header.after).append(" header.before").append(this.header.before).append(" key=").append(key).append(" value=").append(value).append(" size=").append(this.size).append(" maxSize=").append(this.maxSize).append(" Please check that your keys are immutable, and that you have used synchronization properly.").append(" If so, then please report this to commons-dev@jakarta.apache.org as a bug.").toString());
                }
                reuseMapping(reuse, hashIndex, hashCode, key, value);
                return;
            }
            super.addMapping(hashIndex, hashCode, key, value);
            return;
        }
        super.addMapping(hashIndex, hashCode, key, value);
    }

    protected void reuseMapping(AbstractLinkedMap.LinkEntry entry, int hashIndex, int hashCode, Object key, Object value) {
        try {
            int removeIndex = hashIndex(entry.hashCode, this.data.length);
            AbstractHashedMap.HashEntry[] tmp = this.data;
            AbstractHashedMap.HashEntry loop = tmp[removeIndex];
            AbstractHashedMap.HashEntry previous = null;
            while (loop != entry && loop != null) {
                previous = loop;
                loop = loop.next;
            }
            if (loop == null) {
                throw new IllegalStateException(new StringBuffer().append("Entry.next=null, data[removeIndex]=").append(this.data[removeIndex]).append(" previous=").append(previous).append(" key=").append(key).append(" value=").append(value).append(" size=").append(this.size).append(" maxSize=").append(this.maxSize).append(" Please check that your keys are immutable, and that you have used synchronization properly.").append(" If so, then please report this to commons-dev@jakarta.apache.org as a bug.").toString());
            }
            this.modCount++;
            removeEntry(entry, removeIndex, previous);
            reuseEntry(entry, hashIndex, hashCode, key, value);
            addEntry(entry, hashIndex);
        } catch (NullPointerException e) {
            throw new IllegalStateException(new StringBuffer().append("NPE, entry=").append(entry).append(" entryIsHeader=").append(entry == this.header).append(" key=").append(key).append(" value=").append(value).append(" size=").append(this.size).append(" maxSize=").append(this.maxSize).append(" Please check that your keys are immutable, and that you have used synchronization properly.").append(" If so, then please report this to commons-dev@jakarta.apache.org as a bug.").toString());
        }
    }

    protected boolean removeLRU(AbstractLinkedMap.LinkEntry entry) {
        return true;
    }

    @Override // org.apache.commons.collections.BoundedMap
    public boolean isFull() {
        return this.size >= this.maxSize;
    }

    @Override // org.apache.commons.collections.BoundedMap
    public int maxSize() {
        return this.maxSize;
    }

    public boolean isScanUntilRemovable() {
        return this.scanUntilRemovable;
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap, java.util.AbstractMap
    public Object clone() {
        return super.clone();
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        doWriteObject(out);
    }

    private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
        in.defaultReadObject();
        doReadObject(in);
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap
    protected void doWriteObject(ObjectOutputStream out) throws IOException {
        out.writeInt(this.maxSize);
        super.doWriteObject(out);
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap
    protected void doReadObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        this.maxSize = in.readInt();
        super.doReadObject(in);
    }
}
