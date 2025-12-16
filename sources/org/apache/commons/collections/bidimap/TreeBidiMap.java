package org.apache.commons.collections.bidimap;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.apache.commons.collections.BidiMap;
import org.apache.commons.collections.KeyValue;
import org.apache.commons.collections.MapIterator;
import org.apache.commons.collections.OrderedBidiMap;
import org.apache.commons.collections.OrderedIterator;
import org.apache.commons.collections.OrderedMapIterator;
import org.apache.commons.collections.iterators.EmptyOrderedMapIterator;
import org.apache.commons.collections.keyvalue.UnmodifiableMapEntry;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/bidimap/TreeBidiMap.class */
public class TreeBidiMap implements OrderedBidiMap {
    private static final int KEY = 0;
    private static final int VALUE = 1;
    private static final int MAPENTRY = 2;
    private static final int INVERSEMAPENTRY = 3;
    private static final int SUM_OF_INDICES = 1;
    private static final int FIRST_INDEX = 0;
    private static final int NUMBER_OF_INDICES = 2;
    private static final String[] dataName = {"key", "value"};
    private Node[] rootNode;
    private int nodeCount;
    private int modifications;
    private Set keySet;
    private Set valuesSet;
    private Set entrySet;
    private Inverse inverse;

    public TreeBidiMap() {
        this.rootNode = new Node[2];
        this.nodeCount = 0;
        this.modifications = 0;
        this.inverse = null;
    }

    public TreeBidiMap(Map map) {
        this.rootNode = new Node[2];
        this.nodeCount = 0;
        this.modifications = 0;
        this.inverse = null;
        putAll(map);
    }

    @Override // java.util.Map
    public int size() {
        return this.nodeCount;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.nodeCount == 0;
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        checkKey(key);
        return lookup((Comparable) key, 0) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        checkValue(value);
        return lookup((Comparable) value, 1) != null;
    }

    @Override // java.util.Map
    public Object get(Object key) {
        return doGet((Comparable) key, 0);
    }

