package org.springframework.web.context.support;

import java.util.Map;
import javax.servlet.ServletContext;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.springframework.lang.Nullable;
import org.springframework.web.context.ServletContextAware;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-web-5.3.23.jar:org/springframework/web/context/support/ServletContextAttributeExporter.class */
public class ServletContextAttributeExporter implements ServletContextAware {
    protected final Log logger = LogFactory.getLog(getClass());

    @Nullable
    private Map<String, Object> attributes;

    public void setAttributes(Map<String, Object> attributes) {
        this.attributes = attributes;
    }

    @Override // org.springframework.web.context.ServletContextAware
    public void setServletContext(ServletContext servletContext) {
        if (this.attributes != null) {
            for (Map.Entry<String, Object> entry : this.attributes.entrySet()) {
                String attributeName = entry.getKey();
                if (this.logger.isDebugEnabled() && servletContext.getAttribute(attributeName) != null) {
                    this.logger.debug("Replacing existing ServletContext attribute with name '" + attributeName + OperatorName.SHOW_TEXT_LINE);
                }
                servletContext.setAttribute(attributeName, entry.getValue());
                if (this.logger.isTraceEnabled()) {
                    this.logger.trace("Exported ServletContext attribute with name '" + attributeName + OperatorName.SHOW_TEXT_LINE);
                }
            }
        }
    }
}
