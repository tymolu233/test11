package org.owasp.encoder;

import java.util.HashMap;
import java.util.Map;
import org.owasp.encoder.CSSEncoder;
import org.owasp.encoder.JavaScriptEncoder;
import org.owasp.encoder.URIEncoder;
import org.owasp.encoder.XMLEncoder;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/encoder-1.2.3.jar:org/owasp/encoder/Encoders.class */
public final class Encoders {
    public static final String HTML = "html";
    public static final String HTML_CONTENT = "html-content";
    public static final String HTML_ATTRIBUTE = "html-attribute";
    public static final String HTML_UNQUOTED_ATTRIBUTE = "html-attribute-unquoted";
    public static final String XML = "xml";
    public static final String XML_CONTENT = "xml-content";
    public static final String XML_ATTRIBUTE = "xml-attribute";
    public static final String XML_COMMENT = "xml-comment";
    public static final String CDATA = "cdata";
    public static final String CSS_STRING = "css-string";
    public static final String CSS_URL = "css-url";
    public static final String JAVA = "java";
    public static final String JAVASCRIPT = "javascript";
    public static final String JAVASCRIPT_ATTRIBUTE = "javascript-attribute";
    public static final String JAVASCRIPT_BLOCK = "javascript-block";
    public static final String JAVASCRIPT_SOURCE = "javascript-source";
    public static final String URI = "uri";
    public static final String URI_COMPONENT = "uri-component";
    private static final Map<String, Encoder> ENCODERS_MAP;
    static final XMLEncoder XML_ENCODER;
    static final XMLEncoder XML_CONTENT_ENCODER;
    static final XMLEncoder XML_ATTRIBUTE_ENCODER;
    static final XMLCommentEncoder XML_COMMENT_ENCODER;
    static final CDATAEncoder CDATA_ENCODER;
    static final HTMLEncoder HTML_UNQUOTED_ATTRIBUTE_ENCODER;
    static final JavaScriptEncoder JAVASCRIPT_ENCODER;
    static final JavaScriptEncoder JAVASCRIPT_ATTRIBUTE_ENCODER;
    static final JavaScriptEncoder JAVASCRIPT_BLOCK_ENCODER;
    static final JavaScriptEncoder JAVASCRIPT_SOURCE_ENCODER;
    static final URIEncoder URI_ENCODER;
    static final URIEncoder URI_COMPONENT_ENCODER;
    static final JavaEncoder JAVA_ENCODER;
    static final CSSEncoder CSS_STRING_ENCODER;
    static final CSSEncoder CSS_URL_ENCODER;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !Encoders.class.desiredAssertionStatus();
        ENCODERS_MAP = new HashMap(32);
        XML_ENCODER = (XMLEncoder) map("html", map("xml", new XMLEncoder(XMLEncoder.Mode.ALL)));
        XML_CONTENT_ENCODER = (XMLEncoder) map(HTML_CONTENT, map(XML_CONTENT, new XMLEncoder(XMLEncoder.Mode.CONTENT)));
        XML_ATTRIBUTE_ENCODER = (XMLEncoder) map(HTML_ATTRIBUTE, map(XML_ATTRIBUTE, new XMLEncoder(XMLEncoder.Mode.ATTRIBUTE)));
        XML_COMMENT_ENCODER = (XMLCommentEncoder) map(XML_COMMENT, new XMLCommentEncoder());
        CDATA_ENCODER = (CDATAEncoder) map(CDATA, new CDATAEncoder());
        HTML_UNQUOTED_ATTRIBUTE_ENCODER = (HTMLEncoder) map(HTML_UNQUOTED_ATTRIBUTE, new HTMLEncoder());
        JAVASCRIPT_ENCODER = (JavaScriptEncoder) map(JAVASCRIPT, new JavaScriptEncoder(JavaScriptEncoder.Mode.HTML, false));
        JAVASCRIPT_ATTRIBUTE_ENCODER = (JavaScriptEncoder) map(JAVASCRIPT_ATTRIBUTE, new JavaScriptEncoder(JavaScriptEncoder.Mode.ATTRIBUTE, false));
        JAVASCRIPT_BLOCK_ENCODER = (JavaScriptEncoder) map(JAVASCRIPT_BLOCK, new JavaScriptEncoder(JavaScriptEncoder.Mode.BLOCK, false));
        JAVASCRIPT_SOURCE_ENCODER = (JavaScriptEncoder) map(JAVASCRIPT_SOURCE, new JavaScriptEncoder(JavaScriptEncoder.Mode.SOURCE, false));
        URI_ENCODER = (URIEncoder) map(URI, new URIEncoder(URIEncoder.Mode.FULL_URI));
        URI_COMPONENT_ENCODER = (URIEncoder) map(URI_COMPONENT, new URIEncoder(URIEncoder.Mode.COMPONENT));
        JAVA_ENCODER = (JavaEncoder) map(JAVA, new JavaEncoder());
        CSS_STRING_ENCODER = (CSSEncoder) map(CSS_STRING, new CSSEncoder(CSSEncoder.Mode.STRING));
        CSS_URL_ENCODER = (CSSEncoder) map(CSS_URL, new CSSEncoder(CSSEncoder.Mode.URL));
    }

    private static <T extends Encoder> T map(String name, T encoder) {
        Encoder old = ENCODERS_MAP.put(name, encoder);
        if ($assertionsDisabled || old == null) {
            return encoder;
        }
        throw new AssertionError();
    }

    public static Encoder forName(String contextName) throws UnsupportedContextException, NullPointerException {
        if (contextName == null) {
            throw new NullPointerException();
        }
        Encoder encoder = ENCODERS_MAP.get(contextName);
        if (encoder == null) {
            throw new UnsupportedContextException(contextName);
        }
        return encoder;
    }

    private Encoders() {
    }
}
