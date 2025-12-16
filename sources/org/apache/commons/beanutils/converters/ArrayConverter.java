package org.apache.commons.beanutils.converters;

import java.io.IOException;
import java.io.StreamTokenizer;
import java.io.StringReader;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.beanutils.ConversionException;
import org.apache.commons.beanutils.Converter;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/converters/ArrayConverter.class */
public class ArrayConverter extends AbstractConverter {
    private final Class<?> defaultType;
    private final Converter elementConverter;
    private int defaultSize;
    private char delimiter;
    private char[] allowedChars;
    private boolean onlyFirstToString;

    public ArrayConverter(Class<?> defaultType, Converter elementConverter) {
        this.delimiter = ',';
        this.allowedChars = new char[]{'.', '-'};
        this.onlyFirstToString = true;
        if (defaultType == null) {
            throw new IllegalArgumentException("Default type is missing");
        }
        if (!defaultType.isArray()) {
            throw new IllegalArgumentException("Default type must be an array.");
        }
        if (elementConverter == null) {
            throw new IllegalArgumentException("Component Converter is missing.");
        }
        this.defaultType = defaultType;
        this.elementConverter = elementConverter;
    }

    public ArrayConverter(Class<?> defaultType, Converter elementConverter, int defaultSize) {
        this(defaultType, elementConverter);
        this.defaultSize = defaultSize;
        Object defaultValue = null;
        setDefaultValue(defaultSize >= 0 ? Array.newInstance(defaultType.getComponentType(), defaultSize) : defaultValue);
    }

    public void setDelimiter(char delimiter) {
        this.delimiter = delimiter;
    }

    public void setAllowedChars(char[] allowedChars) {
        this.allowedChars = allowedChars;
    }

    public void setOnlyFirstToString(boolean onlyFirstToString) {
        this.onlyFirstToString = onlyFirstToString;
    }

    @Override // org.apache.commons.beanutils.converters.AbstractConverter
    protected Class<?> getDefaultType() {
        return this.defaultType;
    }

    @Override // org.apache.commons.beanutils.converters.AbstractConverter
    protected String convertToString(Object value) throws Throwable {
        int size;
        Iterator<?> iterator = null;
        Class<?> type = value.getClass();
        if (type.isArray()) {
            size = Array.getLength(value);
        } else {
            Collection<?> collection = convertToCollection(type, value);
            size = collection.size();
            iterator = collection.iterator();
        }
        if (size == 0) {
            return (String) getDefault(String.class);
        }
        if (this.onlyFirstToString) {
            size = 1;
        }
        StringBuilder buffer = new StringBuilder();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                buffer.append(this.delimiter);
            }
            Object element = this.elementConverter.convert(String.class, iterator == null ? Array.get(value, i) : iterator.next());
            if (element != null) {
                buffer.append(element);
            }
        }
        return buffer.toString();
    }

    @Override // org.apache.commons.beanutils.converters.AbstractConverter
    protected <T> T convertToType(Class<T> cls, Object obj) throws Throwable {
        int size;
        if (!cls.isArray()) {
            throw new ConversionException(toString(getClass()) + " cannot handle conversion to '" + toString(cls) + "' (not an array).");
        }
        Iterator<?> it = null;
        if (obj.getClass().isArray()) {
            size = Array.getLength(obj);
        } else {
            Collection<?> collectionConvertToCollection = convertToCollection(cls, obj);
            size = collectionConvertToCollection.size();
            it = collectionConvertToCollection.iterator();
        }
        Class<?> componentType = cls.getComponentType();
        T t = (T) Array.newInstance(componentType, size);
        for (int i = 0; i < size; i++) {
            Array.set(t, i, this.elementConverter.convert(componentType, it == null ? Array.get(obj, i) : it.next()));
        }
        return t;
    }

    @Override // org.apache.commons.beanutils.converters.AbstractConverter
    protected Object convertArray(Object value) {
        return value;
    }

    protected Collection<?> convertToCollection(Class<?> type, Object value) {
        if (value instanceof Collection) {
            return (Collection) value;
        }
        if ((value instanceof Number) || (value instanceof Boolean) || (value instanceof Date)) {
            List<Object> list = new ArrayList<>(1);
            list.add(value);
            return list;
        }
        return parseElements(type, value.toString());
    }

    @Override // org.apache.commons.beanutils.converters.AbstractConverter
    protected Object getDefault(Class<?> type) {
        Object defaultValue;
        if (type.equals(String.class) || (defaultValue = super.getDefault(type)) == null) {
            return null;
        }
        if (defaultValue.getClass().equals(type)) {
            return defaultValue;
        }
        return Array.newInstance(type.getComponentType(), this.defaultSize);
    }

    @Override // org.apache.commons.beanutils.converters.AbstractConverter
    public String toString() {
        return toString(getClass()) + "[UseDefault=" + isUseDefault() + ", " + this.elementConverter.toString() + ']';
    }

    private List<String> parseElements(Class<?> type, String value) throws IOException {
        int ttype;
        if (log().isDebugEnabled()) {
            log().debug("Parsing elements, delimiter=[" + this.delimiter + "], value=[" + value + "]");
        }
        String value2 = value.trim();
        if (value2.startsWith("{") && value2.endsWith("}")) {
            value2 = value2.substring(1, value2.length() - 1);
        }
        try {
            StreamTokenizer st = new StreamTokenizer(new StringReader(value2));
            st.whitespaceChars(this.delimiter, this.delimiter);
            st.ordinaryChars(48, 57);
            st.wordChars(48, 57);
            for (char allowedChar : this.allowedChars) {
                st.ordinaryChars(allowedChar, allowedChar);
                st.wordChars(allowedChar, allowedChar);
            }
            List<String> list = null;
            while (true) {
                ttype = st.nextToken();
                if (ttype != -3 && ttype <= 0) {
                    break;
                }
                if (st.sval != null) {
                    if (list == null) {
                        list = new ArrayList();
                    }
                    list.add(st.sval);
                }
            }
            if (ttype != -1) {
                throw new ConversionException("Encountered token of type " + ttype + " parsing elements to '" + toString(type) + ".");
            }
            if (list == null) {
                list = Collections.emptyList();
            }
            if (log().isDebugEnabled()) {
                log().debug(list.size() + " elements parsed");
            }
            return list;
        } catch (IOException e) {
            throw new ConversionException("Error converting from String to '" + toString(type) + "': " + e.getMessage(), e);
        }
    }
}
