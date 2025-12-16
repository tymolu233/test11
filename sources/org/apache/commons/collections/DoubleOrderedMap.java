package org.apache.commons.collections;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/DoubleOrderedMap.class */
public final class DoubleOrderedMap extends AbstractMap {
    private static final int KEY = 0;
    private static final int VALUE = 1;
    private static final int SUM_OF_INDICES = 1;
    private static final int FIRST_INDEX = 0;
    private static final int NUMBER_OF_INDICES = 2;
    private static final String[] dataName = {"key", "value"};
    private Node[] rootNode;
    private int nodeCount;
    private int modifications;
    private Set[] setOfKeys;
    private Set[] setOfEntries;
    private Collection[] collectionOfValues;

    public DoubleOrderedMap() {
        this.rootNode = new Node[]{null, null};
        this.nodeCount = 0;
        this.modifications = 0;
        this.setOfKeys = new Set[]{null, null};
        this.setOfEntries = new Set[]{null, null};
        this.collectionOfValues = new Collection[]{null, null};
    }

    public DoubleOrderedMap(Map map) throws IllegalArgumentException, ClassCastException, NullPointerException {
        this.rootNode = new Node[]{null, null};
        this.nodeCount = 0;
        this.modifications = 0;
        this.setOfKeys = new Set[]{null, null};
        this.setOfEntries = new Set[]{null, null};
        this.collectionOfValues = new Collection[]{null, null};
        putAll(map);
    }

    public Object getKeyForValue(Object value) throws ClassCastException, NullPointerException {
        return doGet((Comparable) value, 1);
    }

    public Object removeValue(Object value) {
        return doRemove((Comparable) value, 1);
    }

    /* renamed from: org.apache.commons.collections.DoubleOrderedMap$1 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/DoubleOrderedMap$1.class */
    class C01871 extends AbstractSet {
        private final DoubleOrderedMap this$0;

