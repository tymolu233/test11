package org.thymeleaf.standard.expression;

import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.thymeleaf.context.IExpressionContext;
import org.thymeleaf.util.Validate;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/standard/expression/AbstractStandardConversionService.class */
public abstract class AbstractStandardConversionService implements IStandardConversionService {
    protected AbstractStandardConversionService() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.thymeleaf.standard.expression.IStandardConversionService
    public final <T> T convert(IExpressionContext iExpressionContext, Object obj, Class<T> cls) {
        Validate.notNull(cls, "Target class cannot be null");
        if (cls.equals(String.class)) {
            if (obj == 0 || (obj instanceof String)) {
                return obj;
            }
            return (T) convertToString(iExpressionContext, obj);
        }
        return (T) convertOther(iExpressionContext, obj, cls);
    }

    protected String convertToString(IExpressionContext context, Object object) {
        if (object == null) {
            return null;
        }
        return object.toString();
    }

    protected <T> T convertOther(IExpressionContext context, Object object, Class<T> targetClass) {
        throw new IllegalArgumentException("No available conversion for target class \"" + targetClass.getName() + OperatorName.SHOW_TEXT_LINE_AND_SPACE);
    }
}
