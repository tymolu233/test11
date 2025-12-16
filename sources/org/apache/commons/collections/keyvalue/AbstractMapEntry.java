package org.apache.commons.collections.keyvalue;

import java.util.Map;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/keyvalue/AbstractMapEntry.class */
public abstract class AbstractMapEntry extends AbstractKeyValue implements Map.Entry {
    protected AbstractMapEntry(Object key, Object value) {
        super(key, value);
    }

    public Object setValue(Object value) {
        Object answer = this.value;
        this.value = value;
        return answer;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry other = (Map.Entry) obj;
        if (getKey() != null ? getKey().equals(other.getKey()) : other.getKey() == null) {
            if (getValue() != null ? getValue().equals(other.getValue()) : other.getValue() == null) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return (getKey() == null ? 0 : getKey().hashCode()) ^ (getValue() == null ? 0 : getValue().hashCode());
    }
}
