package org.apache.logging.log4j.util;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/log4j-api-2.17.2.jar:org/apache/logging/log4j/util/Chars.class */
public final class Chars {

    /* renamed from: CR */
    public static final char f274CR = '\r';
    public static final char DQUOTE = '\"';

    /* renamed from: EQ */
    public static final char f275EQ = '=';

    /* renamed from: LF */
    public static final char f276LF = '\n';
    public static final char NUL = 0;
    public static final char QUOTE = '\'';
    public static final char SPACE = ' ';
    public static final char TAB = '\t';

    public static char getUpperCaseHex(final int digit) {
        if (digit < 0 || digit >= 16) {
            return (char) 0;
        }
        return digit < 10 ? getNumericalDigit(digit) : getUpperCaseAlphaDigit(digit);
    }

    public static char getLowerCaseHex(final int digit) {
        if (digit < 0 || digit >= 16) {
            return (char) 0;
        }
        return digit < 10 ? getNumericalDigit(digit) : getLowerCaseAlphaDigit(digit);
    }

    private static char getNumericalDigit(final int digit) {
        return (char) (48 + digit);
    }

    private static char getUpperCaseAlphaDigit(final int digit) {
        return (char) ((65 + digit) - 10);
    }

    private static char getLowerCaseAlphaDigit(final int digit) {
        return (char) ((97 + digit) - 10);
    }

    private Chars() {
    }
}
