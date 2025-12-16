package org.apache.p004el;

import aQute.bnd.annotation.spi.ServiceProvider;
import javax.p003el.ELContext;
import javax.p003el.ELResolver;
import javax.p003el.ExpressionFactory;
import javax.p003el.MethodExpression;
import javax.p003el.ValueExpression;
import org.apache.p004el.lang.ELSupport;
import org.apache.p004el.lang.ExpressionBuilder;
import org.apache.p004el.stream.StreamELResolverImpl;
import org.apache.p004el.util.ExceptionUtils;
import org.apache.p004el.util.MessageFactory;

@ServiceProvider(ExpressionFactory.class)
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-el-9.0.68.jar:org/apache/el/ExpressionFactoryImpl.class */
public class ExpressionFactoryImpl extends ExpressionFactory {
    static {
        ExceptionUtils.preload();
    }

    @Override // javax.p003el.ExpressionFactory
    public Object coerceToType(Object obj, Class<?> type) {
        return ELSupport.coerceToType(null, obj, type);
    }

    @Override // javax.p003el.ExpressionFactory
    public MethodExpression createMethodExpression(ELContext context, String expression, Class<?> expectedReturnType, Class<?>[] expectedParamTypes) {
        ExpressionBuilder builder = new ExpressionBuilder(expression, context);
        return builder.createMethodExpression(expectedReturnType, expectedParamTypes);
    }

    @Override // javax.p003el.ExpressionFactory
    public ValueExpression createValueExpression(ELContext context, String expression, Class<?> expectedType) {
        if (expectedType == null) {
            throw new NullPointerException(MessageFactory.get("error.value.expectedType"));
        }
        ExpressionBuilder builder = new ExpressionBuilder(expression, context);
        return builder.createValueExpression(expectedType);
    }

    @Override // javax.p003el.ExpressionFactory
    public ValueExpression createValueExpression(Object instance, Class<?> expectedType) {
        if (expectedType == null) {
            throw new NullPointerException(MessageFactory.get("error.value.expectedType"));
        }
        return new ValueExpressionLiteral(instance, expectedType);
    }

    @Override // javax.p003el.ExpressionFactory
    public ELResolver getStreamELResolver() {
        return new StreamELResolverImpl();
    }
}
