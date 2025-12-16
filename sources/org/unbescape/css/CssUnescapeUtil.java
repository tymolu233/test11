package org.unbescape.css;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import org.springframework.asm.Opcodes;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/unbescape-1.1.6.RELEASE.jar:org/unbescape/css/CssUnescapeUtil.class */
final class CssUnescapeUtil {
    private static final char ESCAPE_PREFIX = '\\';
    private static char[] HEXA_CHARS_UPPER = "0123456789ABCDEF".toCharArray();
    private static char[] HEXA_CHARS_LOWER = "0123456789abcdef".toCharArray();

    private CssUnescapeUtil() {
    }

    static int parseIntFromReference(String text, int start, int end, int radix) {
        int result = 0;
        for (int i = start; i < end; i++) {
            char c = text.charAt(i);
            int n = -1;
            for (int j = 0; j < HEXA_CHARS_UPPER.length; j++) {
                if (c == HEXA_CHARS_UPPER[j] || c == HEXA_CHARS_LOWER[j]) {
                    n = j;
                    break;
                }
            }
            result = (radix * result) + n;
        }
        return result;
    }

    static int parseIntFromReference(char[] text, int start, int end, int radix) {
        int result = 0;
        for (int i = start; i < end; i++) {
            char c = text[i];
            int n = -1;
            for (int j = 0; j < HEXA_CHARS_UPPER.length; j++) {
                if (c == HEXA_CHARS_UPPER[j] || c == HEXA_CHARS_LOWER[j]) {
                    n = j;
                    break;
                }
            }
            result = (radix * result) + n;
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0311 A[PHI: r10 r13
  0x0311: PHI (r10v3 'referenceOffset' int) = 
  (r10v1 'referenceOffset' int)
  (r10v4 'referenceOffset' int)
  (r10v5 'referenceOffset' int)
  (r10v6 'referenceOffset' int)
  (r10v6 'referenceOffset' int)
  (r10v7 'referenceOffset' int)
 binds: [B:15:0x003f, B:21:0x024a, B:64:0x0307, B:54:0x02df, B:56:0x02ea, B:57:0x02ed] A[DONT_GENERATE, DONT_INLINE]
  0x0311: PHI (r13v1 'codepoint' int) = 
  (r13v0 'codepoint' int)
  (r13v2 'codepoint' int)
  (r13v3 'codepoint' int)
  (r13v4 'codepoint' int)
  (r13v4 'codepoint' int)
  (r13v4 'codepoint' int)
 binds: [B:15:0x003f, B:21:0x024a, B:64:0x0307, B:54:0x02df, B:56:0x02ea, B:57:0x02ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0350  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.String unescape(java.lang.String r5) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.unbescape.css.CssUnescapeUtil.unescape(java.lang.String):java.lang.String");
    }

    static void unescape(Reader reader, Writer writer) throws IOException {
        if (reader == null) {
            return;
        }
        char[] escapes = new char[6];
        int c2 = reader.read();
        while (c2 >= 0) {
            int c1 = c2;
            c2 = reader.read();
            if (c1 != 92 || c2 < 0) {
                writer.write(c1);
            } else {
                int codepoint = -1;
                if (c1 == 92) {
                    switch (c2) {
                        case 10:
                            codepoint = -2;
                            c1 = c2;
                            c2 = reader.read();
                            break;
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 91:
                        case 92:
                        case 93:
                        case 94:
                        case Opcodes.SWAP /* 95 */:
                        case 96:
                        case 123:
                        case 124:
                        case 125:
                        case 126:
                            codepoint = c2;
                            c1 = c2;
                            c2 = reader.read();
                            break;
                    }
                    if (codepoint == -1) {
                        if ((c2 >= 48 && c2 <= 57) || ((c2 >= 65 && c2 <= 70) || (c2 >= 97 && c2 <= 102))) {
                            int escapei = 0;
                            int ce = c2;
                            while (ce >= 0 && escapei < 6 && ((ce >= 48 && ce <= 57) || ((ce >= 65 && ce <= 70) || (ce >= 97 && ce <= 102)))) {
                                escapes[escapei] = (char) ce;
                                ce = reader.read();
                                escapei++;
                            }
                            char c = escapes[5];
                            c2 = ce;
                            codepoint = parseIntFromReference(escapes, 0, escapei, 16);
                            if (c2 == 32) {
                                c2 = reader.read();
                            }
                        } else if (c2 == 13 || c2 == 12) {
                            writer.write(c1);
                        } else {
                            codepoint = c2;
                            c2 = reader.read();
                        }
                    }
                }
                if (codepoint > 65535) {
                    writer.write(Character.toChars(codepoint));
                } else if (codepoint != -2) {
                    writer.write((char) codepoint);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0307 A[PHI: r12 r15
  0x0307: PHI (r12v3 'referenceOffset' int) = 
  (r12v1 'referenceOffset' int)
  (r12v4 'referenceOffset' int)
  (r12v5 'referenceOffset' int)
  (r12v6 'referenceOffset' int)
  (r12v6 'referenceOffset' int)
  (r12v7 'referenceOffset' int)
 binds: [B:14:0x003a, B:20:0x0242, B:63:0x02fd, B:53:0x02d7, B:55:0x02e0, B:56:0x02e3] A[DONT_GENERATE, DONT_INLINE]
  0x0307: PHI (r15v1 'codepoint' int) = 
  (r15v0 'codepoint' int)
  (r15v2 'codepoint' int)
  (r15v3 'codepoint' int)
  (r15v4 'codepoint' int)
  (r15v4 'codepoint' int)
  (r15v4 'codepoint' int)
 binds: [B:14:0x003a, B:20:0x0242, B:63:0x02fd, B:53:0x02d7, B:55:0x02e0, B:56:0x02e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0338  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void unescape(char[] r6, int r7, int r8, java.io.Writer r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 865
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.unbescape.css.CssUnescapeUtil.unescape(char[], int, int, java.io.Writer):void");
    }
}
