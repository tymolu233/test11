package org.aopalliance.intercept;

import java.lang.reflect.Method;
import javax.annotation.Nonnull;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-aop-5.3.23.jar:org/aopalliance/intercept/MethodInvocation.class */
public interface MethodInvocation extends Invocation {
    @Nonnull
    Method getMethod();
}
