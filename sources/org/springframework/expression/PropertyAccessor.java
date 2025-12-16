package org.springframework.expression;

import org.springframework.lang.Nullable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-expression-5.3.23.jar:org/springframework/expression/PropertyAccessor.class */
public interface PropertyAccessor {
    @Nullable
    Class<?>[] getSpecificTargetClasses();

    boolean canRead(EvaluationContext context, @Nullable Object target, String name) throws AccessException;

    TypedValue read(EvaluationContext context, @Nullable Object target, String name) throws AccessException;

    boolean canWrite(EvaluationContext context, @Nullable Object target, String name) throws AccessException;

    void write(EvaluationContext context, @Nullable Object target, String name, @Nullable Object newValue) throws AccessException;
}
