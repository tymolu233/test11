package org.thymeleaf.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.owasp.encoder.Encoders;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/util/ExpressionUtils.class */
public final class ExpressionUtils {
    private static final Set<String> BLACKLISTED_CLASS_NAME_PREFIXES = new HashSet(Arrays.asList("java.lang.Runtime", "java.lang.Thread", "java.lang.Class", "java.lang.ClassLoader", "java.lang.Runnable", "java.lang.reflect.Executable", "java.util.concurrent.Future", "java.util.concurrent.FutureTask", "java.util.concurrent.RunnableFuture", "java.util.concurrent.ListenableFuture", "java.util.concurrent.Executor", "java.sql.DriverManager"));

    public static boolean isTypeAllowed(String typeName) {
        Validate.notNull(typeName, "Type name cannot be null");
        int i0 = typeName.indexOf(46);
        if (i0 >= 0) {
            String package0 = typeName.substring(0, i0);
            if (Encoders.JAVA.equals(package0)) {
                for (String prefix : BLACKLISTED_CLASS_NAME_PREFIXES) {
                    if (typeName.startsWith(prefix)) {
                        return false;
                    }
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static List<String> getBlacklist() {
        List<String> blacklist = new ArrayList<>();
        blacklist.addAll(BLACKLISTED_CLASS_NAME_PREFIXES);
        return blacklist;
    }

    private ExpressionUtils() {
    }
}
