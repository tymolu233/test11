package org.apache.commons.collections;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.Vector;
import org.springframework.beans.propertyeditors.CustomBooleanEditor;
import org.thymeleaf.standard.processor.StandardIncludeTagProcessor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/ExtendedProperties.class */
public class ExtendedProperties extends Hashtable {
    private ExtendedProperties defaults;
    protected String file;
    protected String basePath;
    protected String fileSeparator;
    protected boolean isInitialized;
    protected static String include = StandardIncludeTagProcessor.ATTR_NAME;
    protected ArrayList keysAsListed;
    protected static final String START_TOKEN = "${";
    protected static final String END_TOKEN = "}";

    protected String interpolate(String base) {
        return interpolateHelper(base, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0175, code lost:
    
        r0.append(r6.substring(r10 + "}".length(), r6.length()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0190, code lost:
    
        return r0.toString();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.lang.String interpolateHelper(java.lang.String r6, java.util.List r7) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections.ExtendedProperties.interpolateHelper(java.lang.String, java.util.List):java.lang.String");
    }

    private static String escape(String s) {
        StringBuffer buf = new StringBuffer(s);
        int i = 0;
        while (i < buf.length()) {
            char c = buf.charAt(i);
            if (c == ',' || c == '\\') {
                buf.insert(i, '\\');
                i++;
            }
            i++;
        }
        return buf.toString();
    }

    private static String unescape(String s) {
        StringBuffer buf = new StringBuffer(s);
        for (int i = 0; i < buf.length() - 1; i++) {
            char c1 = buf.charAt(i);
            char c2 = buf.charAt(i + 1);
            if (c1 == '\\' && c2 == '\\') {
                buf.deleteCharAt(i);
            }
        }
        return buf.toString();
    }

    private static int countPreceding(String line, int index, char ch2) {
        int i = index - 1;
        while (i >= 0 && line.charAt(i) == ch2) {
            i--;
        }
        return (index - 1) - i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean endsWithSlash(String line) {
        return line.endsWith("\\") && countPreceding(line, line.length() - 1, '\\') % 2 == 0;
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/ExtendedProperties$PropertiesReader.class */
    static class PropertiesReader extends LineNumberReader {
        public PropertiesReader(Reader reader) {
            super(reader);
        }

        public String readProperty() throws IOException {
            StringBuffer buffer = new StringBuffer();
            String line = readLine();
            while (true) {
                String line2 = line;
                if (line2 != null) {
                    String line3 = line2.trim();
                    if (line3.length() != 0 && line3.charAt(0) != '#') {
                        if (ExtendedProperties.endsWithSlash(line3)) {
                            buffer.append(line3.substring(0, line3.length() - 1));
                        } else {
                            buffer.append(line3);
                            return buffer.toString();
                        }
                    }
                    line = readLine();
                } else {
                    return null;
                }
            }
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-collections-3.2.2.jar:org/apache/commons/collections/ExtendedProperties$PropertiesTokenizer.class */
    static class PropertiesTokenizer extends StringTokenizer {
        static final String DELIMITER = ",";

        public PropertiesTokenizer(String string) {
            super(string, ",");
        }

        @Override // java.util.StringTokenizer
        public boolean hasMoreTokens() {
            return super.hasMoreTokens();
        }

        @Override // java.util.StringTokenizer
        public String nextToken() {
            StringBuffer buffer = new StringBuffer();
            while (true) {
                if (!hasMoreTokens()) {
                    break;
                }
                String token = super.nextToken();
                if (ExtendedProperties.endsWithSlash(token)) {
                    buffer.append(token.substring(0, token.length() - 1));
                    buffer.append(",");
                } else {
                    buffer.append(token);
                    break;
                }
            }
            return buffer.toString().trim();
        }
    }

    public ExtendedProperties() {
        try {
            this.fileSeparator = (String) AccessController.doPrivileged(new PrivilegedAction(this) { // from class: org.apache.commons.collections.ExtendedProperties.1
                private final ExtendedProperties this$0;

                {
                    this.this$0 = this;
                }

                @Override // java.security.PrivilegedAction
                public Object run() {
                    return System.getProperty("file.separator");
                }
            });
        } catch (SecurityException e) {
            this.fileSeparator = File.separator;
        }
        this.isInitialized = false;
        this.keysAsListed = new ArrayList();
    }

    public ExtendedProperties(String file) throws IOException {
        this(file, null);
    }

    public ExtendedProperties(String file, String defaultFile) throws IOException {
        try {
            this.fileSeparator = (String) AccessController.doPrivileged(new PrivilegedAction(this) { // from class: org.apache.commons.collections.ExtendedProperties.1
                private final ExtendedProperties this$0;

                {
                    this.this$0 = this;
                }

                @Override // java.security.PrivilegedAction
                public Object run() {
                    return System.getProperty("file.separator");
                }
            });
        } catch (SecurityException e) {
            this.fileSeparator = File.separator;
        }
        this.isInitialized = false;
        this.keysAsListed = new ArrayList();
        this.file = file;
        this.basePath = new File(file).getAbsolutePath();
        this.basePath = this.basePath.substring(0, this.basePath.lastIndexOf(this.fileSeparator) + 1);
        FileInputStream in = null;
        try {
            in = new FileInputStream(file);
            load(in);
            if (in != null) {
                try {
                    in.close();
                } catch (IOException e2) {
                }
            }
            if (defaultFile != null) {
                this.defaults = new ExtendedProperties(defaultFile);
            }
        } catch (Throwable th) {
            if (in != null) {
                try {
                    in.close();
                } catch (IOException e3) {
                    throw th;
                }
            }
            throw th;
        }
    }

    public boolean isInitialized() {
        return this.isInitialized;
    }

    public String getInclude() {
        return include;
    }

    public void setInclude(String inc) {
        include = inc;
    }

    public void load(InputStream input) throws IOException {
        load(input, null);
    }

    public synchronized void load(InputStream input, String enc) throws IOException {
        File file;
        PropertiesReader reader = null;
        if (enc != null) {
            try {
                reader = new PropertiesReader(new InputStreamReader(input, enc));
            } catch (UnsupportedEncodingException e) {
            }
        }
        if (reader == null) {
            try {
                reader = new PropertiesReader(new InputStreamReader(input, "8859_1"));
            } catch (UnsupportedEncodingException e2) {
                reader = new PropertiesReader(new InputStreamReader(input));
            }
        }
        while (true) {
            try {
                String line = reader.readProperty();
                if (line == null) {
                    return;
                }
                int equalSign = line.indexOf(61);
                if (equalSign > 0) {
                    String key = line.substring(0, equalSign).trim();
                    String value = line.substring(equalSign + 1).trim();
                    if (!"".equals(value)) {
                        if (getInclude() != null && key.equalsIgnoreCase(getInclude())) {
                            if (value.startsWith(this.fileSeparator)) {
                                file = new File(value);
                            } else {
                                if (value.startsWith(new StringBuffer().append(".").append(this.fileSeparator).toString())) {
                                    value = value.substring(2);
                                }
                                file = new File(new StringBuffer().append(this.basePath).append(value).toString());
                            }
                            if (file != null && file.exists() && file.canRead()) {
                                load(new FileInputStream(file));
                            }
                        } else {
                            addProperty(key, value);
                        }
                    }
                }
            } finally {
                this.isInitialized = true;
            }
        }
    }

    public Object getProperty(String key) {
        Object obj = get(key);
        if (obj == null && this.defaults != null) {
            obj = this.defaults.get(key);
        }
        return obj;
    }

    public void addProperty(String key, Object value) {
        if (value instanceof String) {
            String str = (String) value;
            if (str.indexOf(",") > 0) {
                PropertiesTokenizer tokenizer = new PropertiesTokenizer(str);
                while (tokenizer.hasMoreTokens()) {
                    String token = tokenizer.nextToken();
                    addPropertyInternal(key, unescape(token));
                }
            } else {
                addPropertyInternal(key, unescape(str));
            }
        } else {
            addPropertyInternal(key, value);
        }
        this.isInitialized = true;
    }

    private void addPropertyDirect(String key, Object value) {
        if (!containsKey(key)) {
            this.keysAsListed.add(key);
        }
        put(key, value);
    }

    private void addPropertyInternal(String key, Object value) {
        Object current = get(key);
        if (current instanceof String) {
            Vector vector = new Vector(2);
            vector.add(current);
            vector.add(value);
            put(key, vector);
            return;
        }
        if (current instanceof List) {
            ((List) current).add(value);
            return;
        }
        if (!containsKey(key)) {
            this.keysAsListed.add(key);
        }
        put(key, value);
    }

    public void setProperty(String key, Object value) {
        clearProperty(key);
        addProperty(key, value);
    }

    public synchronized void save(OutputStream output, String header) throws IOException {
        if (output == null) {
            return;
        }
        PrintWriter theWrtr = new PrintWriter(output);
        if (header != null) {
            theWrtr.println(header);
        }
        Enumeration theKeys = keys();
        while (theKeys.hasMoreElements()) {
            String key = (String) theKeys.nextElement();
            Object value = get(key);
            if (value != null) {
                if (value instanceof String) {
                    StringBuffer currentOutput = new StringBuffer();
                    currentOutput.append(key);
                    currentOutput.append("=");
                    currentOutput.append(escape((String) value));
                    theWrtr.println(currentOutput.toString());
                } else if (value instanceof List) {
                    List<String> values = (List) value;
                    for (String currentElement : values) {
                        StringBuffer currentOutput2 = new StringBuffer();
                        currentOutput2.append(key);
                        currentOutput2.append("=");
                        currentOutput2.append(escape(currentElement));
                        theWrtr.println(currentOutput2.toString());
                    }
                }
            }
            theWrtr.println();
            theWrtr.flush();
        }
    }

    public void combine(ExtendedProperties props) {
        Iterator it = props.getKeys();
        while (it.hasNext()) {
            String key = (String) it.next();
            setProperty(key, props.get(key));
        }
    }

    public void clearProperty(String key) {
        if (containsKey(key)) {
            int i = 0;
            while (true) {
                if (i >= this.keysAsListed.size()) {
                    break;
                }
                if (!this.keysAsListed.get(i).equals(key)) {
                    i++;
                } else {
                    this.keysAsListed.remove(i);
                    break;
                }
            }
            remove(key);
        }
    }

    public Iterator getKeys() {
        return this.keysAsListed.iterator();
    }

    public Iterator getKeys(String prefix) {
        Iterator keys = getKeys();
        ArrayList matchingKeys = new ArrayList();
        while (keys.hasNext()) {
            Object key = keys.next();
            if ((key instanceof String) && ((String) key).startsWith(prefix)) {
                matchingKeys.add(key);
            }
        }
        return matchingKeys.iterator();
    }

    public ExtendedProperties subset(String prefix) {
        String strSubstring;
        ExtendedProperties c = new ExtendedProperties();
        Iterator keys = getKeys();
        boolean validSubset = false;
        while (keys.hasNext()) {
            Object key = keys.next();
            if ((key instanceof String) && ((String) key).startsWith(prefix)) {
                if (!validSubset) {
                    validSubset = true;
                }
                if (((String) key).length() == prefix.length()) {
                    strSubstring = prefix;
                } else {
                    strSubstring = ((String) key).substring(prefix.length() + 1);
                }
                String newKey = strSubstring;
                c.addPropertyDirect(newKey, get(key));
            }
        }
        if (validSubset) {
            return c;
        }
        return null;
    }

    public void display() {
        Iterator i = getKeys();
        while (i.hasNext()) {
            String key = (String) i.next();
            Object value = get(key);
            System.out.println(new StringBuffer().append(key).append(" => ").append(value).toString());
        }
    }

    public String getString(String key) {
        return getString(key, null);
    }

    public String getString(String key, String defaultValue) {
        Object value = get(key);
        if (value instanceof String) {
            return interpolate((String) value);
        }
        if (value == null) {
            if (this.defaults != null) {
                return interpolate(this.defaults.getString(key, defaultValue));
            }
            return interpolate(defaultValue);
        }
        if (value instanceof List) {
            return interpolate((String) ((List) value).get(0));
        }
        throw new ClassCastException(new StringBuffer().append('\'').append(key).append("' doesn't map to a String object").toString());
    }

    public Properties getProperties(String key) {
        return getProperties(key, new Properties());
    }

    public Properties getProperties(String key, Properties defaults) {
        String[] tokens = getStringArray(key);
        Properties props = new Properties(defaults);
        for (String token : tokens) {
            int equalSign = token.indexOf(61);
            if (equalSign > 0) {
                String pkey = token.substring(0, equalSign).trim();
                String pvalue = token.substring(equalSign + 1).trim();
                props.put(pkey, pvalue);
            } else {
                throw new IllegalArgumentException(new StringBuffer().append('\'').append(token).append("' does not contain ").append("an equals sign").toString());
            }
        }
        return props;
    }

    public String[] getStringArray(String key) {
        List values;
        Object value = get(key);
        if (value instanceof String) {
            values = new Vector(1);
            values.add(value);
        } else if (value instanceof List) {
            values = (List) value;
        } else {
            if (value == null) {
                if (this.defaults != null) {
                    return this.defaults.getStringArray(key);
                }
                return new String[0];
            }
            throw new ClassCastException(new StringBuffer().append('\'').append(key).append("' doesn't map to a String/List object").toString());
        }
        String[] tokens = new String[values.size()];
        for (int i = 0; i < tokens.length; i++) {
            tokens[i] = (String) values.get(i);
        }
        return tokens;
    }

    public Vector getVector(String key) {
        return getVector(key, null);
    }

    public Vector getVector(String key, Vector defaultValue) {
        Object value = get(key);
        if (value instanceof List) {
            return new Vector((List) value);
        }
        if (value instanceof String) {
            Vector values = new Vector(1);
            values.add(value);
            put(key, values);
            return values;
        }
        if (value == null) {
            if (this.defaults != null) {
                return this.defaults.getVector(key, defaultValue);
            }
            return defaultValue == null ? new Vector() : defaultValue;
        }
        throw new ClassCastException(new StringBuffer().append('\'').append(key).append("' doesn't map to a Vector object").toString());
    }

    public List getList(String key) {
        return getList(key, null);
    }

    public List getList(String key, List defaultValue) {
        Object value = get(key);
        if (value instanceof List) {
            return new ArrayList((List) value);
        }
        if (value instanceof String) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(value);
            put(key, arrayList);
            return arrayList;
        }
        if (value == null) {
            if (this.defaults != null) {
                return this.defaults.getList(key, defaultValue);
            }
            return defaultValue == null ? new ArrayList() : defaultValue;
        }
        throw new ClassCastException(new StringBuffer().append('\'').append(key).append("' doesn't map to a List object").toString());
    }

    public boolean getBoolean(String key) {
        Boolean b = getBoolean(key, (Boolean) null);
        if (b != null) {
            return b.booleanValue();
        }
        throw new NoSuchElementException(new StringBuffer().append('\'').append(key).append("' doesn't map to an existing object").toString());
    }

    public boolean getBoolean(String key, boolean defaultValue) {
        return getBoolean(key, new Boolean(defaultValue)).booleanValue();
    }

    public Boolean getBoolean(String key, Boolean defaultValue) {
        Object value = get(key);
        if (value instanceof Boolean) {
            return (Boolean) value;
        }
        if (value instanceof String) {
            String s = testBoolean((String) value);
            Boolean b = new Boolean(s);
            put(key, b);
            return b;
        }
        if (value == null) {
            if (this.defaults != null) {
                return this.defaults.getBoolean(key, defaultValue);
            }
            return defaultValue;
        }
        throw new ClassCastException(new StringBuffer().append('\'').append(key).append("' doesn't map to a Boolean object").toString());
    }

    public String testBoolean(String value) {
        String s = value.toLowerCase();
        if (s.equals("true") || s.equals("on") || s.equals(CustomBooleanEditor.VALUE_YES)) {
            return "true";
        }
        if (s.equals("false") || s.equals("off") || s.equals("no")) {
            return "false";
        }
        return null;
    }

    public byte getByte(String key) {
        Byte b = getByte(key, (Byte) null);
        if (b != null) {
            return b.byteValue();
        }
        throw new NoSuchElementException(new StringBuffer().append('\'').append(key).append(" doesn't map to an existing object").toString());
    }

    public byte getByte(String key, byte defaultValue) {
        return getByte(key, new Byte(defaultValue)).byteValue();
    }

    public Byte getByte(String key, Byte defaultValue) {
        Object value = get(key);
        if (value instanceof Byte) {
            return (Byte) value;
        }
        if (value instanceof String) {
            Byte b = new Byte((String) value);
            put(key, b);
            return b;
        }
        if (value == null) {
            if (this.defaults != null) {
                return this.defaults.getByte(key, defaultValue);
            }
            return defaultValue;
        }
        throw new ClassCastException(new StringBuffer().append('\'').append(key).append("' doesn't map to a Byte object").toString());
    }

    public short getShort(String key) {
        Short s = getShort(key, (Short) null);
        if (s != null) {
            return s.shortValue();
        }
        throw new NoSuchElementException(new StringBuffer().append('\'').append(key).append("' doesn't map to an existing object").toString());
    }

    public short getShort(String key, short defaultValue) {
        return getShort(key, new Short(defaultValue)).shortValue();
    }

    public Short getShort(String key, Short defaultValue) {
        Object value = get(key);
        if (value instanceof Short) {
            return (Short) value;
        }
        if (value instanceof String) {
            Short s = new Short((String) value);
            put(key, s);
            return s;
        }
        if (value == null) {
            if (this.defaults != null) {
                return this.defaults.getShort(key, defaultValue);
            }
            return defaultValue;
        }
        throw new ClassCastException(new StringBuffer().append('\'').append(key).append("' doesn't map to a Short object").toString());
    }

    public int getInt(String name) {
        return getInteger(name);
    }

    public int getInt(String name, int def) {
        return getInteger(name, def);
    }

    public int getInteger(String key) {
        Integer i = getInteger(key, (Integer) null);
        if (i != null) {
            return i.intValue();
        }
        throw new NoSuchElementException(new StringBuffer().append('\'').append(key).append("' doesn't map to an existing object").toString());
    }

    public int getInteger(String key, int defaultValue) {
        Integer i = getInteger(key, (Integer) null);
        if (i == null) {
            return defaultValue;
        }
        return i.intValue();
    }

    public Integer getInteger(String key, Integer defaultValue) {
        Object value = get(key);
        if (value instanceof Integer) {
            return (Integer) value;
        }
        if (value instanceof String) {
            Integer i = new Integer((String) value);
            put(key, i);
            return i;
        }
        if (value == null) {
            if (this.defaults != null) {
                return this.defaults.getInteger(key, defaultValue);
            }
            return defaultValue;
        }
        throw new ClassCastException(new StringBuffer().append('\'').append(key).append("' doesn't map to a Integer object").toString());
    }

    public long getLong(String key) {
        Long l = getLong(key, (Long) null);
        if (l != null) {
            return l.longValue();
        }
        throw new NoSuchElementException(new StringBuffer().append('\'').append(key).append("' doesn't map to an existing object").toString());
    }

    public long getLong(String key, long defaultValue) {
        return getLong(key, new Long(defaultValue)).longValue();
    }

    public Long getLong(String key, Long defaultValue) {
        Object value = get(key);
        if (value instanceof Long) {
            return (Long) value;
        }
        if (value instanceof String) {
            Long l = new Long((String) value);
            put(key, l);
            return l;
        }
        if (value == null) {
            if (this.defaults != null) {
                return this.defaults.getLong(key, defaultValue);
            }
            return defaultValue;
        }
        throw new ClassCastException(new StringBuffer().append('\'').append(key).append("' doesn't map to a Long object").toString());
    }

    public float getFloat(String key) {
        Float f = getFloat(key, (Float) null);
        if (f != null) {
            return f.floatValue();
        }
        throw new NoSuchElementException(new StringBuffer().append('\'').append(key).append("' doesn't map to an existing object").toString());
    }

    public float getFloat(String key, float defaultValue) {
        return getFloat(key, new Float(defaultValue)).floatValue();
    }

    public Float getFloat(String key, Float defaultValue) {
        Object value = get(key);
        if (value instanceof Float) {
            return (Float) value;
        }
        if (value instanceof String) {
            Float f = new Float((String) value);
            put(key, f);
            return f;
        }
        if (value == null) {
            if (this.defaults != null) {
                return this.defaults.getFloat(key, defaultValue);
            }
            return defaultValue;
        }
        throw new ClassCastException(new StringBuffer().append('\'').append(key).append("' doesn't map to a Float object").toString());
    }

    public double getDouble(String key) {
        Double d = getDouble(key, (Double) null);
        if (d != null) {
            return d.doubleValue();
        }
        throw new NoSuchElementException(new StringBuffer().append('\'').append(key).append("' doesn't map to an existing object").toString());
    }

    public double getDouble(String key, double defaultValue) {
        return getDouble(key, new Double(defaultValue)).doubleValue();
    }

    public Double getDouble(String key, Double defaultValue) {
        Object value = get(key);
        if (value instanceof Double) {
            return (Double) value;
        }
        if (value instanceof String) {
            Double d = new Double((String) value);
            put(key, d);
            return d;
        }
        if (value == null) {
            if (this.defaults != null) {
                return this.defaults.getDouble(key, defaultValue);
            }
            return defaultValue;
        }
        throw new ClassCastException(new StringBuffer().append('\'').append(key).append("' doesn't map to a Double object").toString());
    }

    public static ExtendedProperties convertProperties(Properties props) {
        ExtendedProperties c = new ExtendedProperties();
        Enumeration e = props.propertyNames();
        while (e.hasMoreElements()) {
            String s = (String) e.nextElement();
            c.setProperty(s, props.getProperty(s));
        }
        return c;
    }
}
