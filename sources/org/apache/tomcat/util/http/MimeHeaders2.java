package org.apache.tomcat.util.http;

import org.apache.tomcat.util.buf.MessageBytes;

/* compiled from: MimeHeaders.java */
/* renamed from: org.apache.tomcat.util.http.MimeHeaderField, reason: use source file name */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/util/http/MimeHeaderField.class */
class MimeHeaders2 {
    private final MessageBytes nameB = MessageBytes.newInstance();
    private final MessageBytes valueB = MessageBytes.newInstance();

    public void recycle() {
        this.nameB.recycle();
        this.valueB.recycle();
    }

    public MessageBytes getName() {
        return this.nameB;
    }

    public MessageBytes getValue() {
        return this.valueB;
    }

    public String toString() {
        return this.nameB + ": " + this.valueB;
    }
}
