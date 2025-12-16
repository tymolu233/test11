package org.owasp.encoder;

import java.io.IOException;
import java.io.Writer;
import java.nio.CharBuffer;
import java.nio.charset.CoderResult;
import org.springframework.beans.factory.xml.BeanDefinitionParserDelegate;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/Encode.class */
public final class Encode {
    private Encode() {
    }

    public static String forHtml(String input) {
        return forXml(input);
    }

    public static void forHtml(Writer out, String input) throws IOException {
        forXml(out, input);
    }

    public static String forHtmlContent(String input) {
        return forXmlContent(input);
    }

    public static void forHtmlContent(Writer out, String input) throws IOException {
        forXmlContent(out, input);
    }

    public static String forHtmlAttribute(String input) {
        return forXmlAttribute(input);
    }

    public static void forHtmlAttribute(Writer out, String input) throws IOException {
        forXmlAttribute(out, input);
    }

    public static String forHtmlUnquotedAttribute(String input) {
        return encode(Encoders.HTML_UNQUOTED_ATTRIBUTE_ENCODER, input);
    }

    public static void forHtmlUnquotedAttribute(Writer out, String input) throws IOException {
        encode(Encoders.HTML_UNQUOTED_ATTRIBUTE_ENCODER, out, input);
    }

    public static String forCssString(String input) {
        return encode(Encoders.CSS_STRING_ENCODER, input);
    }

    public static void forCssString(Writer out, String input) throws IOException {
        encode(Encoders.CSS_STRING_ENCODER, out, input);
    }

    public static String forCssUrl(String input) {
        return encode(Encoders.CSS_URL_ENCODER, input);
    }

    public static void forCssUrl(Writer out, String input) throws IOException {
        encode(Encoders.CSS_URL_ENCODER, out, input);
    }

    @Deprecated
    public static String forUri(String input) {
        return encode(Encoders.URI_ENCODER, input);
    }

    @Deprecated
    public static void forUri(Writer out, String input) throws IOException {
        encode(Encoders.URI_ENCODER, out, input);
    }

    public static String forUriComponent(String input) {
        return encode(Encoders.URI_COMPONENT_ENCODER, input);
    }

    public static void forUriComponent(Writer out, String input) throws IOException {
        encode(Encoders.URI_COMPONENT_ENCODER, out, input);
    }

    public static String forXml(String input) {
        return encode(Encoders.XML_ENCODER, input);
    }

    public static void forXml(Writer out, String input) throws IOException {
        encode(Encoders.XML_ENCODER, out, input);
    }

    public static String forXmlContent(String input) {
        return encode(Encoders.XML_CONTENT_ENCODER, input);
    }

    public static void forXmlContent(Writer out, String input) throws IOException {
        encode(Encoders.XML_CONTENT_ENCODER, out, input);
    }

    public static String forXmlAttribute(String input) {
        return encode(Encoders.XML_ATTRIBUTE_ENCODER, input);
    }

    public static void forXmlAttribute(Writer out, String input) throws IOException {
        encode(Encoders.XML_ATTRIBUTE_ENCODER, out, input);
    }

    public static String forXmlComment(String input) {
        return encode(Encoders.XML_COMMENT_ENCODER, input);
    }

    public static void forXmlComment(Writer out, String input) throws IOException {
        encode(Encoders.XML_COMMENT_ENCODER, out, input);
    }

    public static String forCDATA(String input) {
        return encode(Encoders.CDATA_ENCODER, input);
    }

    public static void forCDATA(Writer out, String input) throws IOException {
        encode(Encoders.CDATA_ENCODER, out, input);
    }

    public static String forJava(String input) {
        return encode(Encoders.JAVA_ENCODER, input);
    }

    public static void forJava(Writer out, String input) throws IOException {
        encode(Encoders.JAVA_ENCODER, out, input);
    }

    public static String forJavaScript(String input) {
        return encode(Encoders.JAVASCRIPT_ENCODER, input);
    }

    public static void forJavaScript(Writer out, String input) throws IOException {
        encode(Encoders.JAVASCRIPT_ENCODER, out, input);
    }

    public static String forJavaScriptAttribute(String input) {
        return encode(Encoders.JAVASCRIPT_ATTRIBUTE_ENCODER, input);
    }

