package org.springframework.core.log;

import ch.qos.logback.classic.spi.CallerData;
import java.util.function.Function;
import java.util.regex.Pattern;
import org.apache.commons.logging.Log;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.springframework.lang.Nullable;
import org.springframework.util.ObjectUtils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/core/log/LogFormatUtils.class */
public abstract class LogFormatUtils {
    private static final Pattern NEWLINE_PATTERN = Pattern.compile("[\n\r]");
    private static final Pattern CONTROL_CHARACTER_PATTERN = Pattern.compile("\\p{Cc}");

    public static String formatValue(@Nullable Object value, boolean limitLength) {
        return formatValue(value, limitLength ? 100 : -1, limitLength);
    }

    public static String formatValue(@Nullable Object value, int maxLength, boolean replaceNewlinesAndControlCharacters) {
        String result;
        if (value == null) {
            return "";
        }
        try {
            result = ObjectUtils.nullSafeToString(value);
        } catch (Throwable ex) {
            result = ObjectUtils.nullSafeToString(ex);
        }
        if (maxLength != -1) {
            result = result.length() > maxLength ? result.substring(0, maxLength) + " (truncated)..." : result;
        }
        if (replaceNewlinesAndControlCharacters) {
            result = CONTROL_CHARACTER_PATTERN.matcher(NEWLINE_PATTERN.matcher(result).replaceAll("<EOL>")).replaceAll(CallerData.f4NA);
        }
        if (value instanceof CharSequence) {
            result = OperatorName.SHOW_TEXT_LINE_AND_SPACE + result + OperatorName.SHOW_TEXT_LINE_AND_SPACE;
        }
        return result;
    }

    public static void traceDebug(Log logger, Function<Boolean, String> messageFactory) {
        if (logger.isDebugEnabled()) {
            boolean traceEnabled = logger.isTraceEnabled();
            String logMessage = messageFactory.apply(Boolean.valueOf(traceEnabled));
            if (traceEnabled) {
                logger.trace(logMessage);
            } else {
                logger.debug(logMessage);
            }
        }
    }
}
