package org.apache.commons.collections.keyvalue;

import java.util.Map;
import org.apache.commons.collections.KeyValue;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/keyvalue/DefaultMapEntry.class */
public final class DefaultMapEntry extends AbstractMapEntry {
    public DefaultMapEntry(Object key, Object value) {
        super(key, value);
    }

    public DefaultMapEntry(KeyValue pair) {
        super(pair.getKey(), pair.getValue());
    }

    public DefaultMapEntry(Map.Entry entry) {
        super(entry.getKey(), entry.getValue());
    }
}
