package org.apache.p004el.parser;

import javax.p003el.ELException;
import org.apache.p004el.lang.ELSupport;
import org.apache.p004el.lang.EvaluationContext;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-el-9.0.68.jar:org/apache/el/parser/AstCompositeExpression.class */
public final class AstCompositeExpression extends SimpleNode {
    public AstCompositeExpression(int id) {
        super(id);
    }

    @Override // org.apache.p004el.parser.SimpleNode, org.apache.p004el.parser.Node
    public Class<?> getType(EvaluationContext ctx) throws ELException {
        return String.class;
    }

    @Override // org.apache.p004el.parser.SimpleNode, org.apache.p004el.parser.Node
    public Object getValue(EvaluationContext ctx) throws ELException {
        StringBuilder sb = new StringBuilder(16);
        if (this.children != null) {
            for (Node child : this.children) {
                Object obj = child.getValue(ctx);
                if (obj != null) {
                    sb.append(ELSupport.coerceToString(ctx, obj));
                }
            }
        }
        return sb.toString();
    }
}
