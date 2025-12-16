package org.apache.p004el.stream;

import javax.p003el.ELException;
import javax.p003el.LambdaExpression;
import org.apache.p004el.util.MessageFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-el-9.0.68.jar:org/apache/el/stream/Optional.class */
public class Optional {
    private final Object obj;
    static final Optional EMPTY = new Optional(null);

    Optional(Object obj) {
        this.obj = obj;
    }

    public Object get() throws ELException {
        if (this.obj == null) {
            throw new ELException(MessageFactory.get("stream.optional.empty"));
        }
        return this.obj;
    }

    public void ifPresent(LambdaExpression le) {
        if (this.obj != null) {
            le.invoke(this.obj);
        }
    }

    public Object orElse(Object other) {
        if (this.obj == null) {
            return other;
        }
        return this.obj;
    }

    public Object orElseGet(Object le) {
        if (this.obj == null) {
            if (le instanceof LambdaExpression) {
                return ((LambdaExpression) le).invoke((Object[]) null);
            }
            return le;
        }
        return this.obj;
    }
}
