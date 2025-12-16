package org.apache.p004el.parser;

import javax.p003el.ELException;
import org.apache.p004el.lang.EvaluationContext;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-el-9.0.68.jar:org/apache/el/parser/ArithmeticNode.class */
public abstract class ArithmeticNode extends SimpleNode {
    public ArithmeticNode(int i) {
        super(i);
    }

    @Override // org.apache.p004el.parser.SimpleNode, org.apache.p004el.parser.Node
    public Class<?> getType(EvaluationContext ctx) throws ELException {
        return Number.class;
    }
}