        C01871(DoubleOrderedMap doubleOrderedMap) {
            this.this$0 = doubleOrderedMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new DoubleOrderedMapIterator(this, 1) { // from class: org.apache.commons.collections.DoubleOrderedMap.1.1
                private final C01871 this$1;

                {
                    DoubleOrderedMap doubleOrderedMap = this.this$0;
                    this.this$1 = this;
                }

                @Override // org.apache.commons.collections.DoubleOrderedMap.DoubleOrderedMapIterator
                protected Object doGetNext() {
                    return this.lastReturnedNode;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o;
            Object key = entry.getKey();
            Node node = this.this$0.lookup((Comparable) entry.getValue(), 1);
            return node != null && node.getData(0).equals(key);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o;
            Object key = entry.getKey();
            Node node = this.this$0.lookup((Comparable) entry.getValue(), 1);
            if (node != null && node.getData(0).equals(key)) {
                this.this$0.doRedBlackDelete(node);
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.this$0.clear();
        }
    }

    public Set entrySetByValue() {
        if (this.setOfEntries[1] == null) {
            this.setOfEntries[1] = new C01871(this);
        }
        return this.setOfEntries[1];
    }

    /* renamed from: org.apache.commons.collections.DoubleOrderedMap$2 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/DoubleOrderedMap$2.class */
    class C01882 extends AbstractSet {
        private final DoubleOrderedMap this$0;

        C01882(DoubleOrderedMap doubleOrderedMap) {
            this.this$0 = doubleOrderedMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new DoubleOrderedMapIterator(this, 1) { // from class: org.apache.commons.collections.DoubleOrderedMap.2.1
                private final C01882 this$1;

                {
                    DoubleOrderedMap doubleOrderedMap = this.this$0;
                    this.this$1 = this;
                }

                @Override // org.apache.commons.collections.DoubleOrderedMap.DoubleOrderedMapIterator
                protected Object doGetNext() {
                    return this.lastReturnedNode.getData(0);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            return this.this$0.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            int oldnodeCount = this.this$0.nodeCount;
            this.this$0.remove(o);
            return this.this$0.nodeCount != oldnodeCount;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.this$0.clear();
        }
    }

    public Set keySetByValue() {
        if (this.setOfKeys[1] == null) {
            this.setOfKeys[1] = new C01882(this);
        }
        return this.setOfKeys[1];
    }

    /* renamed from: org.apache.commons.collections.DoubleOrderedMap$3 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/DoubleOrderedMap$3.class */
    class C01893 extends AbstractCollection {
        private final DoubleOrderedMap this$0;

        C01893(DoubleOrderedMap doubleOrderedMap) {
            this.this$0 = doubleOrderedMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new DoubleOrderedMapIterator(this, 1) { // from class: org.apache.commons.collections.DoubleOrderedMap.3.1
                private final C01893 this$1;

                {
                    DoubleOrderedMap doubleOrderedMap = this.this$0;
                    this.this$1 = this;
                }

                @Override // org.apache.commons.collections.DoubleOrderedMap.DoubleOrderedMapIterator
                protected Object doGetNext() {
                    return this.lastReturnedNode.getData(1);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.this$0.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object o) {
            return this.this$0.containsValue(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object o) {
            int oldnodeCount = this.this$0.nodeCount;
            this.this$0.removeValue(o);
            return this.this$0.nodeCount != oldnodeCount;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection c) {
            boolean modified = false;
            Iterator iter = c.iterator();
            while (iter.hasNext()) {
                if (this.this$0.removeValue(iter.next()) != null) {
                    modified = true;
                }
            }
            return modified;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.this$0.clear();
        }
    }

    public Collection valuesByValue() {
        if (this.collectionOfValues[1] == null) {
            this.collectionOfValues[1] = new C01893(this);
        }
        return this.collectionOfValues[1];
    }

    private Object doRemove(Comparable o, int index) {
        Node node = lookup(o, index);
        Object rval = null;
        if (node != null) {
            rval = node.getData(oppositeIndex(index));
            doRedBlackDelete(node);
        }
        return rval;
    }

    private Object doGet(Comparable o, int index) {
        checkNonNullComparable(o, index);
        Node node = lookup(o, index);
        if (node == null) {
            return null;
        }
        return node.getData(oppositeIndex(index));
    }

    private int oppositeIndex(int index) {
        return 1 - index;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Node lookup(Comparable data, int index) {
        Node rval = null;
        Node left = this.rootNode[index];
        while (true) {
            Node node = left;
            if (node == null) {
                break;
            }
            int cmp = compare(data, node.getData(index));
            if (cmp == 0) {
                rval = node;
                break;
            }
            left = cmp < 0 ? node.getLeft(index) : node.getRight(index);
        }
        return rval;
    }

    private static int compare(Comparable o1, Comparable o2) {
        return o1.compareTo(o2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Node leastNode(Node node, int index) {
        Node rval = node;
        if (rval != null) {
            while (rval.getLeft(index) != null) {
                rval = rval.getLeft(index);
            }
        }
        return rval;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Node nextGreater(Node node, int index) {
        Node rval;
        if (node == null) {
            rval = null;
        } else if (node.getRight(index) != null) {
            rval = leastNode(node.getRight(index), index);
        } else {
            Node parent = node.getParent(index);
            Node child = node;
            while (parent != null && child == parent.getRight(index)) {
                child = parent;
                parent = parent.getParent(index);
            }
            rval = parent;
        }
        return rval;
    }

    private static void copyColor(Node from, Node to, int index) {
        if (to != null) {
            if (from == null) {
                to.setBlack(index);
            } else {
                to.copyColor(from, index);
            }
        }
    }

    private static boolean isRed(Node node, int index) {
        if (node == null) {
            return false;
        }
        return node.isRed(index);
    }

    private static boolean isBlack(Node node, int index) {
        if (node == null) {
            return true;
        }
        return node.isBlack(index);
    }

    private static void makeRed(Node node, int index) {
        if (node == null) {
            return;
        }
        node.setRed(index);
    }

    private static void makeBlack(Node node, int index) {
        if (node == null) {
            return;
        }
        node.setBlack(index);
    }

    private static Node getGrandParent(Node node, int index) {
        return getParent(getParent(node, index), index);
    }

    private static Node getParent(Node node, int index) {
        if (node == null) {
            return null;
        }
        return node.getParent(index);
    }

    private static Node getRightChild(Node node, int index) {
        if (node == null) {
            return null;
        }
        return node.getRight(index);
    }

    private static Node getLeftChild(Node node, int index) {
        if (node == null) {
            return null;
        }
        return node.getLeft(index);
    }

    private static boolean isLeftChild(Node node, int index) {
        if (node == null) {
            return true;
        }
        return node.getParent(index) != null && node == node.getParent(index).getLeft(index);
    }

    private static boolean isRightChild(Node node, int index) {
        if (node == null) {
            return true;
        }
        return node.getParent(index) != null && node == node.getParent(index).getRight(index);
    }

    private void rotateLeft(Node node, int index) {
        Node rightChild = node.getRight(index);
        node.setRight(rightChild.getLeft(index), index);
        if (rightChild.getLeft(index) != null) {
            rightChild.getLeft(index).setParent(node, index);
        }
        rightChild.setParent(node.getParent(index), index);
        if (node.getParent(index) == null) {
            this.rootNode[index] = rightChild;
        } else if (node.getParent(index).getLeft(index) == node) {
            node.getParent(index).setLeft(rightChild, index);
        } else {
            node.getParent(index).setRight(rightChild, index);
        }
        rightChild.setLeft(node, index);
        node.setParent(rightChild, index);
    }

    private void rotateRight(Node node, int index) {
        Node leftChild = node.getLeft(index);
        node.setLeft(leftChild.getRight(index), index);
        if (leftChild.getRight(index) != null) {
            leftChild.getRight(index).setParent(node, index);
        }
        leftChild.setParent(node.getParent(index), index);
        if (node.getParent(index) == null) {
            this.rootNode[index] = leftChild;
        } else if (node.getParent(index).getRight(index) == node) {
            node.getParent(index).setRight(leftChild, index);
        } else {
            node.getParent(index).setLeft(leftChild, index);
        }
        leftChild.setRight(node, index);
        node.setParent(leftChild, index);
    }

    private void doRedBlackInsert(Node insertedNode, int index) {
        Node currentNode = insertedNode;
        makeRed(currentNode, index);
        while (currentNode != null && currentNode != this.rootNode[index] && isRed(currentNode.getParent(index), index)) {
            if (isLeftChild(getParent(currentNode, index), index)) {
                Node y = getRightChild(getGrandParent(currentNode, index), index);
                if (isRed(y, index)) {
                    makeBlack(getParent(currentNode, index), index);
                    makeBlack(y, index);
                    makeRed(getGrandParent(currentNode, index), index);
                    currentNode = getGrandParent(currentNode, index);
                } else {
                    if (isRightChild(currentNode, index)) {
                        currentNode = getParent(currentNode, index);
                        rotateLeft(currentNode, index);
                    }
                    makeBlack(getParent(currentNode, index), index);
                    makeRed(getGrandParent(currentNode, index), index);
                    if (getGrandParent(currentNode, index) != null) {
                        rotateRight(getGrandParent(currentNode, index), index);
                    }
                }
            } else {
                Node y2 = getLeftChild(getGrandParent(currentNode, index), index);
                if (isRed(y2, index)) {
                    makeBlack(getParent(currentNode, index), index);
                    makeBlack(y2, index);
                    makeRed(getGrandParent(currentNode, index), index);
                    currentNode = getGrandParent(currentNode, index);
                } else {
                    if (isLeftChild(currentNode, index)) {
                        currentNode = getParent(currentNode, index);
                        rotateRight(currentNode, index);
                    }
                    makeBlack(getParent(currentNode, index), index);
                    makeRed(getGrandParent(currentNode, index), index);
                    if (getGrandParent(currentNode, index) != null) {
                        rotateLeft(getGrandParent(currentNode, index), index);
                    }
                }
            }
        }
        makeBlack(this.rootNode[index], index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doRedBlackDelete(Node deletedNode) {
        for (int index = 0; index < 2; index++) {
            if (deletedNode.getLeft(index) != null && deletedNode.getRight(index) != null) {
                swapPosition(nextGreater(deletedNode, index), deletedNode, index);
            }
            Node replacement = deletedNode.getLeft(index) != null ? deletedNode.getLeft(index) : deletedNode.getRight(index);
            if (replacement != null) {
                replacement.setParent(deletedNode.getParent(index), index);
                if (deletedNode.getParent(index) == null) {
                    this.rootNode[index] = replacement;
                } else if (deletedNode == deletedNode.getParent(index).getLeft(index)) {
                    deletedNode.getParent(index).setLeft(replacement, index);
                } else {
                    deletedNode.getParent(index).setRight(replacement, index);
                }
                deletedNode.setLeft(null, index);
                deletedNode.setRight(null, index);
                deletedNode.setParent(null, index);
                if (isBlack(deletedNode, index)) {
                    doRedBlackDeleteFixup(replacement, index);
                }
            } else if (deletedNode.getParent(index) == null) {
                this.rootNode[index] = null;
            } else {
                if (isBlack(deletedNode, index)) {
                    doRedBlackDeleteFixup(deletedNode, index);
                }
                if (deletedNode.getParent(index) != null) {
                    if (deletedNode == deletedNode.getParent(index).getLeft(index)) {
                        deletedNode.getParent(index).setLeft(null, index);
                    } else {
                        deletedNode.getParent(index).setRight(null, index);
                    }
                    deletedNode.setParent(null, index);
                }
            }
        }
        shrink();
    }

    private void doRedBlackDeleteFixup(Node replacementNode, int index) {
        Node currentNode;
        Node parent = replacementNode;
        while (true) {
            currentNode = parent;
            if (currentNode == this.rootNode[index] || !isBlack(currentNode, index)) {
                break;
            }
            if (isLeftChild(currentNode, index)) {
                Node siblingNode = getRightChild(getParent(currentNode, index), index);
                if (isRed(siblingNode, index)) {
                    makeBlack(siblingNode, index);
                    makeRed(getParent(currentNode, index), index);
                    rotateLeft(getParent(currentNode, index), index);
                    siblingNode = getRightChild(getParent(currentNode, index), index);
                }
                if (isBlack(getLeftChild(siblingNode, index), index) && isBlack(getRightChild(siblingNode, index), index)) {
                    makeRed(siblingNode, index);
                    parent = getParent(currentNode, index);
                } else {
                    if (isBlack(getRightChild(siblingNode, index), index)) {
                        makeBlack(getLeftChild(siblingNode, index), index);
                        makeRed(siblingNode, index);
                        rotateRight(siblingNode, index);
                        siblingNode = getRightChild(getParent(currentNode, index), index);
                    }
                    copyColor(getParent(currentNode, index), siblingNode, index);
                    makeBlack(getParent(currentNode, index), index);
                    makeBlack(getRightChild(siblingNode, index), index);
                    rotateLeft(getParent(currentNode, index), index);
                    parent = this.rootNode[index];
                }
            } else {
                Node siblingNode2 = getLeftChild(getParent(currentNode, index), index);
                if (isRed(siblingNode2, index)) {
                    makeBlack(siblingNode2, index);
                    makeRed(getParent(currentNode, index), index);
                    rotateRight(getParent(currentNode, index), index);
                    siblingNode2 = getLeftChild(getParent(currentNode, index), index);
                }
                if (isBlack(getRightChild(siblingNode2, index), index) && isBlack(getLeftChild(siblingNode2, index), index)) {
                    makeRed(siblingNode2, index);
                    parent = getParent(currentNode, index);
                } else {
                    if (isBlack(getLeftChild(siblingNode2, index), index)) {
                        makeBlack(getRightChild(siblingNode2, index), index);
                        makeRed(siblingNode2, index);
                        rotateLeft(siblingNode2, index);
                        siblingNode2 = getLeftChild(getParent(currentNode, index), index);
                    }
                    copyColor(getParent(currentNode, index), siblingNode2, index);
                    makeBlack(getParent(currentNode, index), index);
                    makeBlack(getLeftChild(siblingNode2, index), index);
                    rotateRight(getParent(currentNode, index), index);
                    parent = this.rootNode[index];
                }
            }
        }
        makeBlack(currentNode, index);
    }

    private void swapPosition(Node x, Node y, int index) {
        Node xFormerParent = x.getParent(index);
        Node xFormerLeftChild = x.getLeft(index);
        Node xFormerRightChild = x.getRight(index);
        Node yFormerParent = y.getParent(index);
        Node yFormerLeftChild = y.getLeft(index);
        Node yFormerRightChild = y.getRight(index);
        boolean xWasLeftChild = x.getParent(index) != null && x == x.getParent(index).getLeft(index);
        boolean yWasLeftChild = y.getParent(index) != null && y == y.getParent(index).getLeft(index);
        if (x == yFormerParent) {
            x.setParent(y, index);
            if (yWasLeftChild) {
                y.setLeft(x, index);
                y.setRight(xFormerRightChild, index);
            } else {
                y.setRight(x, index);
                y.setLeft(xFormerLeftChild, index);
            }
        } else {
            x.setParent(yFormerParent, index);
            if (yFormerParent != null) {
                if (yWasLeftChild) {
                    yFormerParent.setLeft(x, index);
                } else {
                    yFormerParent.setRight(x, index);
                }
            }
            y.setLeft(xFormerLeftChild, index);
            y.setRight(xFormerRightChild, index);
        }
        if (y == xFormerParent) {
            y.setParent(x, index);
            if (xWasLeftChild) {
                x.setLeft(y, index);
                x.setRight(yFormerRightChild, index);
            } else {
                x.setRight(y, index);
                x.setLeft(yFormerLeftChild, index);
            }
        } else {
            y.setParent(xFormerParent, index);
            if (xFormerParent != null) {
                if (xWasLeftChild) {
                    xFormerParent.setLeft(y, index);
                } else {
                    xFormerParent.setRight(y, index);
                }
            }
            x.setLeft(yFormerLeftChild, index);
            x.setRight(yFormerRightChild, index);
        }
        if (x.getLeft(index) != null) {
            x.getLeft(index).setParent(x, index);
        }
        if (x.getRight(index) != null) {
            x.getRight(index).setParent(x, index);
        }
        if (y.getLeft(index) != null) {
            y.getLeft(index).setParent(y, index);
        }
        if (y.getRight(index) != null) {
            y.getRight(index).setParent(y, index);
        }
        x.swapColors(y, index);
        if (this.rootNode[index] == x) {
            this.rootNode[index] = y;
        } else if (this.rootNode[index] == y) {
            this.rootNode[index] = x;
        }
    }

    private static void checkNonNullComparable(Object o, int index) {
        if (o == null) {
            throw new NullPointerException(new StringBuffer().append(dataName[index]).append(" cannot be null").toString());
        }
        if (!(o instanceof Comparable)) {
            throw new ClassCastException(new StringBuffer().append(dataName[index]).append(" must be Comparable").toString());
        }
    }

    private static void checkKey(Object key) {
        checkNonNullComparable(key, 0);
    }

    private static void checkValue(Object value) {
        checkNonNullComparable(value, 1);
    }

    private static void checkKeyAndValue(Object key, Object value) {
        checkKey(key);
        checkValue(value);
    }

    private void modify() {
        this.modifications++;
    }

    private void grow() {
        modify();
        this.nodeCount++;
    }

    private void shrink() {
        modify();
        this.nodeCount--;
    }

    private void insertValue(Node newNode) throws IllegalArgumentException {
        Node left = this.rootNode[1];
        while (true) {
            Node node = left;
            int cmp = compare(newNode.getData(1), node.getData(1));
            if (cmp == 0) {
                throw new IllegalArgumentException(new StringBuffer().append("Cannot store a duplicate value (\"").append(newNode.getData(1)).append("\") in this Map").toString());
            }
            if (cmp < 0) {
                if (node.getLeft(1) != null) {
                    left = node.getLeft(1);
                } else {
                    node.setLeft(newNode, 1);
                    newNode.setParent(node, 1);
                    doRedBlackInsert(newNode, 1);
                    return;
                }
            } else if (node.getRight(1) != null) {
                left = node.getRight(1);
            } else {
                node.setRight(newNode, 1);
                newNode.setParent(node, 1);
                doRedBlackInsert(newNode, 1);
                return;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.nodeCount;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) throws ClassCastException, NullPointerException {
        checkKey(key);
        return lookup((Comparable) key, 0) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object value) {
        checkValue(value);
        return lookup((Comparable) value, 1) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object key) throws ClassCastException, NullPointerException {
        return doGet((Comparable) key, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object key, Object value) throws IllegalArgumentException, ClassCastException, NullPointerException {
        checkKeyAndValue(key, value);
        Node node = this.rootNode[0];
        if (node == null) {
            Node root = new Node((Comparable) key, (Comparable) value);
            this.rootNode[0] = root;
            this.rootNode[1] = root;
            grow();
            return null;
        }
        while (true) {
            int cmp = compare((Comparable) key, node.getData(0));
            if (cmp == 0) {
                throw new IllegalArgumentException(new StringBuffer().append("Cannot store a duplicate key (\"").append(key).append("\") in this Map").toString());
            }
            if (cmp < 0) {
                if (node.getLeft(0) == null) {
                    Node newNode = new Node((Comparable) key, (Comparable) value);
                    insertValue(newNode);
                    node.setLeft(newNode, 0);
                    newNode.setParent(node, 0);
                    doRedBlackInsert(newNode, 0);
                    grow();
                    return null;
                }
                node = node.getLeft(0);
            } else {
                if (node.getRight(0) == null) {
                    Node newNode2 = new Node((Comparable) key, (Comparable) value);
                    insertValue(newNode2);
                    node.setRight(newNode2, 0);
                    newNode2.setParent(node, 0);
                    doRedBlackInsert(newNode2, 0);
                    grow();
                    return null;
                }
                node = node.getRight(0);
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object key) {
        return doRemove((Comparable) key, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        modify();
        this.nodeCount = 0;
        this.rootNode[0] = null;
        this.rootNode[1] = null;
    }

    /* renamed from: org.apache.commons.collections.DoubleOrderedMap$4 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/DoubleOrderedMap$4.class */
    class C01904 extends AbstractSet {
        private final DoubleOrderedMap this$0;

        C01904(DoubleOrderedMap doubleOrderedMap) {
            this.this$0 = doubleOrderedMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new DoubleOrderedMapIterator(this, 0) { // from class: org.apache.commons.collections.DoubleOrderedMap.4.1
                private final C01904 this$1;

                {
                    DoubleOrderedMap doubleOrderedMap = this.this$0;
                    this.this$1 = this;
                }

                @Override // org.apache.commons.collections.DoubleOrderedMap.DoubleOrderedMapIterator
                protected Object doGetNext() {
                    return this.lastReturnedNode.getData(0);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            return this.this$0.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            int oldNodeCount = this.this$0.nodeCount;
            this.this$0.remove(o);
            return this.this$0.nodeCount != oldNodeCount;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.this$0.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        if (this.setOfKeys[0] == null) {
            this.setOfKeys[0] = new C01904(this);
        }
        return this.setOfKeys[0];
    }

    /* renamed from: org.apache.commons.collections.DoubleOrderedMap$5 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/DoubleOrderedMap$5.class */
    class C01915 extends AbstractCollection {
        private final DoubleOrderedMap this$0;

        C01915(DoubleOrderedMap doubleOrderedMap) {
            this.this$0 = doubleOrderedMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new DoubleOrderedMapIterator(this, 0) { // from class: org.apache.commons.collections.DoubleOrderedMap.5.1
                private final C01915 this$1;

                {
                    DoubleOrderedMap doubleOrderedMap = this.this$0;
                    this.this$1 = this;
                }

                @Override // org.apache.commons.collections.DoubleOrderedMap.DoubleOrderedMapIterator
                protected Object doGetNext() {
                    return this.lastReturnedNode.getData(1);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.this$0.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object o) {
            return this.this$0.containsValue(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object o) {
            int oldNodeCount = this.this$0.nodeCount;
            this.this$0.removeValue(o);
            return this.this$0.nodeCount != oldNodeCount;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection c) {
            boolean modified = false;
            Iterator iter = c.iterator();
            while (iter.hasNext()) {
                if (this.this$0.removeValue(iter.next()) != null) {
                    modified = true;
                }
            }
            return modified;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.this$0.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        if (this.collectionOfValues[0] == null) {
            this.collectionOfValues[0] = new C01915(this);
        }
        return this.collectionOfValues[0];
    }

    /* renamed from: org.apache.commons.collections.DoubleOrderedMap$6 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/DoubleOrderedMap$6.class */
    class C01926 extends AbstractSet {
        private final DoubleOrderedMap this$0;

        C01926(DoubleOrderedMap doubleOrderedMap) {
            this.this$0 = doubleOrderedMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new DoubleOrderedMapIterator(this, 0) { // from class: org.apache.commons.collections.DoubleOrderedMap.6.1
                private final C01926 this$1;

                {
                    DoubleOrderedMap doubleOrderedMap = this.this$0;
                    this.this$1 = this;
                }

                @Override // org.apache.commons.collections.DoubleOrderedMap.DoubleOrderedMapIterator
                protected Object doGetNext() {
                    return this.lastReturnedNode;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o;
            Object value = entry.getValue();
            Node node = this.this$0.lookup((Comparable) entry.getKey(), 0);
            return node != null && node.getData(1).equals(value);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o;
            Object value = entry.getValue();
            Node node = this.this$0.lookup((Comparable) entry.getKey(), 0);
            if (node != null && node.getData(1).equals(value)) {
                this.this$0.doRedBlackDelete(node);
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.this$0.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.setOfEntries[0] == null) {
            this.setOfEntries[0] = new C01926(this);
        }
        return this.setOfEntries[0];
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/DoubleOrderedMap$DoubleOrderedMapIterator.class */
    private abstract class DoubleOrderedMapIterator implements Iterator {
        private int expectedModifications;
        protected Node lastReturnedNode = null;
        private Node nextNode;
        private int iteratorType;
        private final DoubleOrderedMap this$0;

        protected abstract Object doGetNext();

        DoubleOrderedMapIterator(DoubleOrderedMap doubleOrderedMap, int type) {
            this.this$0 = doubleOrderedMap;
            this.iteratorType = type;
            this.expectedModifications = doubleOrderedMap.modifications;
            this.nextNode = DoubleOrderedMap.leastNode(doubleOrderedMap.rootNode[this.iteratorType], this.iteratorType);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.nextNode != null;
        }

        @Override // java.util.Iterator
        public final Object next() throws NoSuchElementException, ConcurrentModificationException {
            if (this.nextNode != null) {
                if (this.this$0.modifications != this.expectedModifications) {
                    throw new ConcurrentModificationException();
                }
                this.lastReturnedNode = this.nextNode;
                this.nextNode = this.this$0.nextGreater(this.nextNode, this.iteratorType);
                return doGetNext();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() throws IllegalStateException, ConcurrentModificationException {
            if (this.lastReturnedNode != null) {
                if (this.this$0.modifications == this.expectedModifications) {
                    this.this$0.doRedBlackDelete(this.lastReturnedNode);
                    this.expectedModifications++;
                    this.lastReturnedNode = null;
                    return;
                }
                throw new ConcurrentModificationException();
            }
            throw new IllegalStateException();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/DoubleOrderedMap$Node.class */
    private static final class Node implements Map.Entry, KeyValue {
        private Comparable[] data;
        private int hashcodeValue;
        private Node[] leftNode = {null, null};
        private Node[] rightNode = {null, null};
        private Node[] parentNode = {null, null};
        private boolean[] blackColor = {true, true};
        private boolean calculatedHashCode = false;

        Node(Comparable key, Comparable value) {
            this.data = new Comparable[]{key, value};
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Comparable getData(int index) {
            return this.data[index];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLeft(Node node, int index) {
            this.leftNode[index] = node;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Node getLeft(int index) {
            return this.leftNode[index];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRight(Node node, int index) {
            this.rightNode[index] = node;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Node getRight(int index) {
            return this.rightNode[index];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setParent(Node node, int index) {
            this.parentNode[index] = node;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Node getParent(int index) {
            return this.parentNode[index];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void swapColors(Node node, int index) {
            boolean[] zArr = this.blackColor;
            zArr[index] = zArr[index] ^ node.blackColor[index];
            boolean[] zArr2 = node.blackColor;
            zArr2[index] = zArr2[index] ^ this.blackColor[index];
            boolean[] zArr3 = this.blackColor;
            zArr3[index] = zArr3[index] ^ node.blackColor[index];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isBlack(int index) {
            return this.blackColor[index];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isRed(int index) {
            return !this.blackColor[index];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBlack(int index) {
            this.blackColor[index] = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRed(int index) {
            this.blackColor[index] = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void copyColor(Node node, int index) {
            this.blackColor[index] = node.blackColor[index];
        }

        @Override // java.util.Map.Entry, org.apache.commons.collections.KeyValue
        public Object getKey() {
            return this.data[0];
        }

        @Override // java.util.Map.Entry, org.apache.commons.collections.KeyValue
        public Object getValue() {
            return this.data[1];
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object ignored) throws UnsupportedOperationException {
            throw new UnsupportedOperationException("Map.Entry.setValue is not supported");
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry e = (Map.Entry) o;
            return this.data[0].equals(e.getKey()) && this.data[1].equals(e.getValue());
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.calculatedHashCode) {
                this.hashcodeValue = this.data[0].hashCode() ^ this.data[1].hashCode();
                this.calculatedHashCode = true;
            }
            return this.hashcodeValue;
        }
    }
}
