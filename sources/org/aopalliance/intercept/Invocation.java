package org.aopalliance.intercept;

import javax.annotation.Nonnull;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-aop-5.3.23.jar:org/aopalliance/intercept/Invocation.class */
public interface Invocation extends Joinpoint {
    @Nonnull
    Object[] getArguments();
}
