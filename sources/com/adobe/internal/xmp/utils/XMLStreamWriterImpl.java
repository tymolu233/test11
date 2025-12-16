package com.adobe.internal.xmp.utils;

import com.adobe.internal.xmp.impl.Utils;
import com.adobe.internal.xmp.options.SerializeOptions;
import java.io.IOException;
import java.io.Writer;
import java.util.HashSet;
import java.util.Stack;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.shiro.config.Ini;
import org.springframework.beans.factory.BeanFactory;
import org.thymeleaf.standard.processor.StandardXmlNsTagProcessor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/xmpcore-6.1.11.jar:com/adobe/internal/xmp/utils/XMLStreamWriterImpl.class */
public class XMLStreamWriterImpl {
    private static final String DEFAULTNS = "";
    private Writer writer;
    private boolean startElementOpened;
    private boolean emptyElement;
    private Stack qNameStack;
    private char[] newLineStr;
    private int baseIndent;
    private char[] indentStr;
    private int indentLevel;
    private boolean charIndent;
    private boolean namespaceLF;
    private boolean preventWhitespace;
    private boolean preventNextLF;
    private final HashSet registeredPrefixes;
    private boolean escapeWhitespaces;

    public XMLStreamWriterImpl(Writer writer, SerializeOptions options) {
        this(writer);
        this.newLineStr = options.getNewline().toCharArray();
        this.indentStr = options.getIndent().toCharArray();
        this.baseIndent = options.getBaseIndent();
    }

    public XMLStreamWriterImpl(Writer writer) {
        this.startElementOpened = false;
        this.emptyElement = false;
        this.qNameStack = new Stack();
        this.newLineStr = new char[]{'\r'};
        this.baseIndent = 0;
        this.indentStr = new char[]{' ', ' '};
        this.indentLevel = 0;
        this.charIndent = false;
        this.namespaceLF = true;
        this.preventWhitespace = false;
        this.preventNextLF = true;
        this.registeredPrefixes = new HashSet();
        this.escapeWhitespaces = true;
        this.writer = writer;
    }

    public void writeStartElement(String qname) throws IOException {
        if (qname == null) {
            throw new IllegalArgumentException("The element name may not be null");
        }
        closeStartElement();
        writeNewLine();
        write("<");
        write(qname);
        this.startElementOpened = true;
        this.qNameStack.push(qname);
    }

    public void writeEmptyElement(String qname) throws IOException {
        writeStartElement(qname);
        this.emptyElement = true;
    }

    public void writeEndElement() throws IOException {
        if (this.startElementOpened) {
            this.qNameStack.pop();
            write("/>");
            this.startElementOpened = false;
            if (this.emptyElement) {
                writeCloseElement();
                this.emptyElement = false;
                return;
            }
            return;
        }
        writeCloseElement();
    }

    public void close() throws IOException {
        flush();
        this.writer.close();
    }

    public void flush() throws IOException {
        this.writer.flush();
    }

    public void writeEndDocument() throws IOException {
        while (!this.qNameStack.isEmpty()) {
            writeEndElement();
        }
    }

    public void writeAttribute(String qname, String value) throws IOException {
        if (!this.startElementOpened) {
            throw new IOException("A start element must be written before an attribute");
        }
        write(" ");
        write(qname);
        write("=\"");
        writeCharactersInternal(value.toCharArray(), 0, value.length(), true);
        write(OperatorName.SHOW_TEXT_LINE_AND_SPACE);
    }

    public void writeNamespace(String prefix, String namespaceURI) throws IOException {
        if (!this.startElementOpened) {
            throw new IOException("A start element must be written before a namespace");
        }
        if (prefix == null || "".equals(prefix) || "xmlns".equals(prefix)) {
            writeDefaultNamespace(namespaceURI);
            return;
        }
        if (needToWriteNamespace(prefix)) {
            if (this.namespaceLF) {
                this.indentLevel++;
                writeNewLine();
                this.indentLevel--;
            } else {
                write(' ');
            }
            write(StandardXmlNsTagProcessor.ATTR_NAME_PREFIX);
            write(prefix);
            write("=\"");
            write(namespaceURI);
            write(OperatorName.SHOW_TEXT_LINE_AND_SPACE);
        }
    }

