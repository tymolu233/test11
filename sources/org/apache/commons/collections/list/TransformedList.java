package org.apache.commons.collections.list;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.collections.Transformer;
import org.apache.commons.collections.collection.TransformedCollection;
import org.apache.commons.collections.iterators.AbstractListIteratorDecorator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/list/TransformedList.class */
public class TransformedList extends TransformedCollection implements List {
    private static final long serialVersionUID = 1077193035000013141L;

    public static List decorate(List list, Transformer transformer) {
        return new TransformedList(list, transformer);
    }

    protected TransformedList(List list, Transformer transformer) {
        super(list, transformer);
    }

    protected List getList() {
        return (List) this.collection;
    }

    @Override // java.util.List
    public Object get(int index) {
        return getList().get(index);
    }

    @Override // java.util.List
    public int indexOf(Object object) {
        return getList().indexOf(object);
    }

    @Override // java.util.List
    public int lastIndexOf(Object object) {
        return getList().lastIndexOf(object);
    }

    @Override // java.util.List
    public Object remove(int index) {
        return getList().remove(index);
    }

    @Override // java.util.List
    public void add(int index, Object object) {
        getList().add(index, transform(object));
    }

    @Override // java.util.List
    public boolean addAll(int index, Collection coll) {
        return getList().addAll(index, transform(coll));
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i) {
        return new TransformedListIterator(this, getList().listIterator(i));
    }

    @Override // java.util.List
    public Object set(int index, Object object) {
        return getList().set(index, transform(object));
    }

    @Override // java.util.List
    public List subList(int fromIndex, int toIndex) {
        List sub = getList().subList(fromIndex, toIndex);
        return new TransformedList(sub, this.transformer);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/list/TransformedList$TransformedListIterator.class */
    protected class TransformedListIterator extends AbstractListIteratorDecorator {
        private final TransformedList this$0;

        protected TransformedListIterator(TransformedList transformedList, ListIterator iterator) {
            super(iterator);
            this.this$0 = transformedList;
        }

        @Override // org.apache.commons.collections.iterators.AbstractListIteratorDecorator, java.util.ListIterator
        public void add(Object object) {
            this.iterator.add(this.this$0.transform(object));
        }

        @Override // org.apache.commons.collections.iterators.AbstractListIteratorDecorator, java.util.ListIterator
        public void set(Object object) {
            this.iterator.set(this.this$0.transform(object));
        }
    }
}
