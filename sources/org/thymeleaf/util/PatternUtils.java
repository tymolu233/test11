package org.thymeleaf.util;

import ch.qos.logback.classic.spi.CallerData;
import java.util.regex.Pattern;
import org.slf4j.Marker;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/util/PatternUtils.class */
public final class PatternUtils {
    public static Pattern strPatternToPattern(String pattern) {
        String pat = pattern.replace(".", "\\.").replace("(", "\\(").replace(")", "\\)").replace("[", "\\[").replace("]", "\\]").replace(CallerData.f4NA, "\\?").replace("$", "\\$").replace(Marker.ANY_NON_NULL_MARKER, "\\+").replace("*", "(?:.*?)");
        return Pattern.compile('^' + pat + '$');
    }

    private PatternUtils() {
    }
}
