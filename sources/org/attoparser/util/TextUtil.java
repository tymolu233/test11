package org.attoparser.util;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/attoparser-2.0.5.RELEASE.jar:org/attoparser/util/TextUtil.class */
public final class TextUtil {
    public static boolean equals(boolean caseSensitive, CharSequence text1, CharSequence text2) {
        if (text1 == null) {
            throw new IllegalArgumentException("First text being compared cannot be null");
        }
        if (text2 == null) {
            throw new IllegalArgumentException("Second text being compared cannot be null");
        }
        if (text1 == text2) {
            return true;
        }
        if ((text1 instanceof String) && (text2 instanceof String)) {
            return caseSensitive ? text1.equals(text2) : ((String) text1).equalsIgnoreCase((String) text2);
        }
        return equals(caseSensitive, text1, 0, text1.length(), text2, 0, text2.length());
    }

    public static boolean equals(boolean caseSensitive, CharSequence text1, char[] text2) {
        return equals(caseSensitive, text1, 0, text1.length(), text2, 0, text2.length);
    }

    public static boolean equals(boolean caseSensitive, char[] text1, char[] text2) {
        if (text1 == text2) {
            return true;
        }
        return equals(caseSensitive, text1, 0, text1.length, text2, 0, text2.length);
    }

    public static boolean equals(boolean caseSensitive, char[] text1, int text1Offset, int text1Len, char[] text2, int text2Offset, int text2Len) {
        if (text1 == null) {
            throw new IllegalArgumentException("First text buffer being compared cannot be null");
        }
        if (text2 == null) {
            throw new IllegalArgumentException("Second text buffer being compared cannot be null");
        }
        if (text1Len != text2Len) {
            return false;
        }
        if (text1 == text2 && text1Offset == text2Offset && text1Len == text2Len) {
            return true;
        }
        int n = text1Len;
        int i = 0;
        while (true) {
            int i2 = n;
            n--;
            if (i2 != 0) {
                char c1 = text1[text1Offset + i];
                char c2 = text2[text2Offset + i];
                if (c1 != c2) {
                    if (caseSensitive) {
                        return false;
                    }
                    char c12 = Character.toUpperCase(c1);
                    char c22 = Character.toUpperCase(c2);
                    if (c12 != c22 && Character.toLowerCase(c12) != Character.toLowerCase(c22)) {
                        return false;
                    }
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public static boolean equals(boolean caseSensitive, CharSequence text1, int text1Offset, int text1Len, char[] text2, int text2Offset, int text2Len) {
        if (text1 == null) {
            throw new IllegalArgumentException("First text being compared cannot be null");
        }
        if (text2 == null) {
            throw new IllegalArgumentException("Second text buffer being compared cannot be null");
        }
        if (text1Len != text2Len) {
            return false;
        }
        int n = text1Len;
        int i = 0;
        while (true) {
            int i2 = n;
            n--;
            if (i2 != 0) {
                char c1 = text1.charAt(text1Offset + i);
                char c2 = text2[text2Offset + i];
                if (c1 != c2) {
                    if (caseSensitive) {
                        return false;
                    }
                    char c12 = Character.toUpperCase(c1);
                    char c22 = Character.toUpperCase(c2);
                    if (c12 != c22 && Character.toLowerCase(c12) != Character.toLowerCase(c22)) {
                        return false;
                    }
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public static boolean equals(boolean caseSensitive, CharSequence text1, int text1Offset, int text1Len, CharSequence text2, int text2Offset, int text2Len) {
        if (text1 == null) {
            throw new IllegalArgumentException("First text being compared cannot be null");
        }
        if (text2 == null) {
            throw new IllegalArgumentException("Second text being compared cannot be null");
        }
        if (text1Len != text2Len) {
            return false;
        }
        if (text1 == text2 && text1Offset == text2Offset && text1Len == text2Len) {
            return true;
        }
        int n = text1Len;
        int i = 0;
        while (true) {
            int i2 = n;
            n--;
            if (i2 != 0) {
                char c1 = text1.charAt(text1Offset + i);
                char c2 = text2.charAt(text2Offset + i);
                if (c1 != c2) {
                    if (caseSensitive) {
                        return false;
                    }
                    char c12 = Character.toUpperCase(c1);
                    char c22 = Character.toUpperCase(c2);
                    if (c12 != c22 && Character.toLowerCase(c12) != Character.toLowerCase(c22)) {
                        return false;
                    }
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public static boolean startsWith(boolean caseSensitive, CharSequence text, CharSequence prefix) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        if (prefix == null) {
            throw new IllegalArgumentException("Prefix cannot be null");
        }
        if ((text instanceof String) && (prefix instanceof String)) {
            return caseSensitive ? ((String) text).startsWith((String) prefix) : startsWith(caseSensitive, text, 0, text.length(), prefix, 0, prefix.length());
        }
        return startsWith(caseSensitive, text, 0, text.length(), prefix, 0, prefix.length());
    }

    public static boolean startsWith(boolean caseSensitive, CharSequence text, char[] prefix) {
        return startsWith(caseSensitive, text, 0, text.length(), prefix, 0, prefix.length);
    }

    public static boolean startsWith(boolean caseSensitive, char[] text, char[] prefix) {
        return startsWith(caseSensitive, text, 0, text.length, prefix, 0, prefix.length);
    }

    public static boolean startsWith(boolean caseSensitive, char[] text, int textOffset, int textLen, char[] prefix, int prefixOffset, int prefixLen) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        if (prefix == null) {
            throw new IllegalArgumentException("Prefix cannot be null");
        }
        if (textLen < prefixLen) {
            return false;
        }
        int n = prefixLen;
        int i = 0;
        while (true) {
            int i2 = n;
            n--;
            if (i2 != 0) {
                char c1 = text[textOffset + i];
                char c2 = prefix[prefixOffset + i];
                if (c1 != c2) {
                    if (caseSensitive) {
                        return false;
                    }
                    char c12 = Character.toUpperCase(c1);
                    char c22 = Character.toUpperCase(c2);
                    if (c12 != c22 && Character.toLowerCase(c12) != Character.toLowerCase(c22)) {
                        return false;
                    }
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public static boolean startsWith(boolean caseSensitive, CharSequence text, int textOffset, int textLen, char[] prefix, int prefixOffset, int prefixLen) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        if (prefix == null) {
            throw new IllegalArgumentException("Prefix cannot be null");
        }
        if (textLen < prefixLen) {
            return false;
        }
        int n = prefixLen;
        int i = 0;
        while (true) {
            int i2 = n;
            n--;
            if (i2 != 0) {
                char c1 = text.charAt(textOffset + i);
                char c2 = prefix[prefixOffset + i];
                if (c1 != c2) {
                    if (caseSensitive) {
                        return false;
                    }
                    char c12 = Character.toUpperCase(c1);
                    char c22 = Character.toUpperCase(c2);
                    if (c12 != c22 && Character.toLowerCase(c12) != Character.toLowerCase(c22)) {
                        return false;
                    }
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public static boolean startsWith(boolean caseSensitive, char[] text, int textOffset, int textLen, CharSequence prefix, int prefixOffset, int prefixLen) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        if (prefix == null) {
            throw new IllegalArgumentException("Prefix cannot be null");
        }
        if (textLen < prefixLen) {
            return false;
        }
        int n = prefixLen;
        int i = 0;
        while (true) {
            int i2 = n;
            n--;
            if (i2 != 0) {
                char c1 = text[textOffset + i];
                char c2 = prefix.charAt(prefixOffset + i);
                if (c1 != c2) {
                    if (caseSensitive) {
                        return false;
                    }
                    char c12 = Character.toUpperCase(c1);
                    char c22 = Character.toUpperCase(c2);
                    if (c12 != c22 && Character.toLowerCase(c12) != Character.toLowerCase(c22)) {
                        return false;
                    }
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public static boolean startsWith(boolean caseSensitive, CharSequence text, int textOffset, int textLen, CharSequence prefix, int prefixOffset, int prefixLen) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        if (prefix == null) {
            throw new IllegalArgumentException("Prefix cannot be null");
        }
        if (textLen < prefixLen) {
            return false;
        }
        int n = prefixLen;
        int i = 0;
        while (true) {
            int i2 = n;
            n--;
            if (i2 != 0) {
                char c1 = text.charAt(textOffset + i);
                char c2 = prefix.charAt(prefixOffset + i);
                if (c1 != c2) {
                    if (caseSensitive) {
                        return false;
                    }
                    char c12 = Character.toUpperCase(c1);
                    char c22 = Character.toUpperCase(c2);
                    if (c12 != c22 && Character.toLowerCase(c12) != Character.toLowerCase(c22)) {
                        return false;
                    }
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public static boolean endsWith(boolean caseSensitive, CharSequence text, CharSequence suffix) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        if (suffix == null) {
            throw new IllegalArgumentException("Suffix cannot be null");
        }
        if ((text instanceof String) && (suffix instanceof String)) {
            return caseSensitive ? ((String) text).endsWith((String) suffix) : endsWith(caseSensitive, text, 0, text.length(), suffix, 0, suffix.length());
        }
        return endsWith(caseSensitive, text, 0, text.length(), suffix, 0, suffix.length());
    }

    public static boolean endsWith(boolean caseSensitive, CharSequence text, char[] suffix) {
        return endsWith(caseSensitive, text, 0, text.length(), suffix, 0, suffix.length);
    }

    public static boolean endsWith(boolean caseSensitive, char[] text, char[] suffix) {
        return endsWith(caseSensitive, text, 0, text.length, suffix, 0, suffix.length);
    }

    public static boolean endsWith(boolean caseSensitive, char[] text, int textOffset, int textLen, char[] suffix, int suffixOffset, int suffixLen) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        if (suffix == null) {
            throw new IllegalArgumentException("Suffix cannot be null");
        }
        if (textLen < suffixLen) {
            return false;
        }
        int textReverseOffset = (textOffset + textLen) - 1;
        int suffixReverseOffset = (suffixOffset + suffixLen) - 1;
        int n = suffixLen;
        int i = 0;
        while (true) {
            int i2 = n;
            n--;
            if (i2 != 0) {
                char c1 = text[textReverseOffset - i];
                char c2 = suffix[suffixReverseOffset - i];
                if (c1 != c2) {
                    if (caseSensitive) {
                        return false;
                    }
                    char c12 = Character.toUpperCase(c1);
                    char c22 = Character.toUpperCase(c2);
                    if (c12 != c22 && Character.toLowerCase(c12) != Character.toLowerCase(c22)) {
                        return false;
                    }
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public static boolean endsWith(boolean caseSensitive, CharSequence text, int textOffset, int textLen, char[] suffix, int suffixOffset, int suffixLen) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        if (suffix == null) {
            throw new IllegalArgumentException("Suffix cannot be null");
        }
        if (textLen < suffixLen) {
            return false;
        }
        int textReverseOffset = (textOffset + textLen) - 1;
        int suffixReverseOffset = (suffixOffset + suffixLen) - 1;
        int n = suffixLen;
        int i = 0;
        while (true) {
            int i2 = n;
            n--;
            if (i2 != 0) {
                char c1 = text.charAt(textReverseOffset - i);
                char c2 = suffix[suffixReverseOffset - i];
                if (c1 != c2) {
                    if (caseSensitive) {
                        return false;
                    }
                    char c12 = Character.toUpperCase(c1);
                    char c22 = Character.toUpperCase(c2);
                    if (c12 != c22 && Character.toLowerCase(c12) != Character.toLowerCase(c22)) {
                        return false;
                    }
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public static boolean endsWith(boolean caseSensitive, char[] text, int textOffset, int textLen, CharSequence suffix, int suffixOffset, int suffixLen) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        if (suffix == null) {
            throw new IllegalArgumentException("Suffix cannot be null");
        }
        if (textLen < suffixLen) {
            return false;
        }
        int textReverseOffset = (textOffset + textLen) - 1;
        int suffixReverseOffset = (suffixOffset + suffixLen) - 1;
        int n = suffixLen;
        int i = 0;
        while (true) {
            int i2 = n;
            n--;
            if (i2 != 0) {
                char c1 = text[textReverseOffset - i];
                char c2 = suffix.charAt(suffixReverseOffset - i);
                if (c1 != c2) {
                    if (caseSensitive) {
                        return false;
                    }
                    char c12 = Character.toUpperCase(c1);
                    char c22 = Character.toUpperCase(c2);
                    if (c12 != c22 && Character.toLowerCase(c12) != Character.toLowerCase(c22)) {
                        return false;
                    }
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public static boolean endsWith(boolean caseSensitive, CharSequence text, int textOffset, int textLen, CharSequence suffix, int suffixOffset, int suffixLen) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        if (suffix == null) {
            throw new IllegalArgumentException("Suffix cannot be null");
        }
        if (textLen < suffixLen) {
            return false;
        }
        int textReverseOffset = (textOffset + textLen) - 1;
        int suffixReverseOffset = (suffixOffset + suffixLen) - 1;
        int n = suffixLen;
        int i = 0;
        while (true) {
            int i2 = n;
            n--;
            if (i2 != 0) {
                char c1 = text.charAt(textReverseOffset - i);
                char c2 = suffix.charAt(suffixReverseOffset - i);
                if (c1 != c2) {
                    if (caseSensitive) {
                        return false;
                    }
                    char c12 = Character.toUpperCase(c1);
                    char c22 = Character.toUpperCase(c2);
                    if (c12 != c22 && Character.toLowerCase(c12) != Character.toLowerCase(c22)) {
                        return false;
                    }
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public static boolean contains(boolean caseSensitive, CharSequence text, CharSequence fragment) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        if (fragment == null) {
            throw new IllegalArgumentException("Fragment cannot be null");
        }
        if ((text instanceof String) && (fragment instanceof String)) {
            return caseSensitive ? ((String) text).contains(fragment) : contains(caseSensitive, text, 0, text.length(), fragment, 0, fragment.length());
        }
        return contains(caseSensitive, text, 0, text.length(), fragment, 0, fragment.length());
    }

    public static boolean contains(boolean caseSensitive, CharSequence text, char[] fragment) {
        return contains(caseSensitive, text, 0, text.length(), fragment, 0, fragment.length);
    }

    public static boolean contains(boolean caseSensitive, char[] text, char[] fragment) {
        return contains(caseSensitive, text, 0, text.length, fragment, 0, fragment.length);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean contains(boolean r4, char[] r5, int r6, int r7, char[] r8, int r9, int r10) {
        /*
            r0 = r5
            if (r0 != 0) goto Le
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1 = r0
            java.lang.String r2 = "Text cannot be null"
            r1.<init>(r2)
            throw r0
        Le:
            r0 = r8
            if (r0 != 0) goto L1d
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1 = r0
            java.lang.String r2 = "Fragment cannot be null"
            r1.<init>(r2)
            throw r0
        L1d:
            r0 = r7
            r1 = r10
            if (r0 >= r1) goto L25
            r0 = 0
            return r0
        L25:
            r0 = r10
            if (r0 != 0) goto L2c
            r0 = 1
            return r0
        L2c:
            r0 = 0
            r13 = r0
            r0 = 0
            r14 = r0
        L32:
            r0 = r13
            r1 = r7
            if (r0 >= r1) goto Lb0
            r0 = r5
            r1 = r6
            r2 = r13
            int r1 = r1 + r2
            char r0 = r0[r1]
            r11 = r0
            r0 = r8
            r1 = r9
            r2 = r14
            int r1 = r1 + r2
            char r0 = r0[r1]
            r12 = r0
            r0 = r11
            r1 = r12
            if (r0 != r1) goto L5d
            int r14 = r14 + 1
            r0 = r14
            r1 = r10
            if (r0 != r1) goto Laa
            r0 = 1
            return r0
        L5d:
            r0 = r4
            if (r0 != 0) goto L9b
            r0 = r11
            char r0 = java.lang.Character.toUpperCase(r0)
            r11 = r0
            r0 = r12
            char r0 = java.lang.Character.toUpperCase(r0)
            r12 = r0
            r0 = r11
            r1 = r12
            if (r0 != r1) goto L82
            int r14 = r14 + 1
            r0 = r14
            r1 = r10
            if (r0 != r1) goto Laa
            r0 = 1
            return r0
        L82:
            r0 = r11
            char r0 = java.lang.Character.toLowerCase(r0)
            r1 = r12
            char r1 = java.lang.Character.toLowerCase(r1)
            if (r0 != r1) goto L9b
            int r14 = r14 + 1
            r0 = r14
            r1 = r10
            if (r0 != r1) goto Laa
            r0 = 1
            return r0
        L9b:
            r0 = r14
            if (r0 <= 0) goto La7
            r0 = r13
            r1 = r14
            int r0 = r0 - r1
            r13 = r0
        La7:
            r0 = 0
            r14 = r0
        Laa:
            int r13 = r13 + 1
            goto L32
        Lb0:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.attoparser.util.TextUtil.contains(boolean, char[], int, int, char[], int, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean contains(boolean r4, java.lang.CharSequence r5, int r6, int r7, char[] r8, int r9, int r10) {
        /*
            r0 = r5
            if (r0 != 0) goto Le
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1 = r0
            java.lang.String r2 = "Text cannot be null"
            r1.<init>(r2)
            throw r0
        Le:
            r0 = r8
            if (r0 != 0) goto L1d
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1 = r0
            java.lang.String r2 = "Fragment cannot be null"
            r1.<init>(r2)
            throw r0
        L1d:
            r0 = r7
            r1 = r10
            if (r0 >= r1) goto L25
            r0 = 0
            return r0
        L25:
            r0 = r10
            if (r0 != 0) goto L2c
            r0 = 1
            return r0
        L2c:
            r0 = 0
            r13 = r0
            r0 = 0
            r14 = r0
        L32:
            r0 = r13
            r1 = r7
            if (r0 >= r1) goto Lb4
            r0 = r5
            r1 = r6
            r2 = r13
            int r1 = r1 + r2
            char r0 = r0.charAt(r1)
            r11 = r0
            r0 = r8
            r1 = r9
            r2 = r14
            int r1 = r1 + r2
            char r0 = r0[r1]
            r12 = r0
            r0 = r11
            r1 = r12
            if (r0 != r1) goto L61
            int r14 = r14 + 1
            r0 = r14
            r1 = r10
            if (r0 != r1) goto Lae
            r0 = 1
            return r0
        L61:
            r0 = r4
            if (r0 != 0) goto L9f
            r0 = r11
            char r0 = java.lang.Character.toUpperCase(r0)
            r11 = r0
            r0 = r12
            char r0 = java.lang.Character.toUpperCase(r0)
            r12 = r0
            r0 = r11
            r1 = r12
            if (r0 != r1) goto L86
            int r14 = r14 + 1
            r0 = r14
            r1 = r10
            if (r0 != r1) goto Lae
            r0 = 1
            return r0
        L86:
            r0 = r11
            char r0 = java.lang.Character.toLowerCase(r0)
            r1 = r12
            char r1 = java.lang.Character.toLowerCase(r1)
            if (r0 != r1) goto L9f
            int r14 = r14 + 1
            r0 = r14
            r1 = r10
            if (r0 != r1) goto Lae
            r0 = 1
            return r0
        L9f:
            r0 = r14
            if (r0 <= 0) goto Lab
            r0 = r13
            r1 = r14
            int r0 = r0 - r1
            r13 = r0
        Lab:
            r0 = 0
            r14 = r0
        Lae:
            int r13 = r13 + 1
            goto L32
        Lb4:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.attoparser.util.TextUtil.contains(boolean, java.lang.CharSequence, int, int, char[], int, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean contains(boolean r4, char[] r5, int r6, int r7, java.lang.CharSequence r8, int r9, int r10) {
        /*
            r0 = r5
            if (r0 != 0) goto Le
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1 = r0
            java.lang.String r2 = "Text cannot be null"
            r1.<init>(r2)
            throw r0
        Le:
            r0 = r8
            if (r0 != 0) goto L1d
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1 = r0
            java.lang.String r2 = "Fragment cannot be null"
            r1.<init>(r2)
            throw r0
        L1d:
            r0 = r7
            r1 = r10
            if (r0 >= r1) goto L25
            r0 = 0
            return r0
        L25:
            r0 = r10
            if (r0 != 0) goto L2c
            r0 = 1
            return r0
        L2c:
            r0 = 0
            r13 = r0
            r0 = 0
            r14 = r0
        L32:
            r0 = r13
            r1 = r7
            if (r0 >= r1) goto Lb4
            r0 = r5
            r1 = r6
            r2 = r13
            int r1 = r1 + r2
            char r0 = r0[r1]
            r11 = r0
            r0 = r8
            r1 = r9
            r2 = r14
            int r1 = r1 + r2
            char r0 = r0.charAt(r1)
            r12 = r0
            r0 = r11
            r1 = r12
            if (r0 != r1) goto L61
            int r14 = r14 + 1
            r0 = r14
            r1 = r10
            if (r0 != r1) goto Lae
            r0 = 1
            return r0
        L61:
            r0 = r4
            if (r0 != 0) goto L9f
            r0 = r11
            char r0 = java.lang.Character.toUpperCase(r0)
            r11 = r0
            r0 = r12
            char r0 = java.lang.Character.toUpperCase(r0)
            r12 = r0
            r0 = r11
            r1 = r12
            if (r0 != r1) goto L86
            int r14 = r14 + 1
            r0 = r14
            r1 = r10
            if (r0 != r1) goto Lae
            r0 = 1
            return r0
        L86:
            r0 = r11
            char r0 = java.lang.Character.toLowerCase(r0)
            r1 = r12
            char r1 = java.lang.Character.toLowerCase(r1)
            if (r0 != r1) goto L9f
            int r14 = r14 + 1
            r0 = r14
            r1 = r10
            if (r0 != r1) goto Lae
            r0 = 1
            return r0
        L9f:
            r0 = r14
            if (r0 <= 0) goto Lab
            r0 = r13
            r1 = r14
            int r0 = r0 - r1
            r13 = r0
        Lab:
            r0 = 0
            r14 = r0
        Lae:
            int r13 = r13 + 1
            goto L32
        Lb4:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.attoparser.util.TextUtil.contains(boolean, char[], int, int, java.lang.CharSequence, int, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean contains(boolean r4, java.lang.CharSequence r5, int r6, int r7, java.lang.CharSequence r8, int r9, int r10) {
        /*
            r0 = r5
            if (r0 != 0) goto Le
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1 = r0
            java.lang.String r2 = "Text cannot be null"
            r1.<init>(r2)
            throw r0
        Le:
            r0 = r8
            if (r0 != 0) goto L1d
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1 = r0
            java.lang.String r2 = "Fragment cannot be null"
            r1.<init>(r2)
            throw r0
        L1d:
            r0 = r7
            r1 = r10
            if (r0 >= r1) goto L25
            r0 = 0
            return r0
        L25:
            r0 = r10
            if (r0 != 0) goto L2c
            r0 = 1
            return r0
        L2c:
            r0 = 0
            r13 = r0
            r0 = 0
            r14 = r0
        L32:
            r0 = r13
            r1 = r7
            if (r0 >= r1) goto Lb8
            r0 = r5
            r1 = r6
            r2 = r13
            int r1 = r1 + r2
            char r0 = r0.charAt(r1)
            r11 = r0
            r0 = r8
            r1 = r9
            r2 = r14
            int r1 = r1 + r2
            char r0 = r0.charAt(r1)
            r12 = r0
            r0 = r11
            r1 = r12
            if (r0 != r1) goto L65
            int r14 = r14 + 1
            r0 = r14
            r1 = r10
            if (r0 != r1) goto Lb2
            r0 = 1
            return r0
        L65:
            r0 = r4
            if (r0 != 0) goto La3
            r0 = r11
            char r0 = java.lang.Character.toUpperCase(r0)
            r11 = r0
            r0 = r12
            char r0 = java.lang.Character.toUpperCase(r0)
            r12 = r0
            r0 = r11
            r1 = r12
            if (r0 != r1) goto L8a
            int r14 = r14 + 1
            r0 = r14
            r1 = r10
            if (r0 != r1) goto Lb2
            r0 = 1
            return r0
        L8a:
            r0 = r11
            char r0 = java.lang.Character.toLowerCase(r0)
            r1 = r12
            char r1 = java.lang.Character.toLowerCase(r1)
            if (r0 != r1) goto La3
            int r14 = r14 + 1
            r0 = r14
            r1 = r10
            if (r0 != r1) goto Lb2
            r0 = 1
            return r0
        La3:
            r0 = r14
            if (r0 <= 0) goto Laf
            r0 = r13
            r1 = r14
            int r0 = r0 - r1
            r13 = r0
        Laf:
            r0 = 0
            r14 = r0
        Lb2:
            int r13 = r13 + 1
            goto L32
        Lb8:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.attoparser.util.TextUtil.contains(boolean, java.lang.CharSequence, int, int, java.lang.CharSequence, int, int):boolean");
    }

    public static int compareTo(boolean caseSensitive, CharSequence text1, CharSequence text2) {
        if (text1 == null) {
            throw new IllegalArgumentException("First text being compared cannot be null");
        }
        if (text2 == null) {
            throw new IllegalArgumentException("Second text being compared cannot be null");
        }
        if ((text1 instanceof String) && (text2 instanceof String)) {
            return caseSensitive ? ((String) text1).compareTo((String) text2) : ((String) text1).compareToIgnoreCase((String) text2);
        }
        return compareTo(caseSensitive, text1, 0, text1.length(), text2, 0, text2.length());
    }

    public static int compareTo(boolean caseSensitive, CharSequence text1, char[] text2) {
        return compareTo(caseSensitive, text1, 0, text1.length(), text2, 0, text2.length);
    }

    public static int compareTo(boolean caseSensitive, char[] text1, char[] text2) {
        return compareTo(caseSensitive, text1, 0, text1.length, text2, 0, text2.length);
    }

    public static int compareTo(boolean caseSensitive, char[] text1, int text1Offset, int text1Len, char[] text2, int text2Offset, int text2Len) {
        char c1;
        char c2;
        if (text1 == null) {
            throw new IllegalArgumentException("First text buffer being compared cannot be null");
        }
        if (text2 == null) {
            throw new IllegalArgumentException("Second text buffer being compared cannot be null");
        }
        if (text1 == text2 && text1Offset == text2Offset && text1Len == text2Len) {
            return 0;
        }
        int n = Math.min(text1Len, text2Len);
        int i = 0;
        while (true) {
            int i2 = n;
            n--;
            if (i2 != 0) {
                char c12 = text1[text1Offset + i];
                char c22 = text2[text2Offset + i];
                if (c12 != c22) {
                    if (caseSensitive) {
                        return c12 - c22;
                    }
                    char c13 = Character.toUpperCase(c12);
                    char c23 = Character.toUpperCase(c22);
                    if (c13 != c23 && (c1 = Character.toLowerCase(c13)) != (c2 = Character.toLowerCase(c23))) {
                        return c1 - c2;
                    }
                }
                i++;
            } else {
                return text1Len - text2Len;
            }
        }
    }

    public static int compareTo(boolean caseSensitive, CharSequence text1, int text1Offset, int text1Len, char[] text2, int text2Offset, int text2Len) {
        char c1;
        char c2;
        if (text1 == null) {
            throw new IllegalArgumentException("First text being compared cannot be null");
        }
        if (text2 == null) {
            throw new IllegalArgumentException("Second text buffer being compared cannot be null");
        }
        int n = Math.min(text1Len, text2Len);
        int i = 0;
        while (true) {
            int i2 = n;
            n--;
            if (i2 != 0) {
                char c12 = text1.charAt(text1Offset + i);
                char c22 = text2[text2Offset + i];
                if (c12 != c22) {
                    if (caseSensitive) {
                        return c12 - c22;
                    }
                    char c13 = Character.toUpperCase(c12);
                    char c23 = Character.toUpperCase(c22);
                    if (c13 != c23 && (c1 = Character.toLowerCase(c13)) != (c2 = Character.toLowerCase(c23))) {
                        return c1 - c2;
                    }
                }
                i++;
            } else {
                return text1Len - text2Len;
            }
        }
    }

    public static int compareTo(boolean caseSensitive, CharSequence text1, int text1Offset, int text1Len, CharSequence text2, int text2Offset, int text2Len) {
        char c1;
        char c2;
        if (text1 == null) {
            throw new IllegalArgumentException("First text being compared cannot be null");
        }
        if (text2 == null) {
            throw new IllegalArgumentException("Second text being compared cannot be null");
        }
        if (text1 == text2 && text1Offset == text2Offset && text1Len == text2Len) {
            return 0;
        }
        int n = Math.min(text1Len, text2Len);
        int i = 0;
        while (true) {
            int i2 = n;
            n--;
            if (i2 != 0) {
                char c12 = text1.charAt(text1Offset + i);
                char c22 = text2.charAt(text2Offset + i);
                if (c12 != c22) {
                    if (caseSensitive) {
                        return c12 - c22;
                    }
                    char c13 = Character.toUpperCase(c12);
                    char c23 = Character.toUpperCase(c22);
                    if (c13 != c23 && (c1 = Character.toLowerCase(c13)) != (c2 = Character.toLowerCase(c23))) {
                        return c1 - c2;
                    }
                }
                i++;
            } else {
                return text1Len - text2Len;
            }
        }
    }

    public static int binarySearch(boolean caseSensitive, char[][] values, char[] text, int textOffset, int textLen) {
        if (values == null) {
            throw new IllegalArgumentException("Values array cannot be null");
        }
        return binarySearch(caseSensitive, values, 0, values.length, text, textOffset, textLen);
    }

    public static int binarySearch(boolean caseSensitive, char[][] values, CharSequence text, int textOffset, int textLen) {
        if (values == null) {
            throw new IllegalArgumentException("Values array cannot be null");
        }
        return binarySearch(caseSensitive, values, 0, values.length, text, textOffset, textLen);
    }

    public static int binarySearch(boolean caseSensitive, CharSequence[] values, char[] text, int textOffset, int textLen) {
        if (values == null) {
            throw new IllegalArgumentException("Values array cannot be null");
        }
        return binarySearch(caseSensitive, values, 0, values.length, text, textOffset, textLen);
    }

    public static int binarySearch(boolean caseSensitive, CharSequence[] values, CharSequence text, int textOffset, int textLen) {
        if (values == null) {
            throw new IllegalArgumentException("Values array cannot be null");
        }
        return binarySearch(caseSensitive, values, 0, values.length, text, textOffset, textLen);
    }

    public static int binarySearch(boolean caseSensitive, char[][] values, int valuesOffset, int valuesLen, char[] text, int textOffset, int textLen) {
        if (values == null) {
            throw new IllegalArgumentException("Values array cannot be null");
        }
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        int low = valuesOffset;
        int high = (valuesOffset + valuesLen) - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            char[] midVal = values[mid];
            int cmp = compareTo(caseSensitive, midVal, 0, midVal.length, text, textOffset, textLen);
            if (cmp < 0) {
                low = mid + 1;
            } else if (cmp > 0) {
                high = mid - 1;
            } else {
                return mid;
            }
        }
        return -(low + 1);
    }

    public static int binarySearch(boolean caseSensitive, char[][] values, int valuesOffset, int valuesLen, CharSequence text, int textOffset, int textLen) {
        if (values == null) {
            throw new IllegalArgumentException("Values array cannot be null");
        }
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        int low = valuesOffset;
        int high = (valuesOffset + valuesLen) - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            char[] midVal = values[mid];
            int cmp = compareTo(caseSensitive, text, textOffset, textLen, midVal, 0, midVal.length);
            if (cmp > 0) {
                low = mid + 1;
            } else if (cmp < 0) {
                high = mid - 1;
            } else {
                return mid;
            }
        }
        return -(low + 1);
    }

    public static int binarySearch(boolean caseSensitive, CharSequence[] values, int valuesOffset, int valuesLen, char[] text, int textOffset, int textLen) {
        if (values == null) {
            throw new IllegalArgumentException("Values array cannot be null");
        }
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        int low = valuesOffset;
        int high = (valuesOffset + valuesLen) - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            CharSequence midVal = values[mid];
            int cmp = compareTo(caseSensitive, midVal, 0, midVal.length(), text, textOffset, textLen);
            if (cmp < 0) {
                low = mid + 1;
            } else if (cmp > 0) {
                high = mid - 1;
            } else {
                return mid;
            }
        }
        return -(low + 1);
    }

    public static int binarySearch(boolean caseSensitive, CharSequence[] values, int valuesOffset, int valuesLen, CharSequence text, int textOffset, int textLen) {
        if (values == null) {
            throw new IllegalArgumentException("Values array cannot be null");
        }
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        int low = valuesOffset;
        int high = (valuesOffset + valuesLen) - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            CharSequence midVal = values[mid];
            int cmp = compareTo(caseSensitive, text, textOffset, textLen, midVal, 0, midVal.length());
            if (cmp > 0) {
                low = mid + 1;
            } else if (cmp < 0) {
                high = mid - 1;
            } else {
                return mid;
            }
        }
        return -(low + 1);
    }

    public static int hashCode(char[] text, int textOffset, int textLen) {
        int h = 0;
        int off = textOffset;
        for (int i = 0; i < textLen; i++) {
            int i2 = off;
            off++;
            h = (31 * h) + text[i2];
        }
        return h;
    }

    public static int hashCode(CharSequence text) {
        return hashCodePart(0, text);
    }

    public static int hashCode(CharSequence text, int beginIndex, int endIndex) {
        return hashCodePart(0, text, beginIndex, endIndex);
    }

    public static int hashCode(CharSequence text0, CharSequence text1) {
        return hashCodePart(hashCodePart(0, text0), text1);
    }

    public static int hashCode(CharSequence text0, CharSequence text1, CharSequence text2) {
        return hashCodePart(hashCodePart(hashCodePart(0, text0), text1), text2);
    }

    public static int hashCode(CharSequence text0, CharSequence text1, CharSequence text2, CharSequence text3) {
        return hashCodePart(hashCodePart(hashCodePart(hashCodePart(0, text0), text1), text2), text3);
    }

    public static int hashCode(CharSequence text0, CharSequence text1, CharSequence text2, CharSequence text3, CharSequence text4) {
        return hashCodePart(hashCodePart(hashCodePart(hashCodePart(hashCodePart(0, text0), text1), text2), text3), text4);
    }

    private static int hashCodePart(int h, CharSequence text) {
        return hashCodePart(h, text, 0, text.length());
    }

    private static int hashCodePart(int h, CharSequence text, int beginIndex, int endIndex) {
        if (h == 0 && beginIndex == 0 && endIndex == text.length() && (text instanceof String)) {
            return text.hashCode();
        }
        int hh = h;
        for (int i = beginIndex; i < endIndex; i++) {
            hh = (31 * hh) + text.charAt(i);
        }
        return hh;
    }

    private TextUtil() {
    }
}
