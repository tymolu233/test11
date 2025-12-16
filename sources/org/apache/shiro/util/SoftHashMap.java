package org.apache.shiro.util;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.ReentrantLock;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/util/SoftHashMap.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-lang-1.13.0.jar:org/apache/shiro/util/SoftHashMap.class */
public class SoftHashMap<K, V> implements Map<K, V> {
    private static final int DEFAULT_RETENTION_SIZE = 100;
    private final Map<K, SoftValue<V, K>> map;
    private final int RETENTION_SIZE;
    private final Queue<V> strongReferences;
    private final ReentrantLock strongReferencesLock;
    private final ReferenceQueue<? super V> queue;

    public SoftHashMap() {
        this(100);
    }

    public SoftHashMap(int retentionSize) {
        this.RETENTION_SIZE = Math.max(0, retentionSize);
        this.queue = new ReferenceQueue<>();
        this.strongReferencesLock = new ReentrantLock();
        this.map = new ConcurrentHashMap();
        this.strongReferences = new ConcurrentLinkedQueue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SoftHashMap(Map<K, V> map) {
        this(100);
        putAll(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SoftHashMap(Map<K, V> map, int retentionSize) {
        this(retentionSize);
        putAll(map);
    }

    @Override // java.util.Map
    public V get(Object key) {
        processQueue();
        V result = null;
        SoftValue<V, K> value = this.map.get(key);
        if (value != null) {
            result = value.get();
            if (result == null) {
                this.map.remove(key);
            } else {
                addToStrongReferences(result);
            }
        }
        return result;
    }

    private void addToStrongReferences(V result) {
        this.strongReferencesLock.lock();
        try {
            this.strongReferences.add(result);
            trimStrongReferencesIfNecessary();
        } finally {
            this.strongReferencesLock.unlock();
        }
    }

    private void trimStrongReferencesIfNecessary() {
        while (this.strongReferences.size() > this.RETENTION_SIZE) {
            this.strongReferences.poll();
        }
    }

    private void processQueue() {
        while (true) {
            SoftValue sv = (SoftValue) this.queue.poll();
            if (sv == null) {
                return;
            } else {
                this.map.remove(sv.key);
            }
        }
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        processQueue();
        return this.map.isEmpty();
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        processQueue();
        return this.map.containsKey(key);
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        processQueue();
        Collection values = values();
        return values != null && values.contains(value);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> m) {
        if (m == null || m.isEmpty()) {
            processQueue();
            return;
        }
        for (Map.Entry<? extends K, ? extends V> entry : m.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        processQueue();
        return this.map.keySet();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        processQueue();
        Collection<K> keys = this.map.keySet();
        if (keys.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        Collection<V> values = new ArrayList<>(keys.size());
        for (K key : keys) {
            V v = get(key);
            if (v != null) {
                values.add(v);
            }
        }
        return values;
    }

    @Override // java.util.Map
    public V put(K key, V value) {
        processQueue();
        SoftValue<V, K> sv = new SoftValue<>(value, key, this.queue);
        SoftValue<V, K> previous = this.map.put(key, sv);
        addToStrongReferences(value);
        if (previous != null) {
            return previous.get();
        }
        return null;
    }

    @Override // java.util.Map
    public V remove(Object key) {
        processQueue();
        SoftValue<V, K> raw = this.map.remove(key);
        if (raw != null) {
            return raw.get();
        }
        return null;
    }

    @Override // java.util.Map
    public void clear() {
        this.strongReferencesLock.lock();
        try {
            this.strongReferences.clear();
            processQueue();
            this.map.clear();
        } finally {
            this.strongReferencesLock.unlock();
        }
    }

    @Override // java.util.Map
    public int size() {
        processQueue();
        return this.map.size();
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        processQueue();
        Collection<K> keys = this.map.keySet();
        if (keys.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        Map<K, V> kvPairs = new HashMap<>(keys.size());
        for (K key : keys) {
            V v = get(key);
            if (v != null) {
                kvPairs.put(key, v);
            }
        }
        return kvPairs.entrySet();
    }

    /* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/util/SoftHashMap$SoftValue.class
 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-lang-1.13.0.jar:org/apache/shiro/util/SoftHashMap$SoftValue.class */
    private static class SoftValue<V, K> extends SoftReference<V> {
        private final K key;

        private SoftValue(V value, K key, ReferenceQueue<? super V> queue) {
            super(value, queue);
            this.key = key;
        }
    }
}
