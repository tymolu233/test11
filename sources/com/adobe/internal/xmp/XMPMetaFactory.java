package com.adobe.internal.xmp;

import com.adobe.internal.xmp.impl.XMPMetaImpl;
import com.adobe.internal.xmp.impl.XMPMetaParser;
import com.adobe.internal.xmp.impl.XMPSchemaRegistryImpl;
import com.adobe.internal.xmp.impl.XMPSerializerHelper;
import com.adobe.internal.xmp.options.ParseOptions;
import com.adobe.internal.xmp.options.SerializeOptions;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/xmpcore-6.1.11.jar:com/adobe/internal/xmp/XMPMetaFactory.class */
public final class XMPMetaFactory {
    private static XMPSchemaRegistry schema = new XMPSchemaRegistryImpl();
    private static XMPVersionInfo versionInfo = null;

    private XMPMetaFactory() {
    }

    public static XMPSchemaRegistry getSchemaRegistry() {
        return schema;
    }

    public static XMPMeta create() {
        return new XMPMetaImpl();
    }

    public static XMPMeta parse(InputStream in) throws XMPException {
        return parse(in, null);
    }

    public static XMPMeta parse(InputStream in, ParseOptions options) throws XMPException {
        return XMPMetaParser.parse(in, options);
    }

    public static XMPMeta parseFromString(String packet) throws XMPException {
        return parseFromString(packet, null);
    }

    public static XMPMeta parseFromString(String packet, ParseOptions options) throws XMPException {
        return XMPMetaParser.parse(packet, options);
    }

    public static XMPMeta parseFromBuffer(byte[] buffer) throws XMPException {
        return parseFromBuffer(buffer, null);
    }

    public static XMPMeta parseFromBuffer(byte[] buffer, ParseOptions options) throws XMPException {
        return XMPMetaParser.parse(buffer, options);
    }

    public static void serialize(XMPMeta xmp, OutputStream out) throws XMPException {
        serialize(xmp, out, null);
    }

    public static void serialize(XMPMeta xmp, OutputStream out, SerializeOptions options) throws XMPException {
        assertImplementation(xmp);
        XMPSerializerHelper.serialize((XMPMetaImpl) xmp, out, options);
    }

    public static byte[] serializeToBuffer(XMPMeta xmp, SerializeOptions options) throws XMPException {
        assertImplementation(xmp);
        return XMPSerializerHelper.serializeToBuffer((XMPMetaImpl) xmp, options);
    }

    public static String serializeToString(XMPMeta xmp, SerializeOptions options) throws XMPException {
        assertImplementation(xmp);
        return XMPSerializerHelper.serializeToString((XMPMetaImpl) xmp, options);
    }

    private static void assertImplementation(XMPMeta xmp) {
        if (!(xmp instanceof XMPMetaImpl)) {
            throw new UnsupportedOperationException("The serializing service works onlywith the XMPMeta implementation of this library");
        }
    }

