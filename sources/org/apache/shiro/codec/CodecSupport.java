package org.apache.shiro.codec;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.shiro.util.ByteSource;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/codec/CodecSupport.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-lang-1.13.0.jar:org/apache/shiro/codec/CodecSupport.class */
public abstract class CodecSupport {
    public static final String PREFERRED_ENCODING = "UTF-8";

    public static byte[] toBytes(char[] chars) {
        return toBytes(new String(chars), "UTF-8");
    }

    public static byte[] toBytes(char[] chars, String encoding) throws CodecException {
        return toBytes(new String(chars), encoding);
    }

    public static byte[] toBytes(String source) {
        return toBytes(source, "UTF-8");
    }

    public static byte[] toBytes(String source, String encoding) throws CodecException {
        try {
            return source.getBytes(encoding);
        } catch (UnsupportedEncodingException e) {
            String msg = "Unable to convert source [" + source + "] to byte array using encoding '" + encoding + OperatorName.SHOW_TEXT_LINE;
            throw new CodecException(msg, e);
        }
    }

    public static String toString(byte[] bytes) {
        return toString(bytes, "UTF-8");
    }

    public static String toString(byte[] bytes, String encoding) throws CodecException {
        try {
            return new String(bytes, encoding);
        } catch (UnsupportedEncodingException e) {
            String msg = "Unable to convert byte array to String with encoding '" + encoding + "'.";
            throw new CodecException(msg, e);
        }
    }

    public static char[] toChars(byte[] bytes) {
        return toChars(bytes, "UTF-8");
    }

    public static char[] toChars(byte[] bytes, String encoding) throws CodecException {
        return toString(bytes, encoding).toCharArray();
    }

    protected boolean isByteSource(Object o) {
        return (o instanceof byte[]) || (o instanceof char[]) || (o instanceof String) || (o instanceof ByteSource) || (o instanceof File) || (o instanceof InputStream);
    }

    protected byte[] toBytes(Object o) {
        if (o == null) {
            throw new IllegalArgumentException("Argument for byte conversion cannot be null.");
        }
        if (o instanceof byte[]) {
            return (byte[]) o;
        }
        if (o instanceof ByteSource) {
            return ((ByteSource) o).getBytes();
        }
        if (o instanceof char[]) {
            return toBytes((char[]) o);
        }
        if (o instanceof String) {
            return toBytes((String) o);
        }
        if (o instanceof File) {
            return toBytes((File) o);
        }
        if (o instanceof InputStream) {
            return toBytes((InputStream) o);
        }
        return objectToBytes(o);
    }

    protected String toString(Object o) {
        if (o == null) {
            throw new IllegalArgumentException("Argument for String conversion cannot be null.");
        }
        if (o instanceof byte[]) {
            return toString((byte[]) o);
        }
        if (o instanceof char[]) {
            return new String((char[]) o);
        }
        if (o instanceof String) {
            return (String) o;
        }
        return objectToString(o);
    }

    protected byte[] toBytes(File file) {
        if (file == null) {
            throw new IllegalArgumentException("File argument cannot be null.");
        }
        try {
            return toBytes((InputStream) new FileInputStream(file));
        } catch (FileNotFoundException e) {
            String msg = "Unable to acquire InputStream for file [" + file + "]";
            throw new CodecException(msg, e);
        }
    }

    protected byte[] toBytes(InputStream in) throws IOException {
        if (in == null) {
            throw new IllegalArgumentException("InputStream argument cannot be null.");
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream(512);
        byte[] buffer = new byte[512];
        while (true) {
            try {
                try {
                    int bytesRead = in.read(buffer);
                    if (bytesRead == -1) {
                        break;
                    }
                    out.write(buffer, 0, bytesRead);
                } catch (IOException ioe) {
                    throw new CodecException(ioe);
                }
            } finally {
                try {
                    in.close();
                } catch (IOException e) {
                }
                try {
                    out.close();
                } catch (IOException e2) {
                }
            }
        }
        return out.toByteArray();
    }

    protected byte[] objectToBytes(Object o) {
        String msg = "The " + getClass().getName() + " implementation only supports conversion to byte[] if the source is of type byte[], char[], String, " + ByteSource.class.getName() + " File or InputStream.  The instance provided as a method argument is of type [" + o.getClass().getName() + "].  If you would like to convert this argument type to a byte[], you can 1) convert the argument to one of the supported types yourself and then use that as the method argument or 2) subclass " + getClass().getName() + "and override the objectToBytes(Object o) method.";
        throw new CodecException(msg);
    }

    protected String objectToString(Object o) {
        return o.toString();
    }
}
