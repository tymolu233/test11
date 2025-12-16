package org.springframework.boot.diagnostics;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.boot.SpringBootExceptionReporter;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.EnvironmentAware;
import org.springframework.core.annotation.AnnotationAwareOrderComparator;
import org.springframework.core.log.LogMessage;
import org.springframework.core.p008io.support.SpringFactoriesLoader;
import org.springframework.util.ClassUtils;
import org.springframework.util.ReflectionUtils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/diagnostics/FailureAnalyzers.class */
final class FailureAnalyzers implements SpringBootExceptionReporter {
    private static final Log logger = LogFactory.getLog((Class<?>) FailureAnalyzers.class);
    private final ClassLoader classLoader;
    private final List<FailureAnalyzer> analyzers;

    FailureAnalyzers(ConfigurableApplicationContext context) {
        this(context, null);
    }

    FailureAnalyzers(ConfigurableApplicationContext context, ClassLoader classLoader) {
        this.classLoader = classLoader != null ? classLoader : getClassLoader(context);
        this.analyzers = loadFailureAnalyzers(context, this.classLoader);
    }

    private ClassLoader getClassLoader(ConfigurableApplicationContext context) {
        if (context != null) {
            return context.getClassLoader();
        }
        return null;
    }

    private List<FailureAnalyzer> loadFailureAnalyzers(ConfigurableApplicationContext context, ClassLoader classLoader) {
        List<String> classNames = SpringFactoriesLoader.loadFactoryNames(FailureAnalyzer.class, classLoader);
        List<FailureAnalyzer> analyzers = new ArrayList<>();
        for (String className : classNames) {
            try {
                FailureAnalyzer analyzer = createAnalyzer(context, className);
                if (analyzer != null) {
                    analyzers.add(analyzer);
                }
            } catch (Throwable ex) {
                logger.trace(LogMessage.format("Failed to load %s", className), ex);
            }
        }
        AnnotationAwareOrderComparator.sort(analyzers);
        return analyzers;
    }

    private FailureAnalyzer createAnalyzer(ConfigurableApplicationContext context, String className) throws Exception {
        Constructor<?> constructor = ClassUtils.forName(className, this.classLoader).getDeclaredConstructor(new Class[0]);
        ReflectionUtils.makeAccessible(constructor);
        FailureAnalyzer analyzer = (FailureAnalyzer) constructor.newInstance(new Object[0]);
        if ((analyzer instanceof BeanFactoryAware) || (analyzer instanceof EnvironmentAware)) {
            if (context == null) {
                logger.trace(LogMessage.format("Skipping %s due to missing context", className));
                return null;
            }
            if (analyzer instanceof BeanFactoryAware) {
                ((BeanFactoryAware) analyzer).setBeanFactory(context.getBeanFactory());
            }
            if (analyzer instanceof EnvironmentAware) {
                ((EnvironmentAware) analyzer).setEnvironment(context.getEnvironment());
            }
        }
        return analyzer;
    }

    @Override // org.springframework.boot.SpringBootExceptionReporter
    public boolean reportException(Throwable failure) {
        FailureAnalysis analysis = analyze(failure, this.analyzers);
        return report(analysis, this.classLoader);
    }

    private FailureAnalysis analyze(Throwable failure, List<FailureAnalyzer> analyzers) {
        FailureAnalysis analysis;
        for (FailureAnalyzer analyzer : analyzers) {
            try {
                analysis = analyzer.analyze(failure);
            } catch (Throwable ex) {
                logger.trace(LogMessage.format("FailureAnalyzer %s failed", analyzer), ex);
            }
            if (analysis != null) {
                return analysis;
            }
        }
        return null;
    }

    private boolean report(FailureAnalysis analysis, ClassLoader classLoader) {
        List<FailureAnalysisReporter> reporters = SpringFactoriesLoader.loadFactories(FailureAnalysisReporter.class, classLoader);
        if (analysis == null || reporters.isEmpty()) {
            return false;
        }
        for (FailureAnalysisReporter reporter : reporters) {
            reporter.report(analysis);
        }
        return true;
    }
}
