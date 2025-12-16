package org.apache.tomcat.util.http;

import java.util.Enumeration;

/* compiled from: MimeHeaders.java */
/* renamed from: org.apache.tomcat.util.http.NamesEnumerator, reason: use source file name */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/util/http/NamesEnumerator.class */
class MimeHeaders3 implements Enumeration<String> {
    private int pos = 0;
    private final int size;
    private String next;
    private final MimeHeaders headers;

    public MimeHeaders3(MimeHeaders headers) {
        this.headers = headers;
        this.size = headers.size();
        findNext();
    }

    private void findNext() {
        this.next = null;
        while (this.pos < this.size) {
            this.next = this.headers.getName(this.pos).toString();
            int j = 0;
            while (true) {
                if (j >= this.pos) {
                    break;
                }
                if (!this.headers.getName(j).equalsIgnoreCase(this.next)) {
                    j++;
                } else {
                    this.next = null;
                    break;
                }
            }
            if (this.next != null) {
                break;
            } else {
                this.pos++;
            }
        }
        this.pos++;
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.next != null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Enumeration
    public String nextElement() {
        String current = this.next;
        findNext();
        return current;
    }
}
