package org.apache.p004el.parser;

import javax.p003el.ELException;
import org.apache.p004el.lang.EvaluationContext;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-el-9.0.68.jar:org/apache/el/parser/AstDeferredExpression.class */
public final class AstDeferredExpression extends SimpleNode {
    public AstDeferredExpression(int id) {
        super(id);
    }

    @Override // org.apache.p004el.parser.SimpleNode, org.apache.p004el.parser.Node
    public Class<?> getType(EvaluationContext ctx) throws ELException {
        return this.children[0].getType(ctx);
    }

    @Override // org.apache.p004el.parser.SimpleNode, org.apache.p004el.parser.Node
    public Object getValue(EvaluationContext ctx) throws ELException {
        return this.children[0].getValue(ctx);
    }

    @Override // org.apache.p004el.parser.SimpleNode, org.apache.p004el.parser.Node
    public boolean isReadOnly(EvaluationContext ctx) throws ELException {
        return this.children[0].isReadOnly(ctx);
    }

    @Override // org.apache.p004el.parser.SimpleNode, org.apache.p004el.parser.Node
    public void setValue(EvaluationContext ctx, Object value) throws ELException {
        this.children[0].setValue(ctx, value);
    }
}
