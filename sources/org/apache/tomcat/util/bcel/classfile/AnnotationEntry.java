package org.apache.tomcat.util.bcel.classfile;

import java.io.DataInput;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/util/bcel/classfile/AnnotationEntry.class */
public class AnnotationEntry {
    private final int typeIndex;
    private final ConstantPool constantPool;
    private final List<ElementValuePair> element_value_pairs;

    AnnotationEntry(DataInput input, ConstantPool constantPool) throws IOException {
        this.constantPool = constantPool;
        this.typeIndex = input.readUnsignedShort();
        int num_element_value_pairs = input.readUnsignedShort();
        this.element_value_pairs = new ArrayList(num_element_value_pairs);
        for (int i = 0; i < num_element_value_pairs; i++) {
            this.element_value_pairs.add(new ElementValuePair(input, constantPool));
        }
    }

    public String getAnnotationType() {
        ConstantUtf8 c = (ConstantUtf8) this.constantPool.getConstant(this.typeIndex, (byte) 1);
        return c.getBytes();
    }

    public List<ElementValuePair> getElementValuePairs() {
        return this.element_value_pairs;
    }
}
