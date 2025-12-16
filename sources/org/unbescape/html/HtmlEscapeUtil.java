package org.unbescape.html;

import com.drew.metadata.exif.ExifDirectoryBase;
import com.drew.metadata.exif.makernotes.OlympusMakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusRawInfoMakernoteDirectory;
import com.drew.metadata.exif.makernotes.SonyType1MakernoteDirectory;
import com.drew.metadata.iptc.IptcDirectory;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import javax.servlet.http.HttpServletResponse;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/unbescape-1.1.6.RELEASE.jar:org/unbescape/html/HtmlEscapeUtil.class */
final class HtmlEscapeUtil {
    private static final char REFERENCE_PREFIX = '&';
    private static final char REFERENCE_NUMERIC_PREFIX2 = '#';
    private static final char REFERENCE_HEXA_PREFIX3_UPPER = 'X';
    private static final char REFERENCE_HEXA_PREFIX3_LOWER = 'x';
    private static final char REFERENCE_SUFFIX = ';';
    private static final char[] REFERENCE_DECIMAL_PREFIX = "&#".toCharArray();
    private static final char[] REFERENCE_HEXA_PREFIX = "&#x".toCharArray();
    private static char[] HEXA_CHARS_UPPER = "0123456789ABCDEF".toCharArray();
    private static char[] HEXA_CHARS_LOWER = "0123456789abcdef".toCharArray();

    private HtmlEscapeUtil() {
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.String escape(java.lang.String r5, org.unbescape.html.HtmlEscapeType r6, org.unbescape.html.HtmlEscapeLevel r7) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.unbescape.html.HtmlEscapeUtil.escape(java.lang.String, org.unbescape.html.HtmlEscapeType, org.unbescape.html.HtmlEscapeLevel):java.lang.String");
    }

