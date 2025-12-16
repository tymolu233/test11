package org.apache.p004el.parser;

import javax.p003el.ELException;
import javax.p003el.MethodInfo;
import javax.p003el.ValueReference;
import org.apache.p004el.lang.EvaluationContext;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-el-9.0.68.jar:org/apache/el/parser/Node.class */
public interface Node {
    void jjtOpen();

    void jjtClose();

    void jjtSetParent(Node node);

    Node jjtGetParent();

    void jjtAddChild(Node node, int i);

    Node jjtGetChild(int i);

    int jjtGetNumChildren();

    String getImage();

    Object getValue(EvaluationContext evaluationContext) throws ELException;

    void setValue(EvaluationContext evaluationContext, Object obj) throws ELException;

    Class<?> getType(EvaluationContext evaluationContext) throws ELException;

    boolean isReadOnly(EvaluationContext evaluationContext) throws ELException;

    void accept(NodeVisitor nodeVisitor) throws Exception;

    MethodInfo getMethodInfo(EvaluationContext evaluationContext, Class<?>[] clsArr) throws ELException;

    Object invoke(EvaluationContext evaluationContext, Class<?>[] clsArr, Object[] objArr) throws ELException;

    ValueReference getValueReference(EvaluationContext evaluationContext);

    boolean isParametersProvided();
}
