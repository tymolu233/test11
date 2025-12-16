package org.springframework.validation;

import org.springframework.beans.PropertyAccessException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-context-5.3.23.jar:org/springframework/validation/BindingErrorProcessor.class */
public interface BindingErrorProcessor {
    void processMissingFieldError(String missingField, BindingResult bindingResult);

    void processPropertyAccessException(PropertyAccessException ex, BindingResult bindingResult);
}
