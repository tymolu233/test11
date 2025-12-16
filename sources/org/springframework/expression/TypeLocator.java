package org.springframework.expression;

@FunctionalInterface
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-expression-5.3.23.jar:org/springframework/expression/TypeLocator.class */
public interface TypeLocator {
    Class<?> findType(String typeName) throws EvaluationException;
}
