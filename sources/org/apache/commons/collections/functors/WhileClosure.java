package org.apache.commons.collections.functors;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import org.apache.commons.collections.Closure;
import org.apache.commons.collections.Predicate;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/WhileClosure.class */
public class WhileClosure implements Closure, Serializable {
    private static final long serialVersionUID = -3110538116913760108L;
    private final Predicate iPredicate;
    private final Closure iClosure;
    private final boolean iDoLoop;
    static Class class$org$apache$commons$collections$functors$WhileClosure;

    public static Closure getInstance(Predicate predicate, Closure closure, boolean doLoop) {
        if (predicate == null) {
            throw new IllegalArgumentException("Predicate must not be null");
        }
        if (closure == null) {
            throw new IllegalArgumentException("Closure must not be null");
        }
        return new WhileClosure(predicate, closure, doLoop);
    }

    public WhileClosure(Predicate predicate, Closure closure, boolean doLoop) {
        this.iPredicate = predicate;
        this.iClosure = closure;
        this.iDoLoop = doLoop;
    }

    @Override // org.apache.commons.collections.Closure
    public void execute(Object input) {
        if (this.iDoLoop) {
            this.iClosure.execute(input);
        }
        while (this.iPredicate.evaluate(input)) {
            this.iClosure.execute(input);
        }
    }

    public Predicate getPredicate() {
        return this.iPredicate;
    }

    public Closure getClosure() {
        return this.iClosure;
    }

    public boolean isDoLoop() {
        return this.iDoLoop;
    }

    private void writeObject(ObjectOutputStream os) throws IOException {
        Class clsClass$;
        if (class$org$apache$commons$collections$functors$WhileClosure == null) {
            clsClass$ = class$("org.apache.commons.collections.functors.WhileClosure");
            class$org$apache$commons$collections$functors$WhileClosure = clsClass$;
        } else {
            clsClass$ = class$org$apache$commons$collections$functors$WhileClosure;
        }
        FunctorUtils.checkUnsafeSerialization(clsClass$);
        os.defaultWriteObject();
    }

    static Class class$(String x0) {
        try {
            return Class.forName(x0);
        } catch (ClassNotFoundException x1) {
            throw new NoClassDefFoundError(x1.getMessage());
        }
    }

    private void readObject(ObjectInputStream is) throws ClassNotFoundException, IOException {
        Class clsClass$;
        if (class$org$apache$commons$collections$functors$WhileClosure == null) {
            clsClass$ = class$("org.apache.commons.collections.functors.WhileClosure");
            class$org$apache$commons$collections$functors$WhileClosure = clsClass$;
        } else {
            clsClass$ = class$org$apache$commons$collections$functors$WhileClosure;
        }
        FunctorUtils.checkUnsafeSerialization(clsClass$);
        is.defaultReadObject();
    }
}
