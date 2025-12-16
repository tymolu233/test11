package org.apache.commons.collections.collection;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/collection/AbstractSerializableCollectionDecorator.class */
public abstract class AbstractSerializableCollectionDecorator extends AbstractCollectionDecorator implements Serializable {
    private static final long serialVersionUID = 6249888059822088500L;

    protected AbstractSerializableCollectionDecorator(Collection coll) {
        super(coll);
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        out.writeObject(this.collection);
    }

    private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
        in.defaultReadObject();
        this.collection = (Collection) in.readObject();
    }
}