    @Override // org.apache.commons.collections.BidiMap, java.util.Map
    public Object put(Object key, Object value) {
        return doPut((Comparable) key, (Comparable) value, 0);
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Object remove(Object key) {
        return doRemove((Comparable) key, 0);
    }

    @Override // java.util.Map
    public void clear() {
        modify();
        this.nodeCount = 0;
        this.rootNode[0] = null;
        this.rootNode[1] = null;
    }

    @Override // org.apache.commons.collections.BidiMap
    public Object getKey(Object value) {
        return doGet((Comparable) value, 1);
    }

    @Override // org.apache.commons.collections.BidiMap
    public Object removeValue(Object value) {
        return doRemove((Comparable) value, 1);
    }

    @Override // org.apache.commons.collections.OrderedMap
    public Object firstKey() {
        if (this.nodeCount == 0) {
            throw new NoSuchElementException("Map is empty");
        }
        return leastNode(this.rootNode[0], 0).getKey();
    }

    @Override // org.apache.commons.collections.OrderedMap
    public Object lastKey() {
        if (this.nodeCount == 0) {
            throw new NoSuchElementException("Map is empty");
        }
        return greatestNode(this.rootNode[0], 0).getKey();
    }

    @Override // org.apache.commons.collections.OrderedMap
    public Object nextKey(Object key) {
        checkKey(key);
        Node node = nextGreater(lookup((Comparable) key, 0), 0);
        if (node == null) {
            return null;
        }
        return node.getKey();
    }

    @Override // org.apache.commons.collections.OrderedMap
    public Object previousKey(Object key) {
        checkKey(key);
        Node node = nextSmaller(lookup((Comparable) key, 0), 0);
        if (node == null) {
            return null;
        }
        return node.getKey();
    }

    @Override // java.util.Map
    public Set keySet() {
        if (this.keySet == null) {
            this.keySet = new View(this, 0, 0);
        }
        return this.keySet;
    }

    @Override // java.util.Map
    public Collection values() {
        if (this.valuesSet == null) {
            this.valuesSet = new View(this, 0, 1);
        }
        return this.valuesSet;
    }

    @Override // java.util.Map
    public Set entrySet() {
        if (this.entrySet == null) {
            this.entrySet = new EntryView(this, 0, 2);
        }
        return this.entrySet;
    }

    @Override // org.apache.commons.collections.BidiMap, org.apache.commons.collections.IterableMap
    public MapIterator mapIterator() {
        if (isEmpty()) {
            return EmptyOrderedMapIterator.INSTANCE;
        }
        return new ViewMapIterator(this, 0);
    }

    @Override // org.apache.commons.collections.OrderedMap
    public OrderedMapIterator orderedMapIterator() {
        if (isEmpty()) {
            return EmptyOrderedMapIterator.INSTANCE;
        }
        return new ViewMapIterator(this, 0);
    }

    @Override // org.apache.commons.collections.OrderedBidiMap, org.apache.commons.collections.BidiMap
    public BidiMap inverseBidiMap() {
        return inverseOrderedBidiMap();
    }

    @Override // org.apache.commons.collections.OrderedBidiMap
    public OrderedBidiMap inverseOrderedBidiMap() {
        if (this.inverse == null) {
            this.inverse = new Inverse(this);
        }
        return this.inverse;
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return doEquals(obj, 0);
    }

    @Override // java.util.Map
    public int hashCode() {
        return doHashCode(0);
    }

    public String toString() {
        return doToString(0);
    }

    private Object doGet(Comparable obj, int index) {
        checkNonNullComparable(obj, index);
        Node node = lookup(obj, index);
        if (node == null) {
            return null;
        }
        return node.getData(oppositeIndex(index));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object doPut(Comparable key, Comparable value, int index) throws IllegalArgumentException {
        checkKeyAndValue(key, value);
        Object prev = index == 0 ? doGet(key, 0) : doGet(value, 1);
        doRemove(key, 0);
        doRemove(value, 1);
        Node node = this.rootNode[0];
        if (node != null) {
            while (true) {
                int cmp = compare(key, node.getData(0));
                if (cmp == 0) {
                    throw new IllegalArgumentException(new StringBuffer().append("Cannot store a duplicate key (\"").append(key).append("\") in this Map").toString());
                }
                if (cmp < 0) {
                    if (node.getLeft(0) == null) {
                        Node newNode = new Node(key, value);
                        insertValue(newNode);
                        node.setLeft(newNode, 0);
                        newNode.setParent(node, 0);
                        doRedBlackInsert(newNode, 0);
                        grow();
                        break;
                    }
                    node = node.getLeft(0);
                } else {
                    if (node.getRight(0) == null) {
                        Node newNode2 = new Node(key, value);
                        insertValue(newNode2);
                        node.setRight(newNode2, 0);
                        newNode2.setParent(node, 0);
                        doRedBlackInsert(newNode2, 0);
                        grow();
                        break;
                    }
                    node = node.getRight(0);
                }
            }
        } else {
            Node root = new Node(key, value);
            this.rootNode[0] = root;
            this.rootNode[1] = root;
            grow();
        }
        return prev;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object doRemove(Comparable o, int index) {
        Node node = lookup(o, index);
        Object rval = null;
        if (node != null) {
            rval = node.getData(oppositeIndex(index));
            doRedBlackDelete(node);
        }
        return rval;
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

    /* JADX INFO: Access modifiers changed from: private */
    public Node nextSmaller(Node node, int index) {
        Node rval;
        if (node == null) {
            rval = null;
        } else if (node.getLeft(index) != null) {
            rval = greatestNode(node.getLeft(index), index);
        } else {
            Node parent = node.getParent(index);
            Node child = node;
            while (parent != null && child == parent.getLeft(index)) {
                child = parent;
                parent = parent.getParent(index);
            }
            rval = parent;
        }
        return rval;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int oppositeIndex(int index) {
        return 1 - index;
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
    public static Node greatestNode(Node node, int index) {
        Node rval = node;
        if (rval != null) {
            while (rval.getRight(index) != null) {
                rval = rval.getRight(index);
            }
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

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkNonNullComparable(Object o, int index) {
        if (o == null) {
            throw new NullPointerException(new StringBuffer().append(dataName[index]).append(" cannot be null").toString());
        }
        if (!(o instanceof Comparable)) {
            throw new ClassCastException(new StringBuffer().append(dataName[index]).append(" must be Comparable").toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkKey(Object key) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public boolean doEquals(Object obj, int type) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map other = (Map) obj;
        if (other.size() != size()) {
            return false;
        }
        if (this.nodeCount > 0) {
            try {
                MapIterator it = new ViewMapIterator(this, type);
                while (it.hasNext()) {
                    Object key = it.next();
                    Object value = it.getValue();
                    if (!value.equals(other.get(key))) {
                        return false;
                    }
                }
                return true;
            } catch (ClassCastException e) {
                return false;
            } catch (NullPointerException e2) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int doHashCode(int type) {
        int total = 0;
        if (this.nodeCount > 0) {
            MapIterator it = new ViewMapIterator(this, type);
            while (it.hasNext()) {
                Object key = it.next();
                Object value = it.getValue();
                total += key.hashCode() ^ value.hashCode();
            }
        }
        return total;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String doToString(int type) {
        if (this.nodeCount == 0) {
            return "{}";
        }
        StringBuffer buf = new StringBuffer(this.nodeCount * 32);
        buf.append('{');
        MapIterator it = new ViewMapIterator(this, type);
        boolean hasNext = it.hasNext();
        while (hasNext) {
            Object key = it.next();
            Object value = it.getValue();
            buf.append(key == this ? "(this Map)" : key).append('=').append(value == this ? "(this Map)" : value);
            hasNext = it.hasNext();
            if (hasNext) {
                buf.append(", ");
            }
        }
        buf.append('}');
        return buf.toString();
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/bidimap/TreeBidiMap$View.class */
    static class View extends AbstractSet {
        protected final TreeBidiMap main;
        protected final int orderType;
        protected final int dataType;

        View(TreeBidiMap main, int orderType, int dataType) {
            this.main = main;
            this.orderType = orderType;
            this.dataType = dataType;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new ViewIterator(this.main, this.orderType, this.dataType);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.main.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            TreeBidiMap.checkNonNullComparable(obj, this.dataType);
            return this.main.lookup((Comparable) obj, this.dataType) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return this.main.doRemove((Comparable) obj, this.dataType) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.main.clear();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/bidimap/TreeBidiMap$ViewIterator.class */
    static class ViewIterator implements OrderedIterator {
        protected final TreeBidiMap main;
        protected final int orderType;
        protected final int dataType;
        protected Node nextNode;
        private int expectedModifications;
        protected Node lastReturnedNode = null;
        protected Node previousNode = null;

        ViewIterator(TreeBidiMap main, int orderType, int dataType) {
            this.main = main;
            this.orderType = orderType;
            this.dataType = dataType;
            this.expectedModifications = main.modifications;
            this.nextNode = TreeBidiMap.leastNode(main.rootNode[orderType], orderType);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.nextNode != null;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.nextNode != null) {
                if (this.main.modifications != this.expectedModifications) {
                    throw new ConcurrentModificationException();
                }
                this.lastReturnedNode = this.nextNode;
                this.previousNode = this.nextNode;
                this.nextNode = this.main.nextGreater(this.nextNode, this.orderType);
                return doGetData();
            }
            throw new NoSuchElementException();
        }

        @Override // org.apache.commons.collections.OrderedIterator
        public boolean hasPrevious() {
            return this.previousNode != null;
        }

        @Override // org.apache.commons.collections.OrderedIterator
        public Object previous() {
            if (this.previousNode != null) {
                if (this.main.modifications != this.expectedModifications) {
                    throw new ConcurrentModificationException();
                }
                this.nextNode = this.lastReturnedNode;
                if (this.nextNode == null) {
                    this.nextNode = this.main.nextGreater(this.previousNode, this.orderType);
                }
                this.lastReturnedNode = this.previousNode;
                this.previousNode = this.main.nextSmaller(this.previousNode, this.orderType);
                return doGetData();
            }
            throw new NoSuchElementException();
        }

        protected Object doGetData() {
            switch (this.dataType) {
                case 0:
                    return this.lastReturnedNode.getKey();
                case 1:
                    return this.lastReturnedNode.getValue();
                case 2:
                    return this.lastReturnedNode;
                case 3:
                    return new UnmodifiableMapEntry(this.lastReturnedNode.getValue(), this.lastReturnedNode.getKey());
                default:
                    return null;
            }
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (this.lastReturnedNode != null) {
                if (this.main.modifications == this.expectedModifications) {
                    this.main.doRedBlackDelete(this.lastReturnedNode);
                    this.expectedModifications++;
                    this.lastReturnedNode = null;
                    if (this.nextNode == null) {
                        this.previousNode = TreeBidiMap.greatestNode(this.main.rootNode[this.orderType], this.orderType);
                        return;
                    } else {
                        this.previousNode = this.main.nextSmaller(this.nextNode, this.orderType);
                        return;
                    }
                }
                throw new ConcurrentModificationException();
            }
            throw new IllegalStateException();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/bidimap/TreeBidiMap$ViewMapIterator.class */
    static class ViewMapIterator extends ViewIterator implements OrderedMapIterator {
        private final int oppositeType;

        ViewMapIterator(TreeBidiMap main, int orderType) {
            super(main, orderType, orderType);
            this.oppositeType = TreeBidiMap.oppositeIndex(this.dataType);
        }

        @Override // org.apache.commons.collections.MapIterator
        public Object getKey() {
            if (this.lastReturnedNode == null) {
                throw new IllegalStateException("Iterator getKey() can only be called after next() and before remove()");
            }
            return this.lastReturnedNode.getData(this.dataType);
        }

        @Override // org.apache.commons.collections.MapIterator
        public Object getValue() {
            if (this.lastReturnedNode == null) {
                throw new IllegalStateException("Iterator getValue() can only be called after next() and before remove()");
            }
            return this.lastReturnedNode.getData(this.oppositeType);
        }

        @Override // org.apache.commons.collections.MapIterator
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException();
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/bidimap/TreeBidiMap$EntryView.class */
    static class EntryView extends View {
        private final int oppositeType;

        EntryView(TreeBidiMap main, int orderType, int dataType) {
            super(main, orderType, dataType);
            this.oppositeType = TreeBidiMap.oppositeIndex(orderType);
        }

        @Override // org.apache.commons.collections.bidimap.TreeBidiMap.View, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object value = entry.getValue();
            Node node = this.main.lookup((Comparable) entry.getKey(), this.orderType);
            return node != null && node.getData(this.oppositeType).equals(value);
        }

        @Override // org.apache.commons.collections.bidimap.TreeBidiMap.View, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object value = entry.getValue();
            Node node = this.main.lookup((Comparable) entry.getKey(), this.orderType);
            if (node != null && node.getData(this.oppositeType).equals(value)) {
                this.main.doRedBlackDelete(node);
                return true;
            }
            return false;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/bidimap/TreeBidiMap$Node.class */
    static class Node implements Map.Entry, KeyValue {
        private Comparable[] data;
        private int hashcodeValue;
        private Node[] leftNode = new Node[2];
        private Node[] rightNode = new Node[2];
        private Node[] parentNode = new Node[2];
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
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry e = (Map.Entry) obj;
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

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/bidimap/TreeBidiMap$Inverse.class */
    static class Inverse implements OrderedBidiMap {
        private final TreeBidiMap main;
        private Set keySet;
        private Set valuesSet;
        private Set entrySet;

        Inverse(TreeBidiMap main) {
            this.main = main;
        }

        @Override // java.util.Map
        public int size() {
            return this.main.size();
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.main.isEmpty();
        }

        @Override // java.util.Map
        public Object get(Object key) {
            return this.main.getKey(key);
        }

        @Override // org.apache.commons.collections.BidiMap
        public Object getKey(Object value) {
            return this.main.get(value);
        }

        @Override // java.util.Map
        public boolean containsKey(Object key) {
            return this.main.containsValue(key);
        }

        @Override // java.util.Map
        public boolean containsValue(Object value) {
            return this.main.containsKey(value);
        }

        @Override // org.apache.commons.collections.OrderedMap
        public Object firstKey() {
            if (this.main.nodeCount != 0) {
                return TreeBidiMap.leastNode(this.main.rootNode[1], 1).getValue();
            }
            throw new NoSuchElementException("Map is empty");
        }

        @Override // org.apache.commons.collections.OrderedMap
        public Object lastKey() {
            if (this.main.nodeCount != 0) {
                return TreeBidiMap.greatestNode(this.main.rootNode[1], 1).getValue();
            }
            throw new NoSuchElementException("Map is empty");
        }

        @Override // org.apache.commons.collections.OrderedMap
        public Object nextKey(Object key) {
            TreeBidiMap.checkKey(key);
            Node node = this.main.nextGreater(this.main.lookup((Comparable) key, 1), 1);
            if (node == null) {
                return null;
            }
            return node.getValue();
        }

        @Override // org.apache.commons.collections.OrderedMap
        public Object previousKey(Object key) {
            TreeBidiMap.checkKey(key);
            Node node = this.main.nextSmaller(this.main.lookup((Comparable) key, 1), 1);
            if (node == null) {
                return null;
            }
            return node.getValue();
        }

        @Override // org.apache.commons.collections.BidiMap, java.util.Map
        public Object put(Object key, Object value) {
            return this.main.doPut((Comparable) value, (Comparable) key, 1);
        }

        @Override // java.util.Map
        public void putAll(Map map) {
            for (Map.Entry entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
        }

        @Override // java.util.Map
        public Object remove(Object key) {
            return this.main.removeValue(key);
        }

        @Override // org.apache.commons.collections.BidiMap
        public Object removeValue(Object value) {
            return this.main.remove(value);
        }

        @Override // java.util.Map
        public void clear() {
            this.main.clear();
        }

        @Override // java.util.Map
        public Set keySet() {
            if (this.keySet == null) {
                this.keySet = new View(this.main, 1, 1);
            }
            return this.keySet;
        }

        @Override // java.util.Map
        public Collection values() {
            if (this.valuesSet == null) {
                this.valuesSet = new View(this.main, 1, 0);
            }
            return this.valuesSet;
        }

        @Override // java.util.Map
        public Set entrySet() {
            if (this.entrySet == null) {
                return new EntryView(this.main, 1, 3);
            }
            return this.entrySet;
        }

        @Override // org.apache.commons.collections.BidiMap, org.apache.commons.collections.IterableMap
        public MapIterator mapIterator() {
            if (isEmpty()) {
                return EmptyOrderedMapIterator.INSTANCE;
            }
            return new ViewMapIterator(this.main, 1);
        }

        @Override // org.apache.commons.collections.OrderedMap
        public OrderedMapIterator orderedMapIterator() {
            if (isEmpty()) {
                return EmptyOrderedMapIterator.INSTANCE;
            }
            return new ViewMapIterator(this.main, 1);
        }

        @Override // org.apache.commons.collections.OrderedBidiMap, org.apache.commons.collections.BidiMap
        public BidiMap inverseBidiMap() {
            return this.main;
        }

        @Override // org.apache.commons.collections.OrderedBidiMap
        public OrderedBidiMap inverseOrderedBidiMap() {
            return this.main;
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            return this.main.doEquals(obj, 1);
        }

        @Override // java.util.Map
        public int hashCode() {
            return this.main.doHashCode(1);
        }

        public String toString() {
            return this.main.doToString(1);
        }
    }
}
