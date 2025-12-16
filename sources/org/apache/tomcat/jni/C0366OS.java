package org.apache.tomcat.jni;

@Deprecated
/* renamed from: org.apache.tomcat.jni.OS */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/tomcat/jni/OS.class */
public class C0366OS {
    private static final int UNIX = 1;
    private static final int WIN32 = 3;
    private static final int WIN64 = 4;
    private static final int LINUX = 5;
    private static final int SOLARIS = 6;
    private static final int BSD = 7;
    private static final int MACOSX = 8;
    public static final int LOG_EMERG = 1;
    public static final int LOG_ERROR = 2;
    public static final int LOG_NOTICE = 3;
    public static final int LOG_WARN = 4;
    public static final int LOG_INFO = 5;
    public static final int LOG_DEBUG = 6;

    @Deprecated
    public static final boolean IS_NETWARE = false;
    public static final boolean IS_UNIX = m23is(1);
    public static final boolean IS_WIN32 = m23is(3);
    public static final boolean IS_WIN64 = m23is(4);
    public static final boolean IS_LINUX = m23is(5);
    public static final boolean IS_SOLARIS = m23is(6);
    public static final boolean IS_BSD = m23is(7);
    public static final boolean IS_MACOSX = m23is(8);

    /* renamed from: is */
    private static native boolean m23is(int i);

    public static native String defaultEncoding(long j);

    public static native String localeEncoding(long j);

    public static native int random(byte[] bArr, int i);

    public static native int info(long[] jArr);

    public static native String expand(String str);

    public static native void sysloginit(String str);

    public static native void syslog(int i, String str);
}
