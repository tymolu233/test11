package org.apache.commons.collections.map;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.apache.commons.collections.Factory;
import org.apache.commons.collections.FunctorException;
import org.apache.commons.collections.MultiMap;
import org.apache.commons.collections.iterators.EmptyIterator;
import org.apache.commons.collections.iterators.IteratorChain;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/MultiValueMap.class */
public class MultiValueMap extends AbstractMapDecorator implements MultiMap {
    private final Factory collectionFactory;
    private transient Collection values;
    static Class class$java$util$ArrayList;

    /* renamed from: org.apache.commons.collections.map.MultiValueMap$1 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/MultiValueMap$1.class */
    static class C02131 {
    }

    public static MultiValueMap decorate(Map map) {
        Class clsClass$;
        if (class$java$util$ArrayList == null) {
            clsClass$ = class$("java.util.ArrayList");
            class$java$util$ArrayList = clsClass$;
        } else {
            clsClass$ = class$java$util$ArrayList;
        }
        return new MultiValueMap(map, new ReflectionFactory(clsClass$));
    }

    static Class class$(String x0) {
        try {
            return Class.forName(x0);
        } catch (ClassNotFoundException x1) {
            throw new NoClassDefFoundError(x1.getMessage());
        }
    }

    public static MultiValueMap decorate(Map map, Class collectionClass) {
        return new MultiValueMap(map, new ReflectionFactory(collectionClass));
    }

    public static MultiValueMap decorate(Map map, Factory collectionFactory) {
        return new MultiValueMap(map, collectionFactory);
    }

    public MultiValueMap() {
        Class clsClass$;
        HashMap map = new HashMap();
        if (class$java$util$ArrayList == null) {
            clsClass$ = class$("java.util.ArrayList");
            class$java$util$ArrayList = clsClass$;
        } else {
            clsClass$ = class$java$util$ArrayList;
        }
        this(map, new ReflectionFactory(clsClass$));
    }

    protected MultiValueMap(Map map, Factory collectionFactory) {
        super(map);
        if (collectionFactory == null) {
            throw new IllegalArgumentException("The factory must not be null");
        }
        this.collectionFactory = collectionFactory;
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public void clear() {
        getMap().clear();
    }

    @Override // java.util.Map, org.apache.commons.collections.MultiMap
    public Object remove(Object key, Object value) {
        Collection valuesForKey = getCollection(key);
        if (valuesForKey == null) {
            return null;
        }
        boolean removed = valuesForKey.remove(value);
        if (!removed) {
            return null;
        }
        if (valuesForKey.isEmpty()) {
            remove(key);
        }
        return value;
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public boolean containsValue(Object value) {
        Set<Map.Entry> pairs = getMap().entrySet();
        if (pairs == null) {
            return false;
        }
        for (Map.Entry keyValuePair : pairs) {
            Collection coll = (Collection) keyValuePair.getValue();
            if (coll.contains(value)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map, org.apache.commons.collections.BidiMap
    public Object put(Object key, Object value) {
        boolean result;
        Collection coll = getCollection(key);
        if (coll == null) {
            Collection coll2 = createCollection(1);
            result = coll2.add(value);
            if (coll2.size() > 0) {
                getMap().put(key, coll2);
                result = true;
            }
        } else {
            result = coll.add(value);
        }
        if (result) {
            return value;
        }
        return null;
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public void putAll(Map map) {
        if (map instanceof MultiMap) {
            for (Map.Entry entry : map.entrySet()) {
                Collection coll = (Collection) entry.getValue();
                putAll(entry.getKey(), coll);
            }
            return;
        }
        for (Map.Entry entry2 : map.entrySet()) {
            put(entry2.getKey(), entry2.getValue());
        }
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public Collection values() {
        Collection vs = this.values;
        if (vs != null) {
            return vs;
        }
        Values values = new Values(this, null);
        this.values = values;
        return values;
    }

    public boolean containsValue(Object key, Object value) {
        Collection coll = getCollection(key);
        if (coll == null) {
            return false;
        }
        return coll.contains(value);
    }

    public Collection getCollection(Object key) {
        return (Collection) getMap().get(key);
    }

    public int size(Object key) {
        Collection coll = getCollection(key);
        if (coll == null) {
            return 0;
        }
        return coll.size();
    }

    public boolean putAll(Object key, Collection values) {
        if (values == null || values.size() == 0) {
            return false;
        }
        boolean result = false;
        Collection coll = getCollection(key);
        if (coll == null) {
            Collection coll2 = createCollection(values.size());
            coll2.addAll(values);
            if (coll2.size() > 0) {
                getMap().put(key, coll2);
                result = true;
            }
        } else {
            result = coll.addAll(values);
        }
        return result;
    }

    public Iterator iterator(Object key) {
        if (!containsKey(key)) {
            return EmptyIterator.INSTANCE;
        }
        return new ValuesIterator(this, key);
    }

    public int totalSize() {
        int total = 0;
        Collection<Collection> values = getMap().values();
        for (Collection coll : values) {
            total += coll.size();
        }
        return total;
    }

    protected Collection createCollection(int size) {
        return (Collection) this.collectionFactory.create();
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/MultiValueMap$Values.class */
    private class Values extends AbstractCollection {
        private final MultiValueMap this$0;

        private Values(MultiValueMap multiValueMap) {
            this.this$0 = multiValueMap;
        }

        Values(MultiValueMap x0, C02131 x1) {
            this(x0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            IteratorChain chain = new IteratorChain();
            Iterator it = this.this$0.keySet().iterator();
            while (it.hasNext()) {
                chain.addIterator(new ValuesIterator(this.this$0, it.next()));
            }
            return chain;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.this$0.totalSize();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.this$0.clear();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/MultiValueMap$ValuesIterator.class */
    private class ValuesIterator implements Iterator {
        private final Object key;
        private final Collection values;
        private final Iterator iterator;
        private final MultiValueMap this$0;

        public ValuesIterator(MultiValueMap multiValueMap, Object key) {
            this.this$0 = multiValueMap;
            this.key = key;
            this.values = multiValueMap.getCollection(key);
            this.iterator = this.values.iterator();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.iterator.remove();
            if (this.values.isEmpty()) {
                this.this$0.remove(this.key);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.iterator.next();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/map/MultiValueMap$ReflectionFactory.class */
    private static class ReflectionFactory implements Factory {
        private final Class clazz;

        public ReflectionFactory(Class clazz) {
            this.clazz = clazz;
        }

        @Override // org.apache.commons.collections.Factory
        public Object create() {
            try {
                return this.clazz.newInstance();
            } catch (Exception ex) {
                throw new FunctorException(new StringBuffer().append("Cannot instantiate class: ").append(this.clazz).toString(), ex);
            }
        }
    }
}