    public void writeDefaultNamespace(String namespaceURI) throws IOException {
        if (!this.startElementOpened) {
            throw new IOException("A start element must be written before the default namespace");
        }
        if (needToWriteNamespace("")) {
            write(" xmlns");
            write("=\"");
            write(namespaceURI);
            write(OperatorName.SHOW_TEXT_LINE_AND_SPACE);
        }
    }

    public void writeComment(String comment) throws IOException {
        closeStartElement();
        write("<!--");
        if (comment != null) {
            write(comment);
        }
        write("-->");
    }

    public void writeProcessingInstruction(String target) throws IOException {
        closeStartElement();
        writeProcessingInstruction(target, null);
    }

    public void writeProcessingInstruction(String target, String text) throws IOException {
        closeStartElement();
        writeNewLine();
        write("<?");
        if (target != null) {
            write(target);
        }
        if (text != null) {
            write(' ');
            write(text);
        }
        write("?>");
    }

    public void writeDTD(String dtd) throws IOException {
        writeNewLine();
        write(dtd);
    }

    public void writeCData(String data) throws IOException {
        closeStartElement();
        write("<![CDATA[");
        if (data != null) {
            write(data);
        }
        write("]]>");
    }

    public void writeEntityRef(String name) throws IOException {
        closeStartElement();
        write(BeanFactory.FACTORY_BEAN_PREFIX);
        write(name);
        write(Ini.COMMENT_SEMICOLON);
    }

    public void writeStartDocument() throws IOException {
        writeNewLine();
        write("<?xml version='1.0' encoding='utf-8'?>");
    }

    public void writeStartDocument(String version) throws IOException {
        writeNewLine();
        write("<?xml version='");
        write(version);
        write("'?>");
    }

    public void writeStartDocument(String encoding, String version) throws IOException {
        writeNewLine();
        write("<?xml version='");
        write(version);
        write("' encoding='");
        write(encoding);
        write("'?>");
    }

    public void writeCharacters(String text) throws IOException {
        writeCharacters(text.toCharArray(), 0, text.length());
    }

    public void writeCharacters(char[] buffer, int off, int length) throws IOException {
        boolean openStartElement = this.startElementOpened;
        closeStartElement();
        if (openStartElement) {
            if (this.charIndent) {
                writeNewLine();
            } else {
                this.preventWhitespace = true;
            }
        }
        writeCharactersInternal(buffer, off, length, false);
    }

    public void setEscapeWhitespaces(boolean escapeWhitespaces) {
        this.escapeWhitespaces = escapeWhitespaces;
    }

    private void write(String str) throws IOException {
        this.writer.write(str);
    }

    private void write(char ch2) throws IOException {
        this.writer.write(ch2);
    }

    private void write(char[] buffer) throws IOException {
        this.writer.write(buffer);
    }

    private void writeCharactersInternal(char[] buffer, int off, int length, boolean isAttributeValue) throws IOException {
        this.indentLevel++;
        String value = Utils.escapeXML(new String(buffer, off, length), isAttributeValue, this.escapeWhitespaces);
        this.writer.write(value);
        this.indentLevel--;
    }

    private void closeStartElement() throws IOException {
        if (this.startElementOpened) {
            if (!this.emptyElement) {
                write(">");
            } else {
                this.qNameStack.pop();
                write("/>");
                this.emptyElement = false;
                this.indentLevel--;
            }
            this.startElementOpened = false;
            this.indentLevel++;
        }
    }

    private void writeCloseElement() throws IOException {
        this.indentLevel--;
        String qname = (String) this.qNameStack.pop();
        writeNewLine();
        write("</");
        write(qname);
        write(">");
        this.preventWhitespace = false;
    }

    private void writeNewLine() throws IOException {
        if (!this.preventNextLF && !this.preventWhitespace) {
            write(this.newLineStr);
        }
        if (!this.preventWhitespace) {
            for (int i = this.baseIndent + this.indentLevel; i > 0; i--) {
                this.writer.write(this.indentStr);
            }
        }
        this.preventNextLF = false;
    }

    private boolean needToWriteNamespace(String prefix) {
        if (!this.registeredPrefixes.contains(prefix)) {
            this.registeredPrefixes.add(prefix);
            return true;
        }
        return false;
    }
}
