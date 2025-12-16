package org.thymeleaf.dialect;

import org.thymeleaf.util.Validate;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/dialect/AbstractDialect.class */
public class AbstractDialect implements IDialect {
    private final String name;

    protected AbstractDialect(String name) {
        Validate.notNull(name, "Dialect name cannot be null");
        this.name = name;
    }

    @Override // org.thymeleaf.dialect.IDialect
    public final String getName() {
        return this.name;
    }
}
