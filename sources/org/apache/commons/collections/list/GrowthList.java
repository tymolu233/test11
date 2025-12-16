package org.apache.commons.collections.list;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/list/GrowthList.class */
public class GrowthList extends AbstractSerializableListDecorator {
    private static final long serialVersionUID = -3620001881672L;

    public static List decorate(List list) {
        return new GrowthList(list);
    }

    public GrowthList() {
        super(new ArrayList());
    }

    public GrowthList(int initialSize) {
        super(new ArrayList(initialSize));
    }

    protected GrowthList(List list) {
        super(list);
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public void add(int index, Object element) {
        int size = getList().size();
        if (index > size) {
            getList().addAll(Collections.nCopies(index - size, null));
        }
        getList().add(index, element);
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public boolean addAll(int index, Collection coll) {
        int size = getList().size();
        boolean result = false;
        if (index > size) {
            getList().addAll(Collections.nCopies(index - size, null));
            result = true;
        }
        return getList().addAll(index, coll) | result;
    }

    @Override // org.apache.commons.collections.list.AbstractListDecorator, java.util.List
    public Object set(int index, Object element) {
        int size = getList().size();
        if (index >= size) {
            getList().addAll(Collections.nCopies((index - size) + 1, null));
        }
        return getList().set(index, element);
    }
}
