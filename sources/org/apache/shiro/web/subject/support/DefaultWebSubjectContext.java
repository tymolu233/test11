package org.apache.shiro.web.subject.support;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.subject.support.DefaultSubjectContext;
import org.apache.shiro.web.subject.WebSubject;
import org.apache.shiro.web.subject.WebSubjectContext;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-web-1.13.0.jar:org/apache/shiro/web/subject/support/DefaultWebSubjectContext.class */
public class DefaultWebSubjectContext extends DefaultSubjectContext implements WebSubjectContext {
    private static final long serialVersionUID = 8188555355305827739L;
    private static final String SERVLET_REQUEST = DefaultWebSubjectContext.class.getName() + ".SERVLET_REQUEST";
    private static final String SERVLET_RESPONSE = DefaultWebSubjectContext.class.getName() + ".SERVLET_RESPONSE";

    public DefaultWebSubjectContext() {
    }

    public DefaultWebSubjectContext(WebSubjectContext context) {
        super(context);
    }

    @Override // org.apache.shiro.subject.support.DefaultSubjectContext, org.apache.shiro.subject.SubjectContext
    public String resolveHost() {
        ServletRequest request;
        String host = super.resolveHost();
        if (host == null && (request = resolveServletRequest()) != null) {
            host = request.getRemoteHost();
        }
        return host;
    }

    @Override // org.apache.shiro.web.subject.WebSubjectContext, org.apache.shiro.web.util.RequestPairSource
    public ServletRequest getServletRequest() {
        return (ServletRequest) getTypedValue(SERVLET_REQUEST, ServletRequest.class);
    }

    @Override // org.apache.shiro.web.subject.WebSubjectContext
    public void setServletRequest(ServletRequest request) {
        if (request != null) {
            put(SERVLET_REQUEST, (Object) request);
        }
    }

    @Override // org.apache.shiro.web.subject.WebSubjectContext
    public ServletRequest resolveServletRequest() {
        ServletRequest request = getServletRequest();
        if (request == null) {
            Subject existing = getSubject();
            if (existing instanceof WebSubject) {
                request = ((WebSubject) existing).getServletRequest();
            }
        }
        return request;
    }

    @Override // org.apache.shiro.web.subject.WebSubjectContext, org.apache.shiro.web.util.RequestPairSource
    public ServletResponse getServletResponse() {
        return (ServletResponse) getTypedValue(SERVLET_RESPONSE, ServletResponse.class);
    }

    @Override // org.apache.shiro.web.subject.WebSubjectContext
    public void setServletResponse(ServletResponse response) {
        if (response != null) {
            put(SERVLET_RESPONSE, (Object) response);
        }
    }

    @Override // org.apache.shiro.web.subject.WebSubjectContext
    public ServletResponse resolveServletResponse() {
        ServletResponse response = getServletResponse();
        if (response == null) {
            Subject existing = getSubject();
            if (existing instanceof WebSubject) {
                response = ((WebSubject) existing).getServletResponse();
            }
        }
        return response;
    }
}
