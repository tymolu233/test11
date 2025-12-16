package org.thymeleaf.templateparser.text;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/templateparser/text/ParsingLocatorUtil.class */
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
