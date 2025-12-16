package org.thymeleaf.spring5.expression;

import org.springframework.core.convert.TypeDescriptor;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.TypeConverter;
import org.thymeleaf.context.IExpressionContext;
import org.thymeleaf.standard.expression.AbstractStandardConversionService;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-spring5-3.0.15.RELEASE.jar:org/thymeleaf/spring5/expression/SpringStandardConversionService.class */
public final class SpringStandardConversionService extends AbstractStandardConversionService {
    private static final TypeDescriptor TYPE_STRING = TypeDescriptor.valueOf(String.class);

    @Override // org.thymeleaf.standard.expression.AbstractStandardConversionService
    protected String convertToString(IExpressionContext context, Object object) {
        if (object == null) {
            return null;
        }
        TypeDescriptor objectTypeDescriptor = TypeDescriptor.forObject(object);
        TypeConverter typeConverter = getSpringConversionService(context);
        if (typeConverter == null || !typeConverter.canConvert(objectTypeDescriptor, TYPE_STRING)) {
            return super.convertToString(context, object);
        }
        return (String) typeConverter.convertValue(object, objectTypeDescriptor, TYPE_STRING);
    }

    @Override // org.thymeleaf.standard.expression.AbstractStandardConversionService
    protected <T> T convertOther(IExpressionContext iExpressionContext, Object obj, Class<T> cls) {
        if (obj == null) {
            return null;
        }
        TypeDescriptor typeDescriptorForObject = TypeDescriptor.forObject(obj);
        TypeDescriptor typeDescriptorValueOf = TypeDescriptor.valueOf(cls);
        TypeConverter springConversionService = getSpringConversionService(iExpressionContext);
        if (springConversionService == null || !springConversionService.canConvert(typeDescriptorForObject, typeDescriptorValueOf)) {
            return (T) super.convertOther(iExpressionContext, obj, cls);
        }
        return (T) springConversionService.convertValue(obj, typeDescriptorForObject, typeDescriptorValueOf);
    }

    private static TypeConverter getSpringConversionService(IExpressionContext context) {
        EvaluationContext evaluationContext = (EvaluationContext) context.getVariable(ThymeleafEvaluationContext.THYMELEAF_EVALUATION_CONTEXT_CONTEXT_VARIABLE_NAME);
        if (evaluationContext != null) {
            return evaluationContext.getTypeConverter();
        }
        return null;
    }
}
