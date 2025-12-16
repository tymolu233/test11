package org.apache.shiro.web.tags;

import java.beans.BeanInfo;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspTagException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/tags/PrincipalTag.class */
public class PrincipalTag extends SecureTag {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) PrincipalTag.class);
    private String type;
    private String property;
    private String defaultValue;

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getProperty() {
        return this.property;
    }

    public void setProperty(String property) {
        this.property = property;
    }

    public String getDefaultValue() {
        return this.defaultValue;
    }

    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.servlet.jsp.JspTagException */
    @Override // org.apache.shiro.web.tags.SecureTag
    public int onDoStartTag() throws JspException, ClassNotFoundException, JspTagException {
        Object principal;
        String strValue = null;
        if (getSubject() != null) {
            if (this.type == null) {
                principal = getSubject().getPrincipal();
            } else {
                principal = getPrincipalFromClassName();
            }
            if (principal != null) {
                strValue = this.property == null ? principal.toString() : getPrincipalProperty(principal, this.property);
            }
        }
        if (strValue != null) {
            try {
                this.pageContext.getOut().write(strValue);
                return 0;
            } catch (IOException e) {
                throw new JspTagException("Error writing [" + strValue + "] to JSP.", e);
            }
        }
        return 0;
    }

    private Object getPrincipalFromClassName() throws ClassNotFoundException {
        Object principal = null;
        try {
            Class cls = Class.forName(this.type);
            principal = getSubject().getPrincipals().oneByType(cls);
        } catch (ClassNotFoundException e) {
            if (log.isErrorEnabled()) {
                log.error("Unable to find class for name [" + this.type + "]");
            }
        }
        return principal;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.servlet.jsp.JspTagException */
    private String getPrincipalProperty(Object principal, String property) throws IllegalAccessException, IllegalArgumentException, JspTagException, InvocationTargetException {
        String strValue = null;
        try {
            BeanInfo bi = Introspector.getBeanInfo(principal.getClass());
            boolean foundProperty = false;
            PropertyDescriptor[] propertyDescriptors = bi.getPropertyDescriptors();
            int length = propertyDescriptors.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                PropertyDescriptor pd = propertyDescriptors[i];
                if (!pd.getName().equals(property)) {
                    i++;
                } else {
                    Object value = pd.getReadMethod().invoke(principal, (Object[]) null);
                    strValue = String.valueOf(value);
                    foundProperty = true;
                    break;
                }
            }
            if (!foundProperty) {
                String message = "Property [" + property + "] not found in principal of type [" + principal.getClass().getName() + "]";
                if (log.isErrorEnabled()) {
                    log.error(message);
                }
                throw new JspTagException(message);
            }
            return strValue;
        } catch (Exception e) {
            String message2 = "Error reading property [" + property + "] from principal of type [" + principal.getClass().getName() + "]";
            if (log.isErrorEnabled()) {
                log.error(message2, (Throwable) e);
            }
            throw new JspTagException(message2, e);
        }
    }
}
