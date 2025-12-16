package org.apache.commons.collections.functors;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import org.apache.commons.collections.Closure;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/functors/ForClosure.class */
public class ForClosure implements Closure, Serializable {
    private static final long serialVersionUID = -1190120533393621674L;
    private final int iCount;
    private final Closure iClosure;
    static Class class$org$apache$commons$collections$functors$ForClosure;

    public static Closure getInstance(int count, Closure closure) {
        if (count <= 0 || closure == null) {
            return NOPClosure.INSTANCE;
        }
        if (count == 1) {
            return closure;
        }
        return new ForClosure(count, closure);
    }

    public ForClosure(int count, Closure closure) {
        this.iCount = count;
        this.iClosure = closure;
    }

    @Override // org.apache.commons.collections.Closure
    public void execute(Object input) {
        for (int i = 0; i < this.iCount; i++) {
            this.iClosure.execute(input);
        }
    }

    public Closure getClosure() {
        return this.iClosure;
    }

    public int getCount() {
        return this.iCount;
    }

    private void writeObject(ObjectOutputStream os) throws IOException {
        Class clsClass$;
        if (class$org$apache$commons$collections$functors$ForClosure == null) {
            clsClass$ = class$("org.apache.commons.collections.functors.ForClosure");
            class$org$apache$commons$collections$functors$ForClosure = clsClass$;
        } else {
            clsClass$ = class$org$apache$commons$collections$functors$ForClosure;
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
        if (class$org$apache$commons$collections$functors$ForClosure == null) {
            clsClass$ = class$("org.apache.commons.collections.functors.ForClosure");
            class$org$apache$commons$collections$functors$ForClosure = clsClass$;
        } else {
            clsClass$ = class$org$apache$commons$collections$functors$ForClosure;
        }
        FunctorUtils.checkUnsafeSerialization(clsClass$);
        is.defaultReadObject();
    }
}
