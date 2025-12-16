package org.thymeleaf.context;

import org.thymeleaf.IEngineConfiguration;
import org.thymeleaf.expression.IExpressionObjects;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/context/IExpressionContext.class */
public interface IExpressionContext extends IContext {
    IEngineConfiguration getConfiguration();

    IExpressionObjects getExpressionObjects();
}
