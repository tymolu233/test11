package org.apache.p004el.parser;

import java.math.BigDecimal;
import javax.p003el.ELException;
import org.apache.p004el.lang.EvaluationContext;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-el-9.0.68.jar:org/apache/el/parser/AstFloatingPoint.class */
public final class AstFloatingPoint extends SimpleNode {
    private volatile Number number;

    public AstFloatingPoint(int id) {
        super(id);
    }

    public Number getFloatingPoint() throws NumberFormatException {
        if (this.number == null) {
            try {
                Double d = Double.valueOf(this.image);
                if (d.isInfinite() || d.isNaN()) {
                    this.number = new BigDecimal(this.image);
                } else {
                    this.number = d;
                }
            } catch (NumberFormatException e) {
                throw new ELException(e);
            }
        }
        return this.number;
    }

    @Override // org.apache.p004el.parser.SimpleNode, org.apache.p004el.parser.Node
    public Object getValue(EvaluationContext ctx) throws ELException {
        return getFloatingPoint();
    }

    @Override // org.apache.p004el.parser.SimpleNode, org.apache.p004el.parser.Node
    public Class<?> getType(EvaluationContext ctx) throws ELException {
        return getFloatingPoint().getClass();
    }
}
