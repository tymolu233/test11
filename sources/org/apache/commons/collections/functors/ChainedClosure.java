package org.apache.commons.collections.functors;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.collections.Closure;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/ChainedClosure.class */
public class ChainedClosure implements Closure, Serializable {
    private static final long serialVersionUID = -3520677225766901240L;
    private final Closure[] iClosures;

    public static Closure getInstance(Closure[] closures) {
        FunctorUtils.validate(closures);
        if (closures.length == 0) {
            return NOPClosure.INSTANCE;
        }
        return new ChainedClosure(FunctorUtils.copy(closures));
    }

    public static Closure getInstance(Collection closures) {
        if (closures == null) {
            throw new IllegalArgumentException("Closure collection must not be null");
        }
        if (closures.size() == 0) {
            return NOPClosure.INSTANCE;
        }
        Closure[] cmds = new Closure[closures.size()];
        int i = 0;
        Iterator it = closures.iterator();
        while (it.hasNext()) {
            int i2 = i;
            i++;
            cmds[i2] = (Closure) it.next();
        }
        FunctorUtils.validate(cmds);
        return new ChainedClosure(cmds);
    }

    public static Closure getInstance(Closure closure1, Closure closure2) {
        if (closure1 == null || closure2 == null) {
            throw new IllegalArgumentException("Closures must not be null");
        }
        Closure[] closures = {closure1, closure2};
        return new ChainedClosure(closures);
    }

    public ChainedClosure(Closure[] closures) {
        this.iClosures = closures;
    }

    @Override // org.apache.commons.collections.Closure
    public void execute(Object input) {
        for (int i = 0; i < this.iClosures.length; i++) {
            this.iClosures[i].execute(input);
        }
    }

    public Closure[] getClosures() {
        return this.iClosures;
    }
}
