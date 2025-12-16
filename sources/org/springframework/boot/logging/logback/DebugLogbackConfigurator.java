package org.springframework.boot.logging.logback;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.Appender;
import ch.qos.logback.core.pattern.Converter;
import ch.qos.logback.core.spi.LifeCycle;
import ch.qos.logback.core.status.InfoStatus;
import org.apache.pdfbox.contentstream.operator.OperatorName;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/logging/logback/DebugLogbackConfigurator.class */
class DebugLogbackConfigurator extends LogbackConfigurator {
    DebugLogbackConfigurator(LoggerContext context) {
        super(context);
    }

    @Override // org.springframework.boot.logging.logback.LogbackConfigurator
    public void conversionRule(String conversionWord, Class<? extends Converter> converterClass) {
        info("Adding conversion rule of type '" + converterClass.getName() + "' for word '" + conversionWord + OperatorName.SHOW_TEXT_LINE);
        super.conversionRule(conversionWord, converterClass);
    }

    @Override // org.springframework.boot.logging.logback.LogbackConfigurator
    public void appender(String name, Appender<?> appender) {
        info("Adding appender '" + appender + "' named '" + name + OperatorName.SHOW_TEXT_LINE);
        super.appender(name, appender);
    }

    @Override // org.springframework.boot.logging.logback.LogbackConfigurator
    public void logger(String name, Level level, boolean additive, Appender<ILoggingEvent> appender) {
        info("Configuring logger '" + name + "' with level '" + level + "'. Additive: " + additive);
        if (appender != null) {
            info("Adding appender '" + appender + "' to logger '" + name + OperatorName.SHOW_TEXT_LINE);
        }
        super.logger(name, level, additive, appender);
    }

    @Override // org.springframework.boot.logging.logback.LogbackConfigurator
    public void start(LifeCycle lifeCycle) {
        info("Starting '" + lifeCycle + OperatorName.SHOW_TEXT_LINE);
        super.start(lifeCycle);
    }

    private void info(String message) {
        getContext().getStatusManager().add(new InfoStatus(message, this));
    }
}
