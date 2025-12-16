package org.attoparser;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/attoparser-2.0.5.RELEASE.jar:org/attoparser/ParsingLocatorUtil.class */
final class ParsingLocatorUtil {
    public static void countChar(int[] locator, char c) {
        if (c == '\n') {
            locator[0] = locator[0] + 1;
            locator[1] = 1;
        } else {
            locator[1] = locator[1] + 1;
        }
    }

    private ParsingLocatorUtil() {
    }
}
