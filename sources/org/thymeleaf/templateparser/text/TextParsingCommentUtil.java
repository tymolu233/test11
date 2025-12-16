package org.thymeleaf.templateparser.text;

import org.apache.pdfbox.contentstream.operator.OperatorName;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/templateparser/text/TextParsingCommentUtil.class */
final class TextParsingCommentUtil {
    private TextParsingCommentUtil() {
    }

    public static void parseComment(char[] buffer, int offset, int len, int line, int col, ITextHandler handler) throws TextParseException {
        if (len < 4 || !isCommentBlockStart(buffer, offset, offset + len) || !isCommentBlockEnd(buffer, (offset + len) - 2, offset + len)) {
            throw new TextParseException("Could not parse as a well-formed Comment: \"" + new String(buffer, offset, len) + OperatorName.SHOW_TEXT_LINE_AND_SPACE, line, col);
        }
        int contentOffset = offset + 2;
        int contentLen = len - 4;
        handler.handleComment(buffer, contentOffset, contentLen, offset, len, line, col);
    }

    static boolean isCommentBlockStart(char[] buffer, int offset, int maxi) {
        return maxi - offset > 1 && buffer[offset] == '/' && buffer[offset + 1] == '*';
    }

    static boolean isCommentBlockEnd(char[] buffer, int offset, int maxi) {
        return maxi - offset > 1 && buffer[offset] == '*' && buffer[offset + 1] == '/';
    }

    static boolean isCommentLineStart(char[] buffer, int offset, int maxi) {
        return maxi - offset > 1 && buffer[offset] == '/' && buffer[offset + 1] == '/';
    }
}
