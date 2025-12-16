package org.apache.shiro.subject.support;

import java.io.Serializable;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.UnavailableSecurityManagerException;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.HostAuthenticationToken;
import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.session.Session;
import org.apache.shiro.subject.PrincipalCollection;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.subject.SubjectContext;
import org.apache.shiro.util.MapContext;
import org.apache.shiro.util.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/subject/support/DefaultSubjectContext.class */
public class DefaultSubjectContext extends MapContext implements SubjectContext {
    private static final String SECURITY_MANAGER = DefaultSubjectContext.class.getName() + ".SECURITY_MANAGER";
    private static final String SESSION_ID = DefaultSubjectContext.class.getName() + ".SESSION_ID";
    private static final String AUTHENTICATION_TOKEN = DefaultSubjectContext.class.getName() + ".AUTHENTICATION_TOKEN";
    private static final String AUTHENTICATION_INFO = DefaultSubjectContext.class.getName() + ".AUTHENTICATION_INFO";
    private static final String SUBJECT = DefaultSubjectContext.class.getName() + ".SUBJECT";
    private static final String PRINCIPALS = DefaultSubjectContext.class.getName() + ".PRINCIPALS";
    private static final String SESSION = DefaultSubjectContext.class.getName() + ".SESSION";
    private static final String AUTHENTICATED = DefaultSubjectContext.class.getName() + ".AUTHENTICATED";
    private static final String HOST = DefaultSubjectContext.class.getName() + ".HOST";
    public static final String SESSION_CREATION_ENABLED = DefaultSubjectContext.class.getName() + ".SESSION_CREATION_ENABLED";
    public static final String PRINCIPALS_SESSION_KEY = DefaultSubjectContext.class.getName() + "_PRINCIPALS_SESSION_KEY";
    public static final String AUTHENTICATED_SESSION_KEY = DefaultSubjectContext.class.getName() + "_AUTHENTICATED_SESSION_KEY";
    private static final transient Logger log = LoggerFactory.getLogger((Class<?>) DefaultSubjectContext.class);

    public DefaultSubjectContext() {
    }

    public DefaultSubjectContext(SubjectContext ctx) {
        super(ctx);
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public SecurityManager getSecurityManager() {
        return (SecurityManager) getTypedValue(SECURITY_MANAGER, SecurityManager.class);
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public void setSecurityManager(SecurityManager securityManager) {
        nullSafePut(SECURITY_MANAGER, securityManager);
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public SecurityManager resolveSecurityManager() {
        SecurityManager securityManager = getSecurityManager();
        if (securityManager == null) {
            if (log.isDebugEnabled()) {
                log.debug("No SecurityManager available in subject context map.  Falling back to SecurityUtils.getSecurityManager() lookup.");
            }
            try {
                securityManager = SecurityUtils.getSecurityManager();
            } catch (UnavailableSecurityManagerException e) {
                if (log.isDebugEnabled()) {
                    log.debug("No SecurityManager available via SecurityUtils.  Heuristics exhausted.", (Throwable) e);
                }
            }
        }
        return securityManager;
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public Serializable getSessionId() {
        return (Serializable) getTypedValue(SESSION_ID, Serializable.class);
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public void setSessionId(Serializable sessionId) {
        nullSafePut(SESSION_ID, sessionId);
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public Subject getSubject() {
        return (Subject) getTypedValue(SUBJECT, Subject.class);
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public void setSubject(Subject subject) {
        nullSafePut(SUBJECT, subject);
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public PrincipalCollection getPrincipals() {
        return (PrincipalCollection) getTypedValue(PRINCIPALS, PrincipalCollection.class);
    }

    private static boolean isEmpty(PrincipalCollection pc) {
        return pc == null || pc.isEmpty();
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public void setPrincipals(PrincipalCollection principals) {
        if (!isEmpty(principals)) {
            put(PRINCIPALS, (Object) principals);
        }
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public PrincipalCollection resolvePrincipals() {
        Session session;
        Subject subject;
        AuthenticationInfo info;
        PrincipalCollection principals = getPrincipals();
        if (isEmpty(principals) && (info = getAuthenticationInfo()) != null) {
            principals = info.getPrincipals();
        }
        if (isEmpty(principals) && (subject = getSubject()) != null) {
            principals = subject.getPrincipals();
        }
        if (isEmpty(principals) && (session = resolveSession()) != null) {
            principals = (PrincipalCollection) session.getAttribute(PRINCIPALS_SESSION_KEY);
        }
        return principals;
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public Session getSession() {
        return (Session) getTypedValue(SESSION, Session.class);
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public void setSession(Session session) {
        nullSafePut(SESSION, session);
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public Session resolveSession() {
        Subject existingSubject;
        Session session = getSession();
        if (session == null && (existingSubject = getSubject()) != null) {
            session = existingSubject.getSession(false);
        }
        return session;
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public boolean isSessionCreationEnabled() {
        Boolean val = (Boolean) getTypedValue(SESSION_CREATION_ENABLED, Boolean.class);
        return val == null || val.booleanValue();
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public void setSessionCreationEnabled(boolean enabled) {
        nullSafePut(SESSION_CREATION_ENABLED, Boolean.valueOf(enabled));
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public boolean isAuthenticated() {
        Boolean authc = (Boolean) getTypedValue(AUTHENTICATED, Boolean.class);
        return authc != null && authc.booleanValue();
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public void setAuthenticated(boolean authc) {
        put(AUTHENTICATED, (Object) Boolean.valueOf(authc));
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public boolean resolveAuthenticated() {
        Session session;
        Boolean authc = (Boolean) getTypedValue(AUTHENTICATED, Boolean.class);
        if (authc == null) {
            AuthenticationInfo info = getAuthenticationInfo();
            authc = Boolean.valueOf(info != null);
        }
        if (!authc.booleanValue() && (session = resolveSession()) != null) {
            Boolean sessionAuthc = (Boolean) session.getAttribute(AUTHENTICATED_SESSION_KEY);
            authc = Boolean.valueOf(sessionAuthc != null && sessionAuthc.booleanValue());
        }
        return authc.booleanValue();
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public AuthenticationInfo getAuthenticationInfo() {
        return (AuthenticationInfo) getTypedValue(AUTHENTICATION_INFO, AuthenticationInfo.class);
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public void setAuthenticationInfo(AuthenticationInfo info) {
        nullSafePut(AUTHENTICATION_INFO, info);
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public AuthenticationToken getAuthenticationToken() {
        return (AuthenticationToken) getTypedValue(AUTHENTICATION_TOKEN, AuthenticationToken.class);
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public void setAuthenticationToken(AuthenticationToken token) {
        nullSafePut(AUTHENTICATION_TOKEN, token);
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public String getHost() {
        return (String) getTypedValue(HOST, String.class);
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public void setHost(String host) {
        if (StringUtils.hasText(host)) {
            put(HOST, (Object) host);
        }
    }

    @Override // org.apache.shiro.subject.SubjectContext
    public String resolveHost() {
        Session session;
        String host = getHost();
        if (host == null) {
            AuthenticationToken token = getAuthenticationToken();
            if (token instanceof HostAuthenticationToken) {
                host = ((HostAuthenticationToken) token).getHost();
            }
        }
        if (host == null && (session = resolveSession()) != null) {
            host = session.getHost();
        }
        return host;
    }
}
