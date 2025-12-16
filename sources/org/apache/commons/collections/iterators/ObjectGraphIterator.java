package org.apache.commons.collections.iterators;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.apache.commons.collections.ArrayStack;
import org.apache.commons.collections.Transformer;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/iterators/ObjectGraphIterator.class */
public class ObjectGraphIterator implements Iterator {
    protected final ArrayStack stack;
    protected Object root;
    protected Transformer transformer;
    protected boolean hasNext;
    protected Iterator currentIterator;
    protected Object currentValue;
    protected Iterator lastUsedIterator;

    public ObjectGraphIterator(Object root, Transformer transformer) {
        this.stack = new ArrayStack(8);
        this.hasNext = false;
        if (root instanceof Iterator) {
            this.currentIterator = (Iterator) root;
        } else {
            this.root = root;
        }
        this.transformer = transformer;
    }

    public ObjectGraphIterator(Iterator rootIterator) {
        this.stack = new ArrayStack(8);
        this.hasNext = false;
        this.currentIterator = rootIterator;
        this.transformer = null;
    }

    protected void updateCurrentIterator() {
        if (this.hasNext) {
            return;
        }
        if (this.currentIterator == null) {
            if (this.root != null) {
                if (this.transformer == null) {
                    findNext(this.root);
                } else {
                    findNext(this.transformer.transform(this.root));
                }
                this.root = null;
                return;
            }
            return;
        }
        findNextByIterator(this.currentIterator);
    }

    protected void findNext(Object value) {
        if (value instanceof Iterator) {
            findNextByIterator((Iterator) value);
        } else {
            this.currentValue = value;
            this.hasNext = true;
        }
    }

    protected void findNextByIterator(Iterator iterator) {
        if (iterator != this.currentIterator) {
            if (this.currentIterator != null) {
                this.stack.push(this.currentIterator);
            }
            this.currentIterator = iterator;
        }
        while (this.currentIterator.hasNext() && !this.hasNext) {
            Object next = this.currentIterator.next();
            if (this.transformer != null) {
                next = this.transformer.transform(next);
            }
            findNext(next);
        }
        if (!this.hasNext && !this.stack.isEmpty()) {
            this.currentIterator = (Iterator) this.stack.pop();
            findNextByIterator(this.currentIterator);
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        updateCurrentIterator();
        return this.hasNext;
    }

    @Override // java.util.Iterator
    public Object next() {
        updateCurrentIterator();
        if (!this.hasNext) {
            throw new NoSuchElementException("No more elements in the iteration");
        }
        this.lastUsedIterator = this.currentIterator;
        Object result = this.currentValue;
        this.currentValue = null;
        this.hasNext = false;
        return result;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (this.lastUsedIterator == null) {
            throw new IllegalStateException("Iterator remove() cannot be called at this time");
        }
        this.lastUsedIterator.remove();
        this.lastUsedIterator = null;
    }
}
