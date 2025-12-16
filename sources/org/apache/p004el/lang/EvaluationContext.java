package org.apache.p004el.lang;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.p003el.ELContext;
import javax.p003el.ELResolver;
import javax.p003el.EvaluationListener;
import javax.p003el.FunctionMapper;
import javax.p003el.ImportHandler;
import javax.p003el.VariableMapper;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-el-9.0.68.jar:org/apache/el/lang/EvaluationContext.class */
public final class EvaluationContext extends ELContext {
    private final ELContext elContext;
    private final FunctionMapper fnMapper;
    private final VariableMapper varMapper;

    public EvaluationContext(ELContext elContext, FunctionMapper fnMapper, VariableMapper varMapper) {
        this.elContext = elContext;
        this.fnMapper = fnMapper;
        this.varMapper = varMapper;
    }

    public ELContext getELContext() {
        return this.elContext;
    }

    @Override // javax.p003el.ELContext
    public FunctionMapper getFunctionMapper() {
        return this.fnMapper;
    }

    @Override // javax.p003el.ELContext
    public VariableMapper getVariableMapper() {
        return this.varMapper;
    }

    @Override // javax.p003el.ELContext
    public Object getContext(Class key) {
        return this.elContext.getContext(key);
    }

    @Override // javax.p003el.ELContext
    public ELResolver getELResolver() {
        return this.elContext.getELResolver();
    }

    @Override // javax.p003el.ELContext
    public boolean isPropertyResolved() {
        return this.elContext.isPropertyResolved();
    }

    @Override // javax.p003el.ELContext
    public void putContext(Class key, Object contextObject) {
        this.elContext.putContext(key, contextObject);
    }

    @Override // javax.p003el.ELContext
    public void setPropertyResolved(boolean resolved) {
        this.elContext.setPropertyResolved(resolved);
    }

    @Override // javax.p003el.ELContext
    public Locale getLocale() {
        return this.elContext.getLocale();
    }

    @Override // javax.p003el.ELContext
    public void setLocale(Locale locale) {
        this.elContext.setLocale(locale);
    }

    @Override // javax.p003el.ELContext
    public void setPropertyResolved(Object base, Object property) {
        this.elContext.setPropertyResolved(base, property);
    }

    @Override // javax.p003el.ELContext
    public ImportHandler getImportHandler() {
        return this.elContext.getImportHandler();
    }

    @Override // javax.p003el.ELContext
    public void addEvaluationListener(EvaluationListener listener) {
        this.elContext.addEvaluationListener(listener);
    }

    @Override // javax.p003el.ELContext
    public List<EvaluationListener> getEvaluationListeners() {
        return this.elContext.getEvaluationListeners();
    }

    @Override // javax.p003el.ELContext
    public void notifyBeforeEvaluation(String expression) {
        this.elContext.notifyBeforeEvaluation(expression);
    }

    @Override // javax.p003el.ELContext
    public void notifyAfterEvaluation(String expression) {
        this.elContext.notifyAfterEvaluation(expression);
    }

    @Override // javax.p003el.ELContext
    public void notifyPropertyResolved(Object base, Object property) {
        this.elContext.notifyPropertyResolved(base, property);
    }

    @Override // javax.p003el.ELContext
    public boolean isLambdaArgument(String name) {
        return this.elContext.isLambdaArgument(name);
    }

    @Override // javax.p003el.ELContext
    public Object getLambdaArgument(String name) {
        return this.elContext.getLambdaArgument(name);
    }

    @Override // javax.p003el.ELContext
    public void enterLambdaScope(Map<String, Object> arguments) {
        this.elContext.enterLambdaScope(arguments);
    }

    @Override // javax.p003el.ELContext
    public void exitLambdaScope() {
        this.elContext.exitLambdaScope();
    }

    @Override // javax.p003el.ELContext
    public Object convertToType(Object obj, Class<?> type) {
        return this.elContext.convertToType(obj, type);
    }
}
