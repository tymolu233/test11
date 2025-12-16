package org.apache.shiro.util;

import java.io.File;
import java.io.InputStream;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/util/ByteSource.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-lang-1.13.0.jar:org/apache/shiro/util/ByteSource.class */
public interface ByteSource {
    byte[] getBytes();

    String toHex();

    String toBase64();

    boolean isEmpty();

    /* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/util/ByteSource$Util.class
 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-lang-1.13.0.jar:org/apache/shiro/util/ByteSource$Util.class */
    public static final class Util {
        public static ByteSource bytes(byte[] bytes) {
            return new SimpleByteSource(bytes);
        }

        public static ByteSource bytes(char[] chars) {
            return new SimpleByteSource(chars);
        }

        public static ByteSource bytes(String string) {
            return new SimpleByteSource(string);
        }

        public static ByteSource bytes(ByteSource source) {
            return new SimpleByteSource(source);
        }

        public static ByteSource bytes(File file) {
            return new SimpleByteSource(file);
        }

        public static ByteSource bytes(InputStream stream) {
            return new SimpleByteSource(stream);
        }

        public static boolean isCompatible(Object source) {
            return SimpleByteSource.isCompatible(source);
        }

        public static ByteSource bytes(Object source) throws IllegalArgumentException {
            if (source == null) {
                return null;
            }
            if (!isCompatible(source)) {
                String msg = "Unable to heuristically acquire bytes for object of type [" + source.getClass().getName() + "].  If this type is indeed a byte-backed data type, you might want to write your own ByteSource implementation to extract its bytes explicitly.";
                throw new IllegalArgumentException(msg);
            }
            if (source instanceof byte[]) {
                return bytes((byte[]) source);
            }
            if (source instanceof ByteSource) {
                return (ByteSource) source;
            }
            if (source instanceof char[]) {
                return bytes((char[]) source);
            }
            if (source instanceof String) {
                return bytes((String) source);
            }
            if (source instanceof File) {
                return bytes((File) source);
            }
            if (source instanceof InputStream) {
                return bytes((InputStream) source);
            }
            throw new IllegalStateException("Encountered unexpected byte source.  This is a bug - please notify the Shiro developer list asap (the isCompatible implementation does not reflect this method's implementation).");
        }
    }
}
