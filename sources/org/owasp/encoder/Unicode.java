package org.owasp.encoder;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/Unicode.class */
final class Unicode {
    static final char MAX_ASCII = '~';
    static final char DEL = 127;
    static final char NEL = 133;
    static final char MAX_C1_CTRL_CHAR = 159;
    static final char LINE_SEPARATOR = 8232;
    static final char PARAGRAPH_SEPARATOR = 8233;
    static final int NON_CHAR_MASK = 65534;

    static boolean isNonCharacter(int cp) {
        return (cp & NON_CHAR_MASK) == NON_CHAR_MASK;
    }

    private Unicode() {
    }
}
