package org.apache.catalina.core;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.connector.Request;
import org.apache.catalina.connector.Response;
import org.apache.catalina.valves.ValveBase;
import org.apache.tomcat.util.res.StringManager;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/core/StandardWrapperValve.class */
final class StandardWrapperValve extends ValveBase {

    /* renamed from: sm */
    private static final StringManager f112sm = StringManager.getManager((Class<?>) StandardWrapperValve.class);
    private volatile long processingTime;
    private volatile long maxTime;
    private volatile long minTime;
    private final AtomicInteger requestCount;
    private final AtomicInteger errorCount;

    public StandardWrapperValve() {
        super(true);
        this.minTime = Long.MAX_VALUE;
        this.requestCount = new AtomicInteger(0);
        this.errorCount = new AtomicInteger(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:453:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x07fc  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0856  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0866  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x0917  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x0971  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0981  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x09f5  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0a4f  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x0a5f  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0906 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:625:0x07eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:629:0x054c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:638:0x0436 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:647:0x06be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:653:0x09e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:659:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:661:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:663:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:665:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:667:? A[RETURN, SYNTHETIC] */
    @Override // org.apache.catalina.Valve
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void invoke(org.apache.catalina.connector.Request r10, org.apache.catalina.connector.Response r11) throws javax.servlet.ServletException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 2665
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.catalina.core.StandardWrapperValve.invoke(org.apache.catalina.connector.Request, org.apache.catalina.connector.Response):void");
    }

    private void exception(Request request, Response response, Throwable exception) throws IOException {
        request.setAttribute("javax.servlet.error.exception", exception);
        response.setStatus(500);
        response.setError();
    }

    public long getProcessingTime() {
        return this.processingTime;
    }

    public long getMaxTime() {
        return this.maxTime;
    }

    public long getMinTime() {
        return this.minTime;
    }

    public int getRequestCount() {
        return this.requestCount.get();
    }

    public int getErrorCount() {
        return this.errorCount.get();
    }

    public void incrementErrorCount() {
        this.errorCount.incrementAndGet();
    }

    @Override // org.apache.catalina.valves.ValveBase, org.apache.catalina.util.LifecycleMBeanBase, org.apache.catalina.util.LifecycleBase
    protected void initInternal() throws LifecycleException {
    }
}
