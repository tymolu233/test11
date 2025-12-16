package org.apache.tomcat.util.bcel.classfile;

import java.io.DataInput;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/util/bcel/classfile/ConstantLong.class */
public final class ConstantLong extends Constant {
    private final long bytes;

    ConstantLong(DataInput input) throws IOException {
        super((byte) 5);
        this.bytes = input.readLong();
    }

    public long getBytes() {
        return this.bytes;
    }
}
