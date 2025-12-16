package org.apache.commons.collections.comparators;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Comparator;
import java.util.List;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/comparators/ComparatorChain.class */
public class ComparatorChain implements Comparator, Serializable {
    private static final long serialVersionUID = -721644942746081630L;
    protected List comparatorChain;
    protected BitSet orderingBits;
    protected boolean isLocked;

    public ComparatorChain() {
        this(new ArrayList(), new BitSet());
    }

    public ComparatorChain(Comparator comparator) {
        this(comparator, false);
    }

    public ComparatorChain(Comparator comparator, boolean reverse) {
        this.comparatorChain = null;
        this.orderingBits = null;
        this.isLocked = false;
        this.comparatorChain = new ArrayList();
        this.comparatorChain.add(comparator);
        this.orderingBits = new BitSet(1);
        if (reverse) {
            this.orderingBits.set(0);
        }
    }

    public ComparatorChain(List list) {
        this(list, new BitSet(list.size()));
    }

    public ComparatorChain(List list, BitSet bits) {
        this.comparatorChain = null;
        this.orderingBits = null;
        this.isLocked = false;
        this.comparatorChain = list;
        this.orderingBits = bits;
    }

    public void addComparator(Comparator comparator) {
        addComparator(comparator, false);
    }

    public void addComparator(Comparator comparator, boolean reverse) {
        checkLocked();
        this.comparatorChain.add(comparator);
        if (reverse) {
            this.orderingBits.set(this.comparatorChain.size() - 1);
        }
    }

    public void setComparator(int index, Comparator comparator) throws IndexOutOfBoundsException {
        setComparator(index, comparator, false);
    }

    public void setComparator(int index, Comparator comparator, boolean reverse) {
        checkLocked();
        this.comparatorChain.set(index, comparator);
        if (reverse) {
            this.orderingBits.set(index);
        } else {
            this.orderingBits.clear(index);
        }
    }

    public void setForwardSort(int index) {
        checkLocked();
        this.orderingBits.clear(index);
    }

    public void setReverseSort(int index) {
        checkLocked();
        this.orderingBits.set(index);
    }

    public int size() {
        return this.comparatorChain.size();
    }

    public boolean isLocked() {
        return this.isLocked;
    }

    private void checkLocked() {
        if (this.isLocked) {
            throw new UnsupportedOperationException("Comparator ordering cannot be changed after the first comparison is performed");
        }
    }

    private void checkChainIntegrity() {
        if (this.comparatorChain.size() == 0) {
            throw new UnsupportedOperationException("ComparatorChains must contain at least one Comparator");
        }
    }

    @Override // java.util.Comparator
    public int compare(Object o1, Object o2) throws UnsupportedOperationException {
        if (!this.isLocked) {
            checkChainIntegrity();
            this.isLocked = true;
        }
        int comparatorIndex = 0;
        for (Comparator comparator : this.comparatorChain) {
            int retval = comparator.compare(o1, o2);
            if (retval == 0) {
                comparatorIndex++;
            } else {
                if (this.orderingBits.get(comparatorIndex)) {
                    if (Integer.MIN_VALUE == retval) {
                        retval = Integer.MAX_VALUE;
                    } else {
                        retval *= -1;
                    }
                }
                return retval;
            }
        }
        return 0;
    }

    public int hashCode() {
        int hash = 0;
        if (null != this.comparatorChain) {
            hash = 0 ^ this.comparatorChain.hashCode();
        }
        if (null != this.orderingBits) {
            hash ^= this.orderingBits.hashCode();
        }
        return hash;
    }

    @Override // java.util.Comparator
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (null != object && object.getClass().equals(getClass())) {
            ComparatorChain chain = (ComparatorChain) object;
            if (null != this.orderingBits ? this.orderingBits.equals(chain.orderingBits) : null == chain.orderingBits) {
                if (null != this.comparatorChain ? this.comparatorChain.equals(chain.comparatorChain) : null == chain.comparatorChain) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
