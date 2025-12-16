package org.apache.p004el.parser;

import java.util.HashMap;
import java.util.Map;
import javax.p003el.ELException;
import org.apache.p004el.lang.EvaluationContext;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-el-9.0.68.jar:org/apache/el/parser/AstMapData.class */
public class AstMapData extends SimpleNode {
    public AstMapData(int id) {
        super(id);
    }

    @Override // org.apache.p004el.parser.SimpleNode, org.apache.p004el.parser.Node
    public Object getValue(EvaluationContext ctx) throws ELException {
        Map<Object, Object> result = new HashMap<>();
        if (this.children != null) {
            for (Node child : this.children) {
                AstMapEntry mapEntry = (AstMapEntry) child;
                Object key = mapEntry.children[0].getValue(ctx);
                Object value = mapEntry.children[1].getValue(ctx);
                result.put(key, value);
            }
        }
        return result;
    }

    @Override // org.apache.p004el.parser.SimpleNode, org.apache.p004el.parser.Node
    public Class<?> getType(EvaluationContext ctx) throws ELException {
        return Map.class;
    }
}