    static void escape(Reader reader, Writer writer, HtmlEscapeType escapeType, HtmlEscapeLevel escapeLevel) throws IOException {
        Short ncrIndex;
        if (reader == null) {
            return;
        }
        int level = escapeLevel.getEscapeLevel();
        boolean useHtml5 = escapeType.getUseHtml5();
        boolean useNCRs = escapeType.getUseNCRs();
        boolean useHexa = escapeType.getUseHexa();
        HtmlEscapeSymbols symbols = useHtml5 ? HtmlEscapeSymbols.HTML5_SYMBOLS : HtmlEscapeSymbols.HTML4_SYMBOLS;
        int c2 = reader.read();
        while (c2 >= 0) {
            int c1 = c2;
            c2 = reader.read();
            if (c1 <= 127 && level < symbols.ESCAPE_LEVELS[c1]) {
                writer.write(c1);
            } else if (c1 > 127 && level < symbols.ESCAPE_LEVELS[128]) {
                writer.write(c1);
            } else {
                int codepoint = codePointAt((char) c1, (char) c2);
                if (Character.charCount(codepoint) > 1) {
                    c2 = reader.read();
                }
                if (useNCRs) {
                    if (codepoint < 12287) {
                        short ncrIndex2 = symbols.NCRS_BY_CODEPOINT[codepoint];
                        if (ncrIndex2 != 0) {
                            writer.write(symbols.SORTED_NCRS[ncrIndex2]);
                        }
                    } else if (symbols.NCRS_BY_CODEPOINT_OVERFLOW != null && (ncrIndex = symbols.NCRS_BY_CODEPOINT_OVERFLOW.get(Integer.valueOf(codepoint))) != null) {
                        writer.write(symbols.SORTED_NCRS[ncrIndex.shortValue()]);
                    }
                }
                if (useHexa) {
                    writer.write(REFERENCE_HEXA_PREFIX);
                    writer.write(Integer.toHexString(codepoint));
                } else {
                    writer.write(REFERENCE_DECIMAL_PREFIX);
                    writer.write(String.valueOf(codepoint));
                }
                writer.write(59);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void escape(char[] r6, int r7, int r8, java.io.Writer r9, org.unbescape.html.HtmlEscapeType r10, org.unbescape.html.HtmlEscapeLevel r11) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.unbescape.html.HtmlEscapeUtil.escape(char[], int, int, java.io.Writer, org.unbescape.html.HtmlEscapeType, org.unbescape.html.HtmlEscapeLevel):void");
    }

    static int translateIllFormedCodepoint(int codepoint) {
        switch (codepoint) {
            case 0:
                return 65533;
            case 128:
                return 8364;
            case 130:
                return 8218;
            case 131:
                return HttpServletResponse.SC_PAYMENT_REQUIRED;
            case 132:
                return SonyType1MakernoteDirectory.TAG_AF_POINT_SELECTED;
            case 133:
                return 8230;
            case 134:
                return 8224;
            case 135:
                return OlympusRawInfoMakernoteDirectory.TagCmHue;
            case 136:
                return 710;
            case 137:
                return OlympusMakernoteDirectory.TAG_RAW_DEVELOPMENT;
            case 138:
                return 352;
            case 139:
                return 8249;
            case 140:
                return ExifDirectoryBase.TAG_EXTRA_SAMPLES;
            case 142:
                return 381;
            case 145:
                return 8216;
            case 146:
                return 8217;
            case 147:
                return 8220;
            case 148:
                return 8221;
            case 149:
                return 8226;
            case 150:
                return SonyType1MakernoteDirectory.TAG_DISTORTION_CORRECTION;
            case 151:
                return SonyType1MakernoteDirectory.TAG_WB_SHIFT_AMBER_MAGENTA;
            case 152:
                return 732;
            case 153:
                return 8482;
            case 154:
                return 353;
            case 155:
                return 8250;
            case 156:
                return ExifDirectoryBase.TAG_SAMPLE_FORMAT;
            case 158:
                return 382;
            case 159:
                return IptcDirectory.TAG_ARM_IDENTIFIER;
            default:
                if ((codepoint >= 55296 && codepoint <= 57343) || codepoint > 1114111) {
                    return 65533;
                }
                return codepoint;
        }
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
            int result2 = result * radix;
            if (result2 < 0) {
                return 65533;
            }
            result = result2 + n;
            if (result < 0) {
                return 65533;
            }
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
            int result2 = result * radix;
            if (result2 < 0) {
                return 65533;
            }
            result = result2 + n;
            if (result < 0) {
                return 65533;
            }
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.String unescape(java.lang.String r5) {
        /*
            Method dump skipped, instructions count: 866
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.unbescape.html.HtmlEscapeUtil.unescape(java.lang.String):java.lang.String");
    }

    static void unescape(Reader reader, Writer writer) throws IOException {
        if (reader == null) {
            return;
        }
        HtmlEscapeSymbols symbols = HtmlEscapeSymbols.HTML5_SYMBOLS;
        char[] escapes = new char[10];
        int c2 = reader.read();
        while (c2 >= 0) {
            int c1 = c2;
            c2 = reader.read();
            int escapei = 0;
            if (c1 != 38 || c2 < 0) {
                writer.write(c1);
            } else {
                int codepoint = 0;
                if (c1 == 38) {
                    if (c2 == 32 || c2 == 10 || c2 == 9 || c2 == 12 || c2 == 60 || c2 == 38) {
                        writer.write(c1);
                    } else if (c2 == 35) {
                        int c3 = reader.read();
                        if (c3 < 0) {
                            writer.write(c1);
                            writer.write(c2);
                            c2 = c3;
                        } else if (c3 == 120 || c3 == 88) {
                            int ce = reader.read();
                            while (ce >= 0 && ((ce >= 48 && ce <= 57) || ((ce >= 65 && ce <= 70) || (ce >= 97 && ce <= 102)))) {
                                if (escapei == escapes.length) {
                                    char[] newEscapes = new char[escapes.length + 4];
                                    System.arraycopy(escapes, 0, newEscapes, 0, escapes.length);
                                    escapes = newEscapes;
                                }
                                escapes[escapei] = (char) ce;
                                ce = reader.read();
                                escapei++;
                            }
                            if (escapei == 0) {
                                writer.write(c1);
                                writer.write(c2);
                                writer.write(c3);
                                c2 = ce;
                            } else {
                                char c = escapes[escapei - 1];
                                c2 = ce;
                                int codepoint2 = parseIntFromReference(escapes, 0, escapei, 16);
                                if (c2 == 59) {
                                    c2 = reader.read();
                                }
                                codepoint = translateIllFormedCodepoint(codepoint2);
                                escapei = 0;
                            }
                        } else if (c3 >= 48 && c3 <= 57) {
                            int ce2 = c3;
                            while (ce2 >= 0 && ce2 >= 48 && ce2 <= 57) {
                                if (escapei == escapes.length) {
                                    char[] newEscapes2 = new char[escapes.length + 4];
                                    System.arraycopy(escapes, 0, newEscapes2, 0, escapes.length);
                                    escapes = newEscapes2;
                                }
                                escapes[escapei] = (char) ce2;
                                ce2 = reader.read();
                                escapei++;
                            }
                            if (escapei == 0) {
                                writer.write(c1);
                                writer.write(c2);
                                c2 = c3;
                            } else {
                                char c4 = escapes[escapei - 1];
                                c2 = ce2;
                                int codepoint3 = parseIntFromReference(escapes, 0, escapei, 10);
                                if (c2 == 59) {
                                    c2 = reader.read();
                                }
                                codepoint = translateIllFormedCodepoint(codepoint3);
                                escapei = 0;
                            }
                        } else {
                            writer.write(c1);
                            writer.write(c2);
                            c2 = c3;
                        }
                    } else {
                        int ce3 = c2;
                        while (ce3 >= 0 && ((ce3 >= 48 && ce3 <= 57) || ((ce3 >= 65 && ce3 <= 90) || (ce3 >= 97 && ce3 <= 122)))) {
                            if (escapei == escapes.length) {
                                char[] newEscapes3 = new char[escapes.length + 4];
                                System.arraycopy(escapes, 0, newEscapes3, 0, escapes.length);
                                escapes = newEscapes3;
                            }
                            escapes[escapei] = (char) ce3;
                            ce3 = reader.read();
                            escapei++;
                        }
                        if (escapei == 0) {
                            writer.write(c1);
                        } else {
                            if (escapei + 2 >= escapes.length) {
                                char[] newEscapes4 = new char[escapes.length + 4];
                                System.arraycopy(escapes, 0, newEscapes4, 0, escapes.length);
                                escapes = newEscapes4;
                            }
                            System.arraycopy(escapes, 0, escapes, 1, escapei);
                            escapes[0] = (char) c1;
                            int escapei2 = escapei + 1;
                            if (ce3 == 59) {
                                escapei2++;
                                escapes[escapei2] = (char) ce3;
                                ce3 = reader.read();
                            }
                            char c5 = escapes[escapei2 - 1];
                            c2 = ce3;
                            int ncrPosition = HtmlEscapeSymbols.binarySearch(symbols.SORTED_NCRS, escapes, 0, escapei2);
                            if (ncrPosition >= 0) {
                                codepoint = symbols.SORTED_CODEPOINTS[ncrPosition];
                                escapei = 0;
                            } else if (ncrPosition == Integer.MIN_VALUE) {
                                writer.write(escapes, 0, escapei2);
                            } else if (ncrPosition < -10) {
                                int partialIndex = (-1) * (ncrPosition + 10);
                                char[] partialMatch = symbols.SORTED_NCRS[partialIndex];
                                codepoint = symbols.SORTED_CODEPOINTS[partialIndex];
                                System.arraycopy(escapes, partialMatch.length, escapes, 0, escapei2 - partialMatch.length);
                                escapei = escapei2 - partialMatch.length;
                            } else {
                                throw new RuntimeException("Invalid unescape codepoint after search: " + ncrPosition);
                            }
                        }
                    }
                }
                if (codepoint > 65535) {
                    writer.write(Character.toChars(codepoint));
                } else if (codepoint < 0) {
                    int[] codepoints = symbols.DOUBLE_CODEPOINTS[((-1) * codepoint) - 1];
                    if (codepoints[0] > 65535) {
                        writer.write(Character.toChars(codepoints[0]));
                    } else {
                        writer.write((char) codepoints[0]);
                    }
                    if (codepoints[1] > 65535) {
                        writer.write(Character.toChars(codepoints[1]));
                    } else {
                        writer.write((char) codepoints[1]);
                    }
                } else {
                    writer.write((char) codepoint);
                }
                if (escapei > 0) {
                    writer.write(escapes, 0, escapei);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void unescape(char[] r6, int r7, int r8, java.io.Writer r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 820
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.unbescape.html.HtmlEscapeUtil.unescape(char[], int, int, java.io.Writer):void");
    }

    private static int codePointAt(char c1, char c2) {
        if (Character.isHighSurrogate(c1) && c2 >= 0 && Character.isLowSurrogate(c2)) {
            return Character.toCodePoint(c1, c2);
        }
        return c1;
    }
}
