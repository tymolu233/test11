package org.apache.tomcat.util.bcel.classfile;

import java.io.DataInput;
import java.io.IOException;
import org.apache.tomcat.util.bcel.Const;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/util/bcel/classfile/ConstantPool.class */
public class ConstantPool {
    private final Constant[] constantPool;

    ConstantPool(DataInput input) throws ClassFormatException, IOException {
        byte tag;
        int constant_pool_count = input.readUnsignedShort();
        this.constantPool = new Constant[constant_pool_count];
        int i = 1;
        while (i < constant_pool_count) {
            this.constantPool[i] = Constant.readConstant(input);
            if (this.constantPool[i] != null && ((tag = this.constantPool[i].getTag()) == 6 || tag == 5)) {
                i++;
            }
            i++;
        }
    }

    public Constant getConstant(int index) {
        if (index >= this.constantPool.length || index < 0) {
            throw new ClassFormatException("Invalid constant pool reference: " + index + ". Constant pool size is: " + this.constantPool.length);
        }
        return this.constantPool[index];
    }

    public Constant getConstant(int index, byte tag) throws ClassFormatException {
        Constant c = getConstant(index);
        if (c == null) {
            throw new ClassFormatException("Constant pool at index " + index + " is null.");
        }
        if (c.getTag() != tag) {
            throw new ClassFormatException("Expected class `" + Const.getConstantName(tag) + "' at index " + index + " and got " + c);
        }
        return c;
    }
}
