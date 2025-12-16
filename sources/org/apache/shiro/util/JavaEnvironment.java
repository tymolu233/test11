package org.apache.shiro.util;

@Deprecated
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/util/JavaEnvironment.class */
public abstract class JavaEnvironment {
    public static final int JAVA_13 = 0;
    public static final int JAVA_14 = 1;
    public static final int JAVA_15 = 2;
    public static final int JAVA_16 = 3;
    public static final int JAVA_17 = 4;
    public static final int JAVA_18 = 5;
    private static final String version = System.getProperty("java.version");
    private static final int majorVersion;

    static {
        if (version.contains("1.8.")) {
            majorVersion = 5;
            return;
        }
        if (version.contains("1.7.")) {
            majorVersion = 4;
            return;
        }
        if (version.contains("1.6.")) {
            majorVersion = 3;
            return;
        }
        if (version.contains("1.5.")) {
            majorVersion = 2;
        } else if (version.contains("1.4.")) {
            majorVersion = 1;
        } else {
            majorVersion = 0;
        }
    }

    public static String getVersion() {
        return version;
    }

    public static int getMajorVersion() {
        return majorVersion;
    }

    public static boolean isAtLeastVersion14() {
        return getMajorVersion() >= 1;
    }

    public static boolean isAtLeastVersion15() {
        return getMajorVersion() >= 2;
    }

    public static boolean isAtLeastVersion16() {
        return getMajorVersion() >= 3;
    }
}
