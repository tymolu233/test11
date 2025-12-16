package org.apache.pdfbox.pdfparser;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.util.Charsets;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdfparser/BaseParser.class */
public abstract class BaseParser {
    private static final long OBJECT_NUMBER_THRESHOLD = 10000000000L;
    private static final long GENERATION_NUMBER_THRESHOLD = 65535;
    private final CharsetDecoder utf8Decoder = Charsets.UTF_8.newDecoder();

    /* renamed from: E */
    protected static final int f391E = 101;

    /* renamed from: N */
    protected static final int f392N = 110;

    /* renamed from: D */
    protected static final int f393D = 100;

    /* renamed from: S */
    protected static final int f394S = 115;

    /* renamed from: T */
    protected static final int f395T = 116;

    /* renamed from: R */
    protected static final int f396R = 114;

    /* renamed from: A */
    protected static final int f397A = 97;

    /* renamed from: M */
    protected static final int f398M = 109;

    /* renamed from: O */
    protected static final int f399O = 111;

    /* renamed from: B */
    protected static final int f400B = 98;

    /* renamed from: J */
    protected static final int f401J = 106;
    public static final String DEF = "def";
    protected static final String ENDOBJ_STRING = "endobj";
    protected static final String ENDSTREAM_STRING = "endstream";
    protected static final String STREAM_STRING = "stream";
    private static final String TRUE = "true";
    private static final String FALSE = "false";
    private static final String NULL = "null";
    protected static final byte ASCII_LF = 10;
    protected static final byte ASCII_CR = 13;
    private static final byte ASCII_ZERO = 48;
    private static final byte ASCII_NINE = 57;
    private static final byte ASCII_SPACE = 32;
    final SequentialSource seqSource;
    protected COSDocument document;
    static final int MAX_LENGTH_LONG = Long.toString(Long.MAX_VALUE).length();
    private static final Log LOG = LogFactory.getLog((Class<?>) BaseParser.class);

    BaseParser(SequentialSource pdfSource) {
        this.seqSource = pdfSource;
    }

    private static boolean isHexDigit(char ch2) {
        return isDigit(ch2) || (ch2 >= 'a' && ch2 <= 'f') || (ch2 >= 'A' && ch2 <= 'F');
    }

    private COSBase parseCOSDictionaryValue() throws IOException {
        long numOffset = this.seqSource.getPosition();
        COSBase value = parseDirObject();
        skipSpaces();
        if (!(value instanceof COSNumber) || !isDigit()) {
            return value;
        }
        long genOffset = this.seqSource.getPosition();
        COSBase generationNumber = parseDirObject();
        skipSpaces();
        readExpectedChar('R');
        if (!(value instanceof COSInteger)) {
            LOG.error("expected number, actual=" + value + " at offset " + numOffset);
            return COSNull.NULL;
        }
        if (!(generationNumber instanceof COSInteger)) {
            LOG.error("expected number, actual=" + generationNumber + " at offset " + genOffset);
            return COSNull.NULL;
        }
        long objNumber = ((COSInteger) value).longValue();
        if (objNumber <= 0) {
            LOG.warn("invalid object number value =" + objNumber + " at offset " + numOffset);
            return COSNull.NULL;
        }
        int genNumber = ((COSInteger) generationNumber).intValue();
        if (genNumber < 0) {
            LOG.error("invalid generation number value =" + genNumber + " at offset " + numOffset);
            return COSNull.NULL;
        }
        return getObjectFromPool(new COSObjectKey(objNumber, genNumber));
    }

    private COSBase getObjectFromPool(COSObjectKey key) throws IOException {
        if (this.document == null) {
            throw new IOException("object reference " + key + " at offset " + this.seqSource.getPosition() + " in content stream");
        }
        return this.document.getObjectFromPool(key);
    }

