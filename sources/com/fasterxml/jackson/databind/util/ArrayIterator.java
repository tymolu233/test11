package com.fasterxml.jackson.databind.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/jackson-databind-2.13.4.2.jar:com/fasterxml/jackson/databind/util/ArrayIterator.class */
public class ArrayIterator<T> implements Iterator<T>, Iterable<T> {

    /* renamed from: _a */
    private final T[] f53_a;
    private int _index = 0;

    public ArrayIterator(T[] a) {
        this.f53_a = a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this._index < this.f53_a.length;
    }

    @Override // java.util.Iterator
    public T next() {
        if (this._index >= this.f53_a.length) {
            throw new NoSuchElementException();
        }
        T[] tArr = this.f53_a;
        int i = this._index;
        this._index = i + 1;
        return tArr[i];
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return this;
    }
}
