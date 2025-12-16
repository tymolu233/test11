package org.apache.tomcat.util.bcel.classfile;

import java.io.DataInput;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/util/bcel/classfile/ConstantClass.class */
public final class ConstantClass extends Constant {
    private final int nameIndex;

    ConstantClass(DataInput dataInput) throws IOException {
        super((byte) 7);
        this.nameIndex = dataInput.readUnsignedShort();
    }

    public int getNameIndex() {
        return this.nameIndex;
    }
}
