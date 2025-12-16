package org.apache.catalina.util;

import ch.qos.logback.classic.net.SyslogAppender;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Properties;
import java.util.TimeZone;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.common.PDPageLabelRange;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.StandardStructureTypes;
import org.apache.pdfbox.pdmodel.interactive.measurement.PDNumberFormatDictionary;
import org.springframework.aop.framework.autoproxy.target.QuickTargetSourceCreator;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-core-9.0.68.jar:org/apache/catalina/util/Strftime.class */
public class Strftime {
    protected static final Properties translate = new Properties();
    protected final SimpleDateFormat simpleDateFormat;

    static {
        translate.put(PDPageLabelRange.STYLE_LETTERS_LOWER, "EEE");
        translate.put("A", "EEEE");
        translate.put(OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "MMM");
        translate.put("B", "MMMM");
        translate.put(OperatorName.CURVE_TO, "EEE MMM d HH:mm:ss yyyy");
        translate.put("d", "dd");
        translate.put("D", "MM/dd/yy");
        translate.put("e", "dd");
        translate.put("F", "yyyy-MM-dd");
        translate.put(OperatorName.NON_STROKING_GRAY, "yy");
        translate.put(OperatorName.STROKING_COLOR_GRAY, "yyyy");
        translate.put(StandardStructureTypes.f430H, "HH");
        translate.put(OperatorName.CLOSE_PATH, "MMM");
        translate.put("I", "hh");
        translate.put(OperatorName.SET_LINE_JOINSTYLE, "DDD");
        translate.put(OperatorName.NON_STROKING_CMYK, "HH");
        translate.put(OperatorName.LINE_TO, "hh");
        translate.put("m", "MM");
        translate.put(OperatorName.SET_LINE_MITERLIMIT, "mm");
        translate.put(OperatorName.ENDPATH, "\n");
        translate.put("p", PDPageLabelRange.STYLE_LETTERS_LOWER);
        translate.put("P", PDPageLabelRange.STYLE_LETTERS_LOWER);
        translate.put(PDPageLabelRange.STYLE_ROMAN_LOWER, "hh:mm:ss a");
        translate.put("R", "HH:mm");
        translate.put("S", "ss");
        translate.put("t", SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
        translate.put(PDNumberFormatDictionary.FRACTIONAL_DISPLAY_TRUNCATE, "HH:mm:ss");
        translate.put("V", "ww");
        translate.put("X", "HH:mm:ss");
        translate.put("x", "MM/dd/yy");
        translate.put(OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "yy");
        translate.put("Y", "yyyy");
        translate.put("Z", "z");
        translate.put("z", "Z");
        translate.put(QuickTargetSourceCreator.PREFIX_THREAD_LOCAL, QuickTargetSourceCreator.PREFIX_THREAD_LOCAL);
    }

    public Strftime(String origFormat, Locale locale) {
        String convertedFormat = convertDateFormat(origFormat);
        this.simpleDateFormat = new SimpleDateFormat(convertedFormat, locale);
    }

    public String format(Date date) {
        return this.simpleDateFormat.format(date);
    }

    public TimeZone getTimeZone() {
        return this.simpleDateFormat.getTimeZone();
    }

    public void setTimeZone(TimeZone timeZone) {
        this.simpleDateFormat.setTimeZone(timeZone);
    }

    protected String convertDateFormat(String pattern) {
        boolean inside = false;
        boolean mark = false;
        boolean modifiedCommand = false;
        StringBuilder buf = new StringBuilder();
        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            if (c == '%' && !mark) {
                mark = true;
            } else if (mark) {
                if (modifiedCommand) {
                    modifiedCommand = false;
                    mark = false;
                } else {
                    inside = translateCommand(buf, pattern, i, inside);
                    if (c == 'O' || c == 'E') {
                        modifiedCommand = true;
                    } else {
                        mark = false;
                    }
                }
            } else {
                if (!inside && c != ' ') {
                    buf.append('\'');
                    inside = true;
                }
                buf.append(c);
            }
        }
        if (buf.length() > 0) {
            char lastChar = buf.charAt(buf.length() - 1);
            if (lastChar != '\'' && inside) {
                buf.append('\'');
            }
        }
        return buf.toString();
    }

    protected String quote(String str, boolean insideQuotes) {
        String retVal = str;
        if (!insideQuotes) {
            retVal = '\'' + retVal + '\'';
        }
        return retVal;
    }

    protected boolean translateCommand(StringBuilder buf, String pattern, int index, boolean oldInside) {
        char firstChar = pattern.charAt(index);
        boolean newInside = oldInside;
        if (firstChar == 'O' || firstChar == 'E') {
            if (index + 1 < pattern.length()) {
                newInside = translateCommand(buf, pattern, index + 1, oldInside);
            } else {
                buf.append(quote(QuickTargetSourceCreator.PREFIX_THREAD_LOCAL + firstChar, oldInside));
            }
        } else {
            String command = translate.getProperty(String.valueOf(firstChar));
            if (command == null) {
                buf.append(quote(QuickTargetSourceCreator.PREFIX_THREAD_LOCAL + firstChar, oldInside));
            } else {
                if (oldInside) {
                    buf.append('\'');
                }
                buf.append(command);
                newInside = false;
            }
        }
        return newInside;
    }
}
