package org.apache.tomcat.util.log;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/util/log/CaptureLog.class */
class CaptureLog {
    private final ByteArrayOutputStream baos = new ByteArrayOutputStream();

    /* renamed from: ps */
    private final PrintStream f520ps = new PrintStream(this.baos);

    protected CaptureLog() {
    }

    protected PrintStream getStream() {
        return this.f520ps;
    }

    protected void reset() {
        this.baos.reset();
    }

    protected String getCapture() {
        return this.baos.toString();
    }
}
