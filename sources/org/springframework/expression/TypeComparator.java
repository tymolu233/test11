package org.springframework.expression;

import org.springframework.lang.Nullable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-expression-5.3.23.jar:org/springframework/expression/TypeComparator.class */
public interface TypeComparator {
    boolean canCompare(@Nullable Object firstObject, @Nullable Object secondObject);

    int compare(@Nullable Object firstObject, @Nullable Object secondObject) throws EvaluationException;
}
