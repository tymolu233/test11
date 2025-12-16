package org.apache.commons.collections.list;

import java.util.List;
import org.apache.commons.collections.Factory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/list/LazyList.class */
public class LazyList extends AbstractSerializableListDecorator {
    private static final long serialVersionUID = -1708388017160694542L;
    protected final Factory factory;

    public static List decorate(List list, Factory factory) {
        return new LazyList(list, factory);
    }

    protected LazyList(List list, Factory factory) {
        super(list);
        if (factory == null) {
            throw new IllegalArgumentException("Factory must not be null");
        }
        this.factory = factory;
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public Object get(int index) {
        int size = getList().size();
        if (index < size) {
            Object object = getList().get(index);
            if (object == null) {
                Object object2 = this.factory.create();
                getList().set(index, object2);
                return object2;
            }
            return object;
        }
        for (int i = size; i < index; i++) {
            getList().add(null);
        }
        Object object3 = this.factory.create();
        getList().add(object3);
        return object3;
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public List subList(int fromIndex, int toIndex) {
        List sub = getList().subList(fromIndex, toIndex);
        return new LazyList(sub, this.factory);
    }
}
