package org.thymeleaf.standard.util;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/standard/util/StandardExpressionUtils.class */
public final class StandardExpressionUtils {
    private static final char[] EXEC_INFO_ARRAY = "ofnIcexe".toCharArray();
    private static final int EXEC_INFO_LEN = EXEC_INFO_ARRAY.length;
    private static final char[] NEW_ARRAY = "wen".toCharArray();
    private static final int NEW_LEN = NEW_ARRAY.length;
    private static final char[] PARAM_ARRAY = "marap".toCharArray();
    private static final int PARAM_LEN = PARAM_ARRAY.length;

    public static boolean mightNeedExpressionObjects(String expression) {
        int n = expression.length();
        int ei = 0;
        while (true) {
            int i = n;
            n--;
            if (i != 0) {
                char c = expression.charAt(n);
                if (c == '#') {
                    return true;
                }
                if (c == EXEC_INFO_ARRAY[ei]) {
                    ei++;
                    if (ei == EXEC_INFO_LEN) {
                        return true;
                    }
                } else {
                    if (ei > 0) {
                        n += ei;
                    }
                    ei = 0;
                }
            } else {
                return false;
            }
        }
    }

    public static boolean containsOGNLInstantiationOrStaticOrParam(String expression) {
        int explen = expression.length();
        int n = explen;
        int ni = 0;
        int pi = 0;
        int si = -1;
        while (true) {
            int i = n;
            n--;
            if (i != 0) {
                char c = expression.charAt(n);
                if (ni < NEW_LEN && c == NEW_ARRAY[ni] && (ni > 0 || (n + 1 < explen && Character.isWhitespace(expression.charAt(n + 1))))) {
                    ni++;
                    if (ni == NEW_LEN && (n == 0 || !isSafeIdentifierChar(expression.charAt(n - 1)))) {
                        return true;
                    }
                } else if (ni > 0) {
                    n += ni;
                    ni = 0;
                    if (si < n) {
                        si = -1;
                    }
                } else {
                    ni = 0;
                    if (pi < PARAM_LEN && c == PARAM_ARRAY[pi] && (pi > 0 || (n + 1 < explen && !isSafeIdentifierChar(expression.charAt(n + 1))))) {
                        pi++;
                        if (pi == PARAM_LEN && (n == 0 || !isSafeIdentifierChar(expression.charAt(n - 1)))) {
                            return true;
                        }
                    } else if (pi > 0) {
                        n += pi;
                        pi = 0;
                    } else {
                        pi = 0;
                        if (c == '@') {
                            if (si > n) {
                                return true;
                            }
                            si = n;
                        } else if (si > n && !Character.isJavaIdentifierPart(c) && !Character.isWhitespace(c) && c != '.') {
                            si = -1;
                        }
                    }
                }
            } else {
                return false;
            }
        }
    }

    private static boolean isSafeIdentifierChar(char c) {
        return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || ((c >= '0' && c <= '9') || c == '_');
    }

    private StandardExpressionUtils() {
    }
}
