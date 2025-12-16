package org.springframework.validation;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-context-5.3.23.jar:org/springframework/validation/Validator.class */
public interface Validator {
    boolean supports(Class<?> clazz);

    void validate(Object target, Errors errors);
}
