package org.apache.commons.beanutils.locale;

import java.text.ParseException;
import java.util.Locale;
import org.apache.commons.beanutils.ConversionException;
import org.apache.commons.beanutils.ConvertUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/locale/BaseLocaleConverter.class */
public abstract class BaseLocaleConverter implements LocaleConverter {
    private final Log log;
    private Object defaultValue;
    protected boolean useDefault;
    protected Locale locale;
    protected String pattern;
    protected boolean locPattern;

    protected abstract Object parse(Object obj, String str) throws ParseException;

    protected BaseLocaleConverter(Locale locale, String pattern) {
        this(null, locale, pattern, false, false);
    }

    protected BaseLocaleConverter(Locale locale, String pattern, boolean locPattern) {
        this(null, locale, pattern, false, locPattern);
    }

    protected BaseLocaleConverter(Object defaultValue, Locale locale, String pattern) {
        this(defaultValue, locale, pattern, false);
    }

    protected BaseLocaleConverter(Object defaultValue, Locale locale, String pattern, boolean locPattern) {
        this(defaultValue, locale, pattern, true, locPattern);
    }

    private BaseLocaleConverter(Object defaultValue, Locale locale, String pattern, boolean useDefault, boolean locPattern) {
        this.log = LogFactory.getLog((Class<?>) BaseLocaleConverter.class);
        this.defaultValue = null;
        this.useDefault = false;
        this.locale = Locale.getDefault();
        this.pattern = null;
        this.locPattern = false;
        if (useDefault) {
            this.defaultValue = defaultValue;
            this.useDefault = true;
        }
        if (locale != null) {
            this.locale = locale;
        }
        this.pattern = pattern;
        this.locPattern = locPattern;
    }

    public Object convert(Object value) {
        return convert(value, (String) null);
    }

    public Object convert(Object value, String pattern) {
        return convert(null, value, pattern);
    }

    @Override // org.apache.commons.beanutils.Converter
    public <T> T convert(Class<T> cls, Object obj) {
        return (T) convert(cls, obj, null);
    }

    @Override // org.apache.commons.beanutils.locale.LocaleConverter
    public <T> T convert(Class<T> cls, Object obj, String str) {
        Class<T> clsPrimitiveToWrapper = ConvertUtils.primitiveToWrapper(cls);
        if (obj == null) {
            if (this.useDefault) {
                return (T) getDefaultAs(clsPrimitiveToWrapper);
            }
            this.log.debug("Null value specified for conversion, returing null");
            return null;
        }
        try {
            if (str != null) {
                return (T) checkConversionResult(clsPrimitiveToWrapper, parse(obj, str));
            }
            return (T) checkConversionResult(clsPrimitiveToWrapper, parse(obj, this.pattern));
        } catch (Exception e) {
            if (this.useDefault) {
                return (T) getDefaultAs(clsPrimitiveToWrapper);
            }
            if (e instanceof ConversionException) {
                throw ((ConversionException) e);
            }
            throw new ConversionException(e);
        }
    }

    private <T> T getDefaultAs(Class<T> cls) {
        return (T) checkConversionResult(cls, this.defaultValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T checkConversionResult(Class<T> type, Object obj) {
        if (type == null) {
            return obj;
        }
        if (obj == 0) {
            return null;
        }
        if (type.isInstance(obj)) {
            return type.cast(obj);
        }
        throw new ConversionException("Unsupported target type: " + type);
    }
}
