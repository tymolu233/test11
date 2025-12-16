package org.apache.commons.collections;

import ch.qos.logback.core.CoreConstants;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/FunctorException.class */
public class FunctorException extends RuntimeException {
    private static final boolean JDK_SUPPORTS_NESTED;
    private final Throwable rootCause;
    static Class class$java$lang$Throwable;

    static {
        boolean flag;
        Class clsClass$;
        try {
            if (class$java$lang$Throwable == null) {
                clsClass$ = class$("java.lang.Throwable");
                class$java$lang$Throwable = clsClass$;
            } else {
                clsClass$ = class$java$lang$Throwable;
            }
            clsClass$.getDeclaredMethod("getCause", new Class[0]);
            flag = true;
        } catch (NoSuchMethodException e) {
            flag = false;
        }
        JDK_SUPPORTS_NESTED = flag;
    }

    static Class class$(String x0) {
        try {
            return Class.forName(x0);
        } catch (ClassNotFoundException x1) {
            throw new NoClassDefFoundError(x1.getMessage());
        }
    }

    public FunctorException() {
        this.rootCause = null;
    }

    public FunctorException(String msg) {
        super(msg);
        this.rootCause = null;
    }

    public FunctorException(Throwable rootCause) {
        super(rootCause == null ? null : rootCause.getMessage());
        this.rootCause = rootCause;
    }

    public FunctorException(String msg, Throwable rootCause) {
        super(msg);
        this.rootCause = rootCause;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.rootCause;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream out) {
        synchronized (out) {
            PrintWriter pw = new PrintWriter((OutputStream) out, false);
            printStackTrace(pw);
            pw.flush();
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter out) {
        synchronized (out) {
            super.printStackTrace(out);
            if (this.rootCause != null && !JDK_SUPPORTS_NESTED) {
                out.print(CoreConstants.CAUSED_BY);
                this.rootCause.printStackTrace(out);
            }
        }
    }
}
