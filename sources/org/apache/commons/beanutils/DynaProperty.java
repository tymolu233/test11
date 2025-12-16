package org.apache.commons.beanutils;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import java.util.List;
import java.util.Map;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/DynaProperty.class */
public class DynaProperty implements Serializable {
    private static final int BOOLEAN_TYPE = 1;
    private static final int BYTE_TYPE = 2;
    private static final int CHAR_TYPE = 3;
    private static final int DOUBLE_TYPE = 4;
    private static final int FLOAT_TYPE = 5;
    private static final int INT_TYPE = 6;
    private static final int LONG_TYPE = 7;
    private static final int SHORT_TYPE = 8;
    protected String name;
    protected transient Class<?> type;
    protected transient Class<?> contentType;

    public DynaProperty(String name) {
        this(name, Object.class);
    }

    public DynaProperty(String name, Class<?> type) {
        this.name = null;
        this.type = null;
        this.name = name;
        this.type = type;
        if (type != null && type.isArray()) {
            this.contentType = type.getComponentType();
        }
    }

    public DynaProperty(String name, Class<?> type, Class<?> contentType) {
        this.name = null;
        this.type = null;
        this.name = name;
        this.type = type;
        this.contentType = contentType;
    }

    public String getName() {
        return this.name;
    }

    public Class<?> getType() {
        return this.type;
    }

    public Class<?> getContentType() {
        return this.contentType;
    }

    public boolean isIndexed() {
        if (this.type == null) {
            return false;
        }
        if (this.type.isArray() || List.class.isAssignableFrom(this.type)) {
            return true;
        }
        return false;
    }

    public boolean isMapped() {
        if (this.type == null) {
            return false;
        }
        return Map.class.isAssignableFrom(this.type);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            r0 = 0
            r5 = r0
            r0 = r4
            r1 = r3
            if (r0 != r1) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            r5 = r0
            r0 = r5
            if (r0 != 0) goto L80
            r0 = r4
            boolean r0 = r0 instanceof org.apache.commons.beanutils.DynaProperty
            if (r0 == 0) goto L80
            r0 = r4
            org.apache.commons.beanutils.DynaProperty r0 = (org.apache.commons.beanutils.DynaProperty) r0
            r6 = r0
            r0 = r3
            java.lang.String r0 = r0.name
            if (r0 != 0) goto L2e
            r0 = r6
            java.lang.String r0 = r0.name
            if (r0 != 0) goto L7e
            goto L3c
        L2e:
            r0 = r3
            java.lang.String r0 = r0.name
            r1 = r6
            java.lang.String r1 = r1.name
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L7e
        L3c:
            r0 = r3
            java.lang.Class<?> r0 = r0.type
            if (r0 != 0) goto L4d
            r0 = r6
            java.lang.Class<?> r0 = r0.type
            if (r0 != 0) goto L7e
            goto L5b
        L4d:
            r0 = r3
            java.lang.Class<?> r0 = r0.type
            r1 = r6
            java.lang.Class<?> r1 = r1.type
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L7e
        L5b:
            r0 = r3
            java.lang.Class<?> r0 = r0.contentType
            if (r0 != 0) goto L6c
            r0 = r6
            java.lang.Class<?> r0 = r0.contentType
            if (r0 != 0) goto L7e
            goto L7a
        L6c:
            r0 = r3
            java.lang.Class<?> r0 = r0.contentType
            r1 = r6
            java.lang.Class<?> r1 = r1.contentType
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L7e
        L7a:
            r0 = 1
            goto L7f
        L7e:
            r0 = 0
        L7f:
            r5 = r0
        L80:
            r0 = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.beanutils.DynaProperty.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int result = (1 * 31) + (this.name == null ? 0 : this.name.hashCode());
        return (((result * 31) + (this.type == null ? 0 : this.type.hashCode())) * 31) + (this.contentType == null ? 0 : this.contentType.hashCode());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DynaProperty[name=");
        sb.append(this.name);
        sb.append(",type=");
        sb.append(this.type);
        if (isMapped() || isIndexed()) {
            sb.append(" <").append(this.contentType).append(">");
        }
        sb.append("]");
        return sb.toString();
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        writeAnyClass(this.type, out);
        if (isMapped() || isIndexed()) {
            writeAnyClass(this.contentType, out);
        }
        out.defaultWriteObject();
    }

    private void writeAnyClass(Class<?> clazz, ObjectOutputStream out) throws IOException {
        int primitiveType = 0;
        if (Boolean.TYPE.equals(clazz)) {
            primitiveType = 1;
        } else if (Byte.TYPE.equals(clazz)) {
            primitiveType = 2;
        } else if (Character.TYPE.equals(clazz)) {
            primitiveType = 3;
        } else if (Double.TYPE.equals(clazz)) {
            primitiveType = 4;
        } else if (Float.TYPE.equals(clazz)) {
            primitiveType = 5;
        } else if (Integer.TYPE.equals(clazz)) {
            primitiveType = 6;
        } else if (Long.TYPE.equals(clazz)) {
            primitiveType = 7;
        } else if (Short.TYPE.equals(clazz)) {
            primitiveType = 8;
        }
        if (primitiveType == 0) {
            out.writeBoolean(false);
            out.writeObject(clazz);
        } else {
            out.writeBoolean(true);
            out.writeInt(primitiveType);
        }
    }

    private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
        this.type = readAnyClass(in);
        if (isMapped() || isIndexed()) {
            this.contentType = readAnyClass(in);
        }
        in.defaultReadObject();
    }

    private Class<?> readAnyClass(ObjectInputStream in) throws IOException, ClassNotFoundException {
        if (in.readBoolean()) {
            switch (in.readInt()) {
                case 1:
                    return Boolean.TYPE;
                case 2:
                    return Byte.TYPE;
                case 3:
                    return Character.TYPE;
                case 4:
                    return Double.TYPE;
                case 5:
                    return Float.TYPE;
                case 6:
                    return Integer.TYPE;
                case 7:
                    return Long.TYPE;
                case 8:
                    return Short.TYPE;
                default:
                    throw new StreamCorruptedException("Invalid primitive type. Check version of beanutils used to serialize is compatible.");
            }
        }
        return (Class) in.readObject();
    }
}