    protected COSDictionary parseCOSDictionary() throws IOException {
        readExpectedChar('<');
        readExpectedChar('<');
        skipSpaces();
        COSDictionary obj = new COSDictionary();
        boolean done = false;
        while (!done) {
            skipSpaces();
            char c = (char) this.seqSource.peek();
            if (c == '>') {
                done = true;
            } else if (c == '/') {
                if (!parseCOSDictionaryNameValuePair(obj)) {
                    return obj;
                }
            } else {
                LOG.warn("Invalid dictionary, found: '" + c + "' but expected: '/' at offset " + this.seqSource.getPosition());
                if (readUntilEndOfCOSDictionary()) {
                    return obj;
                }
            }
        }
        try {
            readExpectedChar('>');
            readExpectedChar('>');
        } catch (IOException e) {
            LOG.warn("Invalid dictionary, can't find end of dictionary at offset " + this.seqSource.getPosition());
        }
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x00e2, code lost:
    
        if (r4 != (-1)) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x00e5, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x00e7, code lost:
    
        r3.seqSource.unread(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x00f2, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean readUntilEndOfCOSDictionary() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.pdfbox.pdfparser.BaseParser.readUntilEndOfCOSDictionary():boolean");
    }

    private boolean parseCOSDictionaryNameValuePair(COSDictionary obj) throws IOException {
        COSName key = parseCOSName();
        if (key == null || key.getName().isEmpty()) {
            LOG.warn("Empty COSName at offset " + this.seqSource.getPosition());
        }
        COSBase value = parseCOSDictionaryValue();
        skipSpaces();
        if (value == null) {
            LOG.warn("Bad dictionary declaration at offset " + this.seqSource.getPosition());
            return false;
        }
        if ((value instanceof COSInteger) && !((COSInteger) value).isValid()) {
            LOG.warn("Skipped out of range number value at offset " + this.seqSource.getPosition());
            return true;
        }
        value.setDirect(true);
        obj.setItem(key, value);
        return true;
    }

    protected void skipWhiteSpaces() throws IOException {
        int whitespace;
        int i = this.seqSource.read();
        while (true) {
            whitespace = i;
            if (32 != whitespace) {
                break;
            } else {
                i = this.seqSource.read();
            }
        }
        if (13 == whitespace) {
            int whitespace2 = this.seqSource.read();
            if (10 != whitespace2) {
                this.seqSource.unread(whitespace2);
                return;
            }
            return;
        }
        if (10 != whitespace) {
            this.seqSource.unread(whitespace);
        }
    }

    private int checkForEndOfString(int bracesParameter) throws IOException {
        if (bracesParameter == 0) {
            return 0;
        }
        byte[] nextThreeBytes = new byte[3];
        int amountRead = this.seqSource.read(nextThreeBytes);
        if (amountRead > 0) {
            this.seqSource.unread(nextThreeBytes, 0, amountRead);
        }
        if (amountRead < 3) {
            return bracesParameter;
        }
        if ((nextThreeBytes[0] == 13 || nextThreeBytes[0] == 10) && (nextThreeBytes[1] == 47 || nextThreeBytes[1] == 62)) {
            return 0;
        }
        if (nextThreeBytes[0] == 13 && nextThreeBytes[1] == 10 && (nextThreeBytes[2] == 47 || nextThreeBytes[2] == 62)) {
            return 0;
        }
        return bracesParameter;
    }

    protected COSString parseCOSString() throws IOException, NumberFormatException {
        int c;
        int c2;
        char nextChar = (char) this.seqSource.read();
        if (nextChar == '<') {
            return parseCOSHexString();
        }
        if (nextChar != '(') {
            throw new IOException("parseCOSString string should start with '(' or '<' and not '" + nextChar + "' at offset " + this.seqSource.getPosition());
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        int braces = 1;
        int i = this.seqSource.read();
        while (true) {
            c = i;
            if (braces > 0 && c != -1) {
                char ch2 = (char) c;
                int nextc = -2;
                if (ch2 == ')') {
                    braces = checkForEndOfString(braces - 1);
                    if (braces != 0) {
                        out.write(ch2);
                    }
                } else if (ch2 == '(') {
                    braces++;
                    out.write(ch2);
                } else if (ch2 == '\\') {
                    char next = (char) this.seqSource.read();
                    switch (next) {
                        case '\n':
                        case '\r':
                            int i2 = this.seqSource.read();
                            while (true) {
                                c2 = i2;
                                if (isEOL(c2) && c2 != -1) {
                                    i2 = this.seqSource.read();
                                }
                            }
                            nextc = c2;
                            break;
                        case '(':
                        case '\\':
                            out.write(next);
                            break;
                        case ')':
                            braces = checkForEndOfString(braces);
                            if (braces != 0) {
                                out.write(next);
                                break;
                            } else {
                                out.write(92);
                                break;
                            }
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                            StringBuilder octal = new StringBuilder();
                            octal.append(next);
                            int c3 = this.seqSource.read();
                            char digit = (char) c3;
                            if (digit >= '0' && digit <= '7') {
                                octal.append(digit);
                                int c4 = this.seqSource.read();
                                char digit2 = (char) c4;
                                if (digit2 >= '0' && digit2 <= '7') {
                                    octal.append(digit2);
                                } else {
                                    nextc = c4;
                                }
                            } else {
                                nextc = c3;
                            }
                            try {
                                int character = Integer.parseInt(octal.toString(), 8);
                                out.write(character);
                                break;
                            } catch (NumberFormatException e) {
                                throw new IOException("Error: Expected octal character, actual='" + ((Object) octal) + OperatorName.SHOW_TEXT_LINE, e);
                            }
                            break;
                        case 'b':
                            out.write(8);
                            break;
                        case 'f':
                            out.write(12);
                            break;
                        case 'n':
                            out.write(10);
                            break;
                        case 'r':
                            out.write(13);
                            break;
                        case 't':
                            out.write(9);
                            break;
                        default:
                            out.write(next);
                            break;
                    }
                } else {
                    out.write(ch2);
                }
                if (nextc != -2) {
                    i = nextc;
                } else {
                    i = this.seqSource.read();
                }
            }
        }
        if (c != -1) {
            this.seqSource.unread(c);
        }
        return new COSString(out.toByteArray());
    }

    private COSString parseCOSHexString() throws IOException {
        int c;
        StringBuilder sBuf = new StringBuilder();
        while (true) {
            int c2 = this.seqSource.read();
            if (isHexDigit((char) c2)) {
                sBuf.append((char) c2);
            } else {
                if (c2 == 62) {
                    break;
                }
                if (c2 < 0) {
                    throw new IOException("Missing closing bracket for hex string. Reached EOS.");
                }
                if (c2 != 32 && c2 != 10 && c2 != 9 && c2 != 13 && c2 != 8 && c2 != 12) {
                    if (sBuf.length() % 2 != 0) {
                        sBuf.deleteCharAt(sBuf.length() - 1);
                    }
                    do {
                        c = this.seqSource.read();
                        if (c == 62) {
                            break;
                        }
                    } while (c >= 0);
                    if (c < 0) {
                        throw new IOException("Missing closing bracket for hex string. Reached EOS.");
                    }
                }
            }
        }
        return COSString.parseHex(sBuf.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0132, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected org.apache.pdfbox.cos.COSArray parseCOSArray() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.pdfbox.pdfparser.BaseParser.parseCOSArray():org.apache.pdfbox.cos.COSArray");
    }

    protected boolean isEndOfName(int ch2) {
        return ch2 == 32 || ch2 == 13 || ch2 == 10 || ch2 == 9 || ch2 == 62 || ch2 == 60 || ch2 == 91 || ch2 == 47 || ch2 == 93 || ch2 == 41 || ch2 == 40 || ch2 == 0 || ch2 == 12 || ch2 == 37;
    }

    protected COSName parseCOSName() throws IOException {
        String string;
        readExpectedChar('/');
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        int c = this.seqSource.read();
        while (c != -1) {
            int ch2 = c;
            if (ch2 == 35) {
                int ch1 = this.seqSource.read();
                int ch22 = this.seqSource.read();
                if (isHexDigit((char) ch1) && isHexDigit((char) ch22)) {
                    String hex = Character.toString((char) ch1) + ((char) ch22);
                    try {
                        buffer.write(Integer.parseInt(hex, 16));
                        c = this.seqSource.read();
                    } catch (NumberFormatException e) {
                        throw new IOException("Error: expected hex digit, actual='" + hex + OperatorName.SHOW_TEXT_LINE, e);
                    }
                } else {
                    if (ch22 == -1 || ch1 == -1) {
                        LOG.error("Premature EOF in BaseParser#parseCOSName");
                        c = -1;
                        break;
                    }
                    this.seqSource.unread(ch22);
                    c = ch1;
                    buffer.write(ch2);
                }
            } else {
                if (isEndOfName(ch2)) {
                    break;
                }
                buffer.write(ch2);
                c = this.seqSource.read();
            }
        }
        if (c != -1) {
            this.seqSource.unread(c);
        }
        byte[] bytes = buffer.toByteArray();
        if (isValidUTF8(bytes)) {
            string = new String(bytes, Charsets.UTF_8);
        } else {
            string = new String(bytes, Charsets.WINDOWS_1252);
        }
        return COSName.getPDFName(string);
    }

    private boolean isValidUTF8(byte[] input) throws CharacterCodingException {
        try {
            this.utf8Decoder.decode(ByteBuffer.wrap(input));
            return true;
        } catch (CharacterCodingException e) {
            return false;
        }
    }

    protected COSBoolean parseBoolean() throws IOException {
        COSBoolean retval;
        char c = (char) this.seqSource.peek();
        if (c == 't') {
            String trueString = new String(this.seqSource.readFully(4), Charsets.ISO_8859_1);
            if (!trueString.equals("true")) {
                throw new IOException("Error parsing boolean: expected='true' actual='" + trueString + "' at offset " + this.seqSource.getPosition());
            }
            retval = COSBoolean.TRUE;
        } else if (c == 'f') {
            String falseString = new String(this.seqSource.readFully(5), Charsets.ISO_8859_1);
            if (!falseString.equals("false")) {
                throw new IOException("Error parsing boolean: expected='true' actual='" + falseString + "' at offset " + this.seqSource.getPosition());
            }
            retval = COSBoolean.FALSE;
        } else {
            throw new IOException("Error parsing boolean expected='t or f' actual='" + c + "' at offset " + this.seqSource.getPosition());
        }
        return retval;
    }

    protected COSBase parseDirObject() throws IOException {
        skipSpaces();
        char c = (char) this.seqSource.peek();
        switch (c) {
            case '(':
                return parseCOSString();
            case '/':
                return parseCOSName();
            case '<':
                int leftBracket = this.seqSource.read();
                char c2 = (char) this.seqSource.peek();
                this.seqSource.unread(leftBracket);
                return c2 == '<' ? parseCOSDictionary() : parseCOSString();
            case 'R':
                this.seqSource.read();
                return new COSObject(null);
            case '[':
                return parseCOSArray();
            case 'f':
                String falseString = new String(this.seqSource.readFully(5), Charsets.ISO_8859_1);
                if (falseString.equals("false")) {
                    return COSBoolean.FALSE;
                }
                throw new IOException("expected false actual='" + falseString + "' " + this.seqSource + "' at offset " + this.seqSource.getPosition());
            case 'n':
                readExpectedString("null");
                return COSNull.NULL;
            case 't':
                String trueString = new String(this.seqSource.readFully(4), Charsets.ISO_8859_1);
                if (trueString.equals("true")) {
                    return COSBoolean.TRUE;
                }
                throw new IOException("expected true actual='" + trueString + "' " + this.seqSource + "' at offset " + this.seqSource.getPosition());
            case 65535:
                return null;
            default:
                if (Character.isDigit(c) || c == '-' || c == '+' || c == '.') {
                    return parseCOSNumber();
                }
                long startOffset = this.seqSource.getPosition();
                String badString = readString();
                if (badString.isEmpty()) {
                    int peek = this.seqSource.peek();
                    throw new IOException("Unknown dir object c='" + c + "' cInt=" + ((int) c) + " peek='" + ((char) peek) + "' peekInt=" + peek + " at offset " + this.seqSource.getPosition() + " (start offset: " + startOffset + ")");
                }
                if (ENDOBJ_STRING.equals(badString) || ENDSTREAM_STRING.equals(badString)) {
                    this.seqSource.unread(badString.getBytes(Charsets.ISO_8859_1));
                    return null;
                }
                LOG.warn("Skipped unexpected dir object = '" + badString + "' at offset " + this.seqSource.getPosition() + " (start offset: " + startOffset + ")");
                if (this instanceof PDFStreamParser) {
                    return null;
                }
                return COSNull.NULL;
        }
    }

    private COSNumber parseCOSNumber() throws IOException {
        int ic;
        StringBuilder buf = new StringBuilder();
        int i = this.seqSource.read();
        while (true) {
            ic = i;
            char c = (char) ic;
            if (!Character.isDigit(c) && c != '-' && c != '+' && c != '.' && c != 'E' && c != 'e') {
                break;
            }
            buf.append(c);
            i = this.seqSource.read();
        }
        if (ic != -1) {
            this.seqSource.unread(ic);
        }
        return COSNumber.get(buf.toString());
    }

    protected String readString() throws IOException {
        int c;
        skipSpaces();
        StringBuilder buffer = new StringBuilder();
        int i = this.seqSource.read();
        while (true) {
            c = i;
            if (isEndOfName((char) c) || c == -1) {
                break;
            }
            buffer.append((char) c);
            i = this.seqSource.read();
        }
        if (c != -1) {
            this.seqSource.unread(c);
        }
        return buffer.toString();
    }

    protected void readExpectedString(String expectedString) throws IOException {
        readExpectedString(expectedString.toCharArray(), false);
    }

    protected final void readExpectedString(char[] expectedString, boolean skipSpaces) throws IOException {
        skipSpaces();
        for (char c : expectedString) {
            if (this.seqSource.read() != c) {
                throw new IOException("Expected string '" + new String(expectedString) + "' but missed at character '" + c + "' at offset " + this.seqSource.getPosition());
            }
        }
        skipSpaces();
    }

    protected void readExpectedChar(char ec) throws IOException {
        char c = (char) this.seqSource.read();
        if (c != ec) {
            throw new IOException("expected='" + ec + "' actual='" + c + "' at offset " + this.seqSource.getPosition());
        }
    }

    protected String readString(int length) throws IOException {
        skipSpaces();
        int c = this.seqSource.read();
        StringBuilder buffer = new StringBuilder(length);
        while (!isWhitespace(c) && !isClosing(c) && c != -1 && buffer.length() < length && c != 91 && c != 60 && c != 40 && c != 47) {
            buffer.append((char) c);
            c = this.seqSource.read();
        }
        if (c != -1) {
            this.seqSource.unread(c);
        }
        return buffer.toString();
    }

    protected boolean isClosing() throws IOException {
        return isClosing(this.seqSource.peek());
    }

    protected boolean isClosing(int c) {
        return c == 93;
    }

    protected String readLine() throws IOException {
        int c;
        if (this.seqSource.isEOF()) {
            throw new IOException("Error: End-of-File, expected line at offset " + this.seqSource.getPosition());
        }
        StringBuilder buffer = new StringBuilder(11);
        while (true) {
            c = this.seqSource.read();
            if (c == -1 || isEOL(c)) {
                break;
            }
            buffer.append((char) c);
        }
        if (isCR(c) && isLF(this.seqSource.peek())) {
            this.seqSource.read();
        }
        return buffer.toString();
    }

    protected boolean isEOL() throws IOException {
        return isEOL(this.seqSource.peek());
    }

    protected boolean isEOL(int c) {
        return isLF(c) || isCR(c);
    }

    private boolean isLF(int c) {
        return 10 == c;
    }

    private boolean isCR(int c) {
        return 13 == c;
    }

    protected boolean isWhitespace() throws IOException {
        return isWhitespace(this.seqSource.peek());
    }

    protected boolean isWhitespace(int c) {
        return c == 0 || c == 9 || c == 12 || c == 10 || c == 13 || c == 32;
    }

    protected boolean isSpace() throws IOException {
        return isSpace(this.seqSource.peek());
    }

    protected boolean isSpace(int c) {
        return 32 == c;
    }

    protected boolean isDigit() throws IOException {
        return isDigit(this.seqSource.peek());
    }

    protected static boolean isDigit(int c) {
        return c >= 48 && c <= 57;
    }

    protected void skipSpaces() throws IOException {
        int c = this.seqSource.read();
        while (true) {
            if (!isWhitespace(c) && c != 37) {
                break;
            }
            if (c == 37) {
                int i = this.seqSource.read();
                while (true) {
                    c = i;
                    if (isEOL(c) || c == -1) {
                        break;
                    } else {
                        i = this.seqSource.read();
                    }
                }
            } else {
                c = this.seqSource.read();
            }
        }
        if (c != -1) {
            this.seqSource.unread(c);
        }
    }

    protected long readObjectNumber() throws IOException, NumberFormatException {
        long retval = readLong();
        if (retval < 0 || retval >= OBJECT_NUMBER_THRESHOLD) {
            throw new IOException("Object Number '" + retval + "' has more than 10 digits or is negative");
        }
        return retval;
    }

    protected int readGenerationNumber() throws IOException, NumberFormatException {
        int retval = readInt();
        if (retval < 0 || retval > GENERATION_NUMBER_THRESHOLD) {
            throw new IOException("Generation Number '" + retval + "' has more than 5 digits");
        }
        return retval;
    }

    protected int readInt() throws IOException, NumberFormatException {
        skipSpaces();
        StringBuilder intBuffer = readStringNumber();
        try {
            int retval = Integer.parseInt(intBuffer.toString());
            return retval;
        } catch (NumberFormatException e) {
            this.seqSource.unread(intBuffer.toString().getBytes(Charsets.ISO_8859_1));
            throw new IOException("Error: Expected an integer type at offset " + this.seqSource.getPosition() + ", instead got '" + ((Object) intBuffer) + OperatorName.SHOW_TEXT_LINE, e);
        }
    }

    protected long readLong() throws IOException, NumberFormatException {
        skipSpaces();
        StringBuilder longBuffer = readStringNumber();
        try {
            long retval = Long.parseLong(longBuffer.toString());
            return retval;
        } catch (NumberFormatException e) {
            this.seqSource.unread(longBuffer.toString().getBytes(Charsets.ISO_8859_1));
            throw new IOException("Error: Expected a long type at offset " + this.seqSource.getPosition() + ", instead got '" + ((Object) longBuffer) + OperatorName.SHOW_TEXT_LINE, e);
        }
    }

    protected final StringBuilder readStringNumber() throws IOException {
        StringBuilder buffer = new StringBuilder();
        do {
            int lastByte = this.seqSource.read();
            if (lastByte >= 48 && lastByte <= 57) {
                buffer.append((char) lastByte);
            } else {
                if (lastByte != -1) {
                    this.seqSource.unread(lastByte);
                }
                return buffer;
            }
        } while (buffer.length() <= MAX_LENGTH_LONG);
        throw new IOException("Number '" + ((Object) buffer) + "' is getting too long, stop reading at offset " + this.seqSource.getPosition());
    }
}