    public static void forJavaScriptAttribute(Writer out, String input) throws IOException {
        encode(Encoders.JAVASCRIPT_ATTRIBUTE_ENCODER, out, input);
    }

    public static String forJavaScriptBlock(String input) {
        return encode(Encoders.JAVASCRIPT_BLOCK_ENCODER, input);
    }

    public static void forJavaScriptBlock(Writer out, String input) throws IOException {
        encode(Encoders.JAVASCRIPT_BLOCK_ENCODER, out, input);
    }

    public static String forJavaScriptSource(String input) {
        return encode(Encoders.JAVASCRIPT_SOURCE_ENCODER, input);
    }

    public static void forJavaScriptSource(Writer out, String input) throws IOException {
        encode(Encoders.JAVASCRIPT_SOURCE_ENCODER, out, input);
    }

    static String encode(Encoder encoder, String str) {
        if (str == null) {
            str = BeanDefinitionParserDelegate.NULL_ELEMENT;
        }
        int n = str.length();
        int j = encoder.firstEncodedOffset(str, 0, n);
        if (j == n) {
            return str;
        }
        return new Buffer().encode(encoder, str, j);
    }

    static void encode(Encoder encoder, Writer out, String str) throws IOException {
        if (str == null) {
            str = BeanDefinitionParserDelegate.NULL_ELEMENT;
        }
        int n = str.length();
        int j = encoder.firstEncodedOffset(str, 0, n);
        if (j == n) {
            out.write(str);
        } else {
            new Buffer().encode(encoder, out, str, j);
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/Encode$Buffer.class */
    static class Buffer {
        static final int INPUT_BUFFER_SIZE = 1024;
        static final int OUTPUT_BUFFER_SIZE = 2048;
        final CharBuffer _input = CharBuffer.allocate(1024);
        final CharBuffer _output = CharBuffer.allocate(2048);

        Buffer() {
        }

        String encode(Encoder encoder, String str, int j) {
            int n = str.length();
            int remaining = n - j;
            if (remaining <= 1024 && j <= 2048) {
                str.getChars(0, j, this._output.array(), 0);
                str.getChars(j, n, this._input.array(), 0);
                this._input.limit(remaining).position(0);
                this._output.clear().position(j);
                CoderResult cr = encoder.encodeArrays(this._input, this._output, true);
                if (cr.isUnderflow()) {
                    return new String(this._output.array(), 0, this._output.position());
                }
                CharBuffer tmp = CharBuffer.allocate(this._output.position() + encoder.maxEncodedLength(this._input.remaining()));
                tmp.put(this._output.array(), 0, this._output.position());
                CoderResult cr2 = encoder.encodeArrays(this._input, tmp, true);
                if (cr2.isOverflow()) {
                    throw new AssertionError("unexpected result from encoder");
                }
                return new String(tmp.array(), 0, tmp.position());
            }
            int m = j + encoder.maxEncodedLength(remaining);
            CharBuffer buffer = CharBuffer.allocate(m);
            str.getChars(0, j, buffer.array(), 0);
            str.getChars(j, n, buffer.array(), m - remaining);
            CharBuffer input = buffer.duplicate();
            input.limit(m).position(m - remaining);
            buffer.position(j);
            CoderResult cr3 = encoder.encodeArrays(input, buffer, true);
            if (cr3.isOverflow()) {
                throw new AssertionError("unexpected result from encoder");
            }
            return new String(buffer.array(), 0, buffer.position());
        }

        void encode(Encoder encoder, Writer out, String str, int j) throws IOException {
            out.write(str, 0, j);
            int n = str.length();
            this._input.clear();
            this._output.clear();
            char[] inputArray = this._input.array();
            char[] outputArray = this._output.array();
            while (true) {
                int remainingInput = n - j;
                int startPosition = this._input.position();
                int batchSize = Math.min(remainingInput, this._input.remaining());
                str.getChars(j, j + batchSize, inputArray, startPosition);
                this._input.limit(startPosition + batchSize);
                while (true) {
                    CoderResult cr = encoder.encodeArrays(this._input, this._output, batchSize == remainingInput);
                    if (cr.isUnderflow()) {
                        break;
                    }
                    out.write(outputArray, 0, this._output.position());
                    this._output.clear();
                }
                j += this._input.position() - startPosition;
                if (j == n) {
                    out.write(outputArray, 0, this._output.position());
                    return;
                }
                this._input.compact();
            }
        }
    }
}
