package org.apache.shiro.p006io;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/io/DefaultSerializer.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-lang-1.13.0.jar:org/apache/shiro/io/DefaultSerializer.class */
public class DefaultSerializer<T> implements Serializer<T> {
    @Override // org.apache.shiro.p006io.Serializer
    public byte[] serialize(T o) throws SerializationException, IOException {
        if (o == null) {
            throw new IllegalArgumentException("argument cannot be null.");
        }
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        BufferedOutputStream bos = new BufferedOutputStream(baos);
        try {
            ObjectOutputStream oos = new ObjectOutputStream(bos);
            oos.writeObject(o);
            oos.close();
            return baos.toByteArray();
        } catch (IOException e) {
            String msg = "Unable to serialize object [" + o + "].  In order for the DefaultSerializer to serialize this object, the [" + o.getClass().getName() + "] class must implement java.io.Serializable.";
            throw new SerializationException(msg, e);
        }
    }

    @Override // org.apache.shiro.p006io.Serializer
    public T deserialize(byte[] bArr) throws SerializationException, IOException {
        if (bArr == null) {
            throw new IllegalArgumentException("argument cannot be null.");
        }
        try {
            ClassResolvingObjectInputStream classResolvingObjectInputStream = new ClassResolvingObjectInputStream(new BufferedInputStream(new ByteArrayInputStream(bArr)));
            T t = (T) classResolvingObjectInputStream.readObject();
            classResolvingObjectInputStream.close();
            return t;
        } catch (Exception e) {
            throw new SerializationException("Unable to deserialize argument byte array.", e);
        }
    }
}
