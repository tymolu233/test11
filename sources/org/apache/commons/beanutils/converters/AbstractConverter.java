package org.apache.commons.beanutils.converters;

import java.lang.reflect.Array;
import java.util.Collection;
import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.ConversionException;
import org.apache.commons.beanutils.ConvertUtils;
import org.apache.commons.beanutils.Converter;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.springframework.beans.factory.xml.BeanDefinitionParserDelegate;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/converters/AbstractConverter.class */
public abstract class AbstractConverter implements Converter {
    private static final String DEFAULT_CONFIG_MSG = "(N.B. Converters can be configured to use default values to avoid throwing exceptions)";
    private static final String PACKAGE = "org.apache.commons.beanutils.converters.";
    private transient Log log;
    private boolean useDefault = false;
    private Object defaultValue = null;

    protected abstract <T> T convertToType(Class<T> cls, Object obj) throws Throwable;

    protected abstract Class<?> getDefaultType();

    public AbstractConverter() {
    }

    public AbstractConverter(Object defaultValue) {
        setDefaultValue(defaultValue);
    }

    public boolean isUseDefault() {
        return this.useDefault;
    }

    @Override // org.apache.commons.beanutils.Converter
    public <T> T convert(Class<T> cls, Object obj) {
        if (cls == null) {
            return (T) convertToDefaultType(cls, obj);
        }
        Class<?> cls2 = obj == null ? null : obj.getClass();
        Class<?> clsPrimitiveToWrapper = ConvertUtils.primitiveToWrapper(cls);
        if (log().isDebugEnabled()) {
            log().debug("Converting" + (obj == null ? "" : " '" + toString(cls2) + OperatorName.SHOW_TEXT_LINE) + " value '" + obj + "' to type '" + toString(clsPrimitiveToWrapper) + OperatorName.SHOW_TEXT_LINE);
        }
        Object objConvertArray = convertArray(obj);
        if (objConvertArray == null) {
            return (T) handleMissing(clsPrimitiveToWrapper);
        }
        Class<?> cls3 = objConvertArray.getClass();
        try {
            if (clsPrimitiveToWrapper.equals(String.class)) {
                return (T) clsPrimitiveToWrapper.cast(convertToString(objConvertArray));
            }
            if (clsPrimitiveToWrapper.equals(cls3)) {
                if (log().isDebugEnabled()) {
                    log().debug("    No conversion required, value is already a " + toString(clsPrimitiveToWrapper));
                }
                return (T) clsPrimitiveToWrapper.cast(objConvertArray);
            }
            Object objConvertToType = convertToType(clsPrimitiveToWrapper, objConvertArray);
            if (log().isDebugEnabled()) {
                log().debug("    Converted to " + toString(clsPrimitiveToWrapper) + " value '" + objConvertToType + OperatorName.SHOW_TEXT_LINE);
            }
            return (T) clsPrimitiveToWrapper.cast(objConvertToType);
        } catch (Throwable th) {
            return (T) handleError(clsPrimitiveToWrapper, objConvertArray, th);
        }
    }

    protected String convertToString(Object value) throws Throwable {
        return value.toString();
    }

    protected Object convertArray(Object value) {
        if (value == null) {
            return null;
        }
        if (value.getClass().isArray()) {
            if (Array.getLength(value) > 0) {
                return Array.get(value, 0);
            }
            return null;
        }
        if (value instanceof Collection) {
            Collection<?> collection = (Collection) value;
            if (collection.size() > 0) {
                return collection.iterator().next();
            }
            return null;
        }
        return value;
    }

    protected <T> T handleError(Class<T> cls, Object obj, Throwable th) {
        ConversionException conversionException;
        if (log().isDebugEnabled()) {
            if (th instanceof ConversionException) {
                log().debug("    Conversion threw ConversionException: " + th.getMessage());
            } else {
                log().debug("    Conversion threw " + th);
            }
        }
        if (this.useDefault) {
            return (T) handleMissing(cls);
        }
        if (th instanceof ConversionException) {
            conversionException = (ConversionException) th;
            if (log().isDebugEnabled()) {
                log().debug("    Re-throwing ConversionException: " + conversionException.getMessage());
                log().debug("    (N.B. Converters can be configured to use default values to avoid throwing exceptions)");
            }
        } else {
            String str = "Error converting from '" + toString(obj.getClass()) + "' to '" + toString(cls) + "' " + th.getMessage();
            conversionException = new ConversionException(str, th);
            if (log().isDebugEnabled()) {
                log().debug("    Throwing ConversionException: " + str);
                log().debug("    (N.B. Converters can be configured to use default values to avoid throwing exceptions)");
            }
            BeanUtils.initCause(conversionException, th);
        }
        throw conversionException;
    }

    protected <T> T handleMissing(Class<T> type) {
        if (this.useDefault || type.equals(String.class)) {
            Object value = getDefault(type);
            if (this.useDefault && value != null && !type.equals(value.getClass())) {
                try {
                    value = convertToType(type, this.defaultValue);
                } catch (Throwable t) {
                    throw new ConversionException("Default conversion to " + toString(type) + " failed.", t);
                }
            }
            if (log().isDebugEnabled()) {
                log().debug("    Using default " + (value == null ? "" : toString(value.getClass()) + " ") + "value '" + this.defaultValue + OperatorName.SHOW_TEXT_LINE);
            }
            return type.cast(value);
        }
        ConversionException cex = new ConversionException("No value specified for '" + toString(type) + OperatorName.SHOW_TEXT_LINE);
        if (log().isDebugEnabled()) {
            log().debug("    Throwing ConversionException: " + cex.getMessage());
            log().debug("    (N.B. Converters can be configured to use default values to avoid throwing exceptions)");
        }
        throw cex;
    }

    protected void setDefaultValue(Object defaultValue) {
        this.useDefault = false;
        if (log().isDebugEnabled()) {
            log().debug("Setting default value: " + defaultValue);
        }
        if (defaultValue == null) {
            this.defaultValue = null;
        } else {
            this.defaultValue = convert(getDefaultType(), defaultValue);
        }
        this.useDefault = true;
    }

    protected Object getDefault(Class<?> type) {
        if (type.equals(String.class)) {
            return null;
        }
        return this.defaultValue;
    }

    public String toString() {
        return toString(getClass()) + "[UseDefault=" + this.useDefault + "]";
    }

    Log log() {
        if (this.log == null) {
            this.log = LogFactory.getLog(getClass());
        }
        return this.log;
    }

    String toString(Class<?> type) {
        String typeName;
        if (type == null) {
            typeName = BeanDefinitionParserDelegate.NULL_ELEMENT;
        } else if (type.isArray()) {
            Class<?> elementType = type.getComponentType();
            int count = 1;
            while (elementType.isArray()) {
                elementType = elementType.getComponentType();
                count++;
            }
            typeName = elementType.getName();
            for (int i = 0; i < count; i++) {
                typeName = typeName + "[]";
            }
        } else {
            typeName = type.getName();
        }
        if (typeName.startsWith("java.lang.") || typeName.startsWith("java.util.") || typeName.startsWith("java.math.")) {
            typeName = typeName.substring("java.lang.".length());
        } else if (typeName.startsWith(PACKAGE)) {
            typeName = typeName.substring(PACKAGE.length());
        }
        return typeName;
    }

    private <T> T convertToDefaultType(Class<T> cls, Object obj) {
        return (T) convert(getDefaultType(), obj);
    }

    protected ConversionException conversionException(Class<?> type, Object value) {
        return new ConversionException("Can't convert value '" + value + "' to type " + type);
    }
}