    public static void reset() {
        schema = new XMPSchemaRegistryImpl();
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x007a, code lost:
    
        r8 = java.lang.Integer.parseInt(r0.group(1));
        r9 = java.lang.Integer.parseInt(r0.group(2));
        r10 = java.lang.Integer.parseInt(r0.group(3));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized com.adobe.internal.xmp.XMPVersionInfo getVersionInfo() throws java.io.IOException, java.lang.NumberFormatException {
        /*
            com.adobe.internal.xmp.XMPVersionInfo r0 = com.adobe.internal.xmp.XMPMetaFactory.versionInfo
            if (r0 != 0) goto Ld3
            java.lang.String r0 = "Test.SNAPSHOT"
            r7 = r0
            r0 = 5
            r8 = r0
            r0 = 0
            r9 = r0
            r0 = 0
            r10 = r0
            java.lang.Class<com.adobe.internal.xmp.XMPMetaFactory> r0 = com.adobe.internal.xmp.XMPMetaFactory.class
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.io.IOException -> La1
            java.lang.String r1 = "META-INF/MANIFEST.MF"
            java.util.Enumeration r0 = r0.getResources(r1)     // Catch: java.io.IOException -> La1
            r11 = r0
        L1b:
            r0 = r11
            boolean r0 = r0.hasMoreElements()     // Catch: java.io.IOException -> La1
            if (r0 == 0) goto L9e
            java.util.jar.Manifest r0 = new java.util.jar.Manifest     // Catch: java.io.IOException -> La1
            r1 = r0
            r2 = r11
            java.lang.Object r2 = r2.nextElement()     // Catch: java.io.IOException -> La1
            java.net.URL r2 = (java.net.URL) r2     // Catch: java.io.IOException -> La1
            java.io.InputStream r2 = r2.openStream()     // Catch: java.io.IOException -> La1
            r1.<init>(r2)     // Catch: java.io.IOException -> La1
            r12 = r0
            r0 = r12
            java.util.jar.Attributes r0 = r0.getMainAttributes()     // Catch: java.io.IOException -> La1
            r13 = r0
            java.lang.String r0 = "com.adobe.xmp.xmpcore"
            r1 = r13
            java.lang.String r2 = "Bundle-SymbolicName"
            java.lang.String r1 = r1.getValue(r2)     // Catch: java.io.IOException -> La1
            boolean r0 = r0.equals(r1)     // Catch: java.io.IOException -> La1
            if (r0 == 0) goto L9b
            r0 = r13
            java.lang.String r1 = "Bundle-Version"
            java.lang.String r0 = r0.getValue(r1)     // Catch: java.io.IOException -> La1
            if (r0 == 0) goto L9b
            r0 = r13
            java.lang.String r1 = "Bundle-Version"
            java.lang.String r0 = r0.getValue(r1)     // Catch: java.io.IOException -> La1
            r7 = r0
            java.lang.String r0 = "(\\d+)\\.(\\d+)\\.(\\d+).*"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)     // Catch: java.io.IOException -> La1
            r14 = r0
            r0 = r14
            r1 = r7
            java.util.regex.Matcher r0 = r0.matcher(r1)     // Catch: java.io.IOException -> La1
            r15 = r0
            r0 = r15
            boolean r0 = r0.find()     // Catch: java.io.IOException -> La1
            if (r0 == 0) goto L9b
            r0 = r15
            r1 = 1
            java.lang.String r0 = r0.group(r1)     // Catch: java.io.IOException -> La1
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.io.IOException -> La1
            r8 = r0
            r0 = r15
            r1 = 2
            java.lang.String r0 = r0.group(r1)     // Catch: java.io.IOException -> La1
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.io.IOException -> La1
            r9 = r0
            r0 = r15
            r1 = 3
            java.lang.String r0 = r0.group(r1)     // Catch: java.io.IOException -> La1
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.io.IOException -> La1
            r10 = r0
            goto L9e
        L9b:
            goto L1b
        L9e:
            goto La3
        La1:
            r11 = move-exception
        La3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = r0
            r1.<init>()
            java.lang.String r1 = "Adobe XMP Core "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r7
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r11 = r0
            r0 = r8
            r12 = r0
            r0 = r9
            r13 = r0
            r0 = r10
            r14 = r0
            com.adobe.internal.xmp.XMPMetaFactory$1 r0 = new com.adobe.internal.xmp.XMPMetaFactory$1
            r1 = r0
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r11
            r1.<init>()
            com.adobe.internal.xmp.XMPMetaFactory.versionInfo = r0
        Ld3:
            com.adobe.internal.xmp.XMPVersionInfo r0 = com.adobe.internal.xmp.XMPMetaFactory.versionInfo
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.internal.xmp.XMPMetaFactory.getVersionInfo():com.adobe.internal.xmp.XMPVersionInfo");
    }

    /* renamed from: com.adobe.internal.xmp.XMPMetaFactory$1 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/xmpcore-6.1.11.jar:com/adobe/internal/xmp/XMPMetaFactory$1.class */
    static class C00281 implements XMPVersionInfo {
        final /* synthetic */ int val$majorVersion;
        final /* synthetic */ int val$minorVersion;
        final /* synthetic */ int val$microVersion;
        final /* synthetic */ String val$message;

        C00281(int i, int i2, int i3, String str) {
            i = i;
            i = i2;
            i = i3;
            str = str;
        }

        @Override // com.adobe.internal.xmp.XMPVersionInfo
        public int getMajor() {
            return i;
        }

        @Override // com.adobe.internal.xmp.XMPVersionInfo
        public int getMinor() {
            return i;
        }

        @Override // com.adobe.internal.xmp.XMPVersionInfo
        public int getMicro() {
            return i;
        }

        @Override // com.adobe.internal.xmp.XMPVersionInfo
        public boolean isDebug() {
            return true;
        }

        @Override // com.adobe.internal.xmp.XMPVersionInfo
        public int getBuild() {
            return 0;
        }

        @Override // com.adobe.internal.xmp.XMPVersionInfo
        public String getMessage() {
            return str;
        }

        public String toString() {
            return str;
        }
    }
}
