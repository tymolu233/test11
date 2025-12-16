package org.apache.tomcat.util.http;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Enumeration;
import org.apache.tomcat.util.buf.MessageBytes;
import org.apache.tomcat.util.res.StringManager;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/util/http/MimeHeaders.class */
public class MimeHeaders {
    public static final int DEFAULT_HEADER_SIZE = 8;

    /* renamed from: sm */
    private static final StringManager f508sm = StringManager.getManager("org.apache.tomcat.util.http");
    private int count;
    private MimeHeaders2[] headers = new MimeHeaders2[8];
    private int limit = -1;

    public void setLimit(int limit) {
        this.limit = limit;
        if (limit > 0 && this.headers.length > limit && this.count < limit) {
            MimeHeaders2[] tmp = new MimeHeaders2[limit];
            System.arraycopy(this.headers, 0, tmp, 0, this.count);
            this.headers = tmp;
        }
    }

    public void recycle() {
        clear();
    }

    public void clear() {
        for (int i = 0; i < this.count; i++) {
            this.headers[i].recycle();
        }
        this.count = 0;
    }

    public String toString() {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        pw.println("=== MimeHeaders ===");
        Enumeration<String> e = names();
        while (e.hasMoreElements()) {
            String n = e.nextElement();
            Enumeration<String> ev = values(n);
            while (ev.hasMoreElements()) {
                pw.print(n);
                pw.print(" = ");
                pw.println(ev.nextElement());
            }
        }
        return sw.toString();
    }

    public void duplicate(MimeHeaders source) throws IOException {
        for (int i = 0; i < source.size(); i++) {
            MimeHeaders2 mhf = createHeader();
            mhf.getName().duplicate(source.getName(i));
            mhf.getValue().duplicate(source.getValue(i));
        }
    }

    public int size() {
        return this.count;
    }

    public MessageBytes getName(int n) {
        if (n < 0 || n >= this.count) {
            return null;
        }
        return this.headers[n].getName();
    }

    public MessageBytes getValue(int n) {
        if (n < 0 || n >= this.count) {
            return null;
        }
        return this.headers[n].getValue();
    }

    public int findHeader(String name, int starting) {
        for (int i = starting; i < this.count; i++) {
            if (this.headers[i].getName().equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }

    public Enumeration<String> names() {
        return new MimeHeaders3(this);
    }

    public Enumeration<String> values(String name) {
        return new MimeHeaders4(this, name);
    }

    private MimeHeaders2 createHeader() {
        if (this.limit > -1 && this.count >= this.limit) {
            throw new IllegalStateException(f508sm.getString("headers.maxCountFail", Integer.valueOf(this.limit)));
        }
        int len = this.headers.length;
        if (this.count >= len) {
            int newLength = this.count * 2;
            if (this.limit > 0 && newLength > this.limit) {
                newLength = this.limit;
            }
            MimeHeaders2[] tmp = new MimeHeaders2[newLength];
            System.arraycopy(this.headers, 0, tmp, 0, len);
            this.headers = tmp;
        }
        MimeHeaders2 mimeHeaders2 = this.headers[this.count];
        MimeHeaders2 mh = mimeHeaders2;
        if (mimeHeaders2 == null) {
            MimeHeaders2[] mimeHeaders2Arr = this.headers;
            int i = this.count;
            MimeHeaders2 mimeHeaders22 = new MimeHeaders2();
            mh = mimeHeaders22;
            mimeHeaders2Arr[i] = mimeHeaders22;
        }
        this.count++;
        return mh;
    }

    public MessageBytes addValue(String name) {
        MimeHeaders2 mh = createHeader();
        mh.getName().setString(name);
        return mh.getValue();
    }

    public MessageBytes addValue(byte[] b, int startN, int len) {
        MimeHeaders2 mhf = createHeader();
        mhf.getName().setBytes(b, startN, len);
        return mhf.getValue();
    }

    public MessageBytes setValue(String name) {
        for (int i = 0; i < this.count; i++) {
            if (this.headers[i].getName().equalsIgnoreCase(name)) {
                int j = i + 1;
                while (j < this.count) {
                    if (this.headers[j].getName().equalsIgnoreCase(name)) {
                        int i2 = j;
                        j--;
                        removeHeader(i2);
                    }
                    j++;
                }
                return this.headers[i].getValue();
            }
        }
        MimeHeaders2 mh = createHeader();
        mh.getName().setString(name);
        return mh.getValue();
    }

    public MessageBytes getValue(String name) {
        for (int i = 0; i < this.count; i++) {
            if (this.headers[i].getName().equalsIgnoreCase(name)) {
                return this.headers[i].getValue();
            }
        }
        return null;
    }

    public MessageBytes getUniqueValue(String name) {
        MessageBytes result = null;
        for (int i = 0; i < this.count; i++) {
            if (this.headers[i].getName().equalsIgnoreCase(name)) {
                if (result == null) {
                    result = this.headers[i].getValue();
                } else {
                    throw new IllegalArgumentException();
                }
            }
        }
        return result;
    }

    public String getHeader(String name) {
        MessageBytes mh = getValue(name);
        if (mh != null) {
            return mh.toString();
        }
        return null;
    }

    public void removeHeader(String name) {
        int i = 0;
        while (i < this.count) {
            if (this.headers[i].getName().equalsIgnoreCase(name)) {
                int i2 = i;
                i--;
                removeHeader(i2);
            }
            i++;
        }
    }

    public void removeHeader(int idx) {
        MimeHeaders2 mh = this.headers[idx];
        mh.recycle();
        System.arraycopy(this.headers, idx + 1, this.headers, idx, (this.count - idx) - 1);
        this.headers[this.count - 1] = mh;
        this.count--;
    }
}
