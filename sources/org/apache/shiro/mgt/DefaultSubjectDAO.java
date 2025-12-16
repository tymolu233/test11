package org.apache.shiro.mgt;

import java.lang.reflect.Field;
import org.apache.shiro.session.InvalidSessionException;
import org.apache.shiro.session.Session;
import org.apache.shiro.subject.PrincipalCollection;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.subject.support.DefaultSubjectContext;
import org.apache.shiro.subject.support.DelegatingSubject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/mgt/DefaultSubjectDAO.class */
public class DefaultSubjectDAO implements SubjectDAO {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) DefaultSubjectDAO.class);
    private SessionStorageEvaluator sessionStorageEvaluator = new DefaultSessionStorageEvaluator();

    protected boolean isSessionStorageEnabled(Subject subject) {
        return getSessionStorageEvaluator().isSessionStorageEnabled(subject);
    }

    public SessionStorageEvaluator getSessionStorageEvaluator() {
        return this.sessionStorageEvaluator;
    }

    public void setSessionStorageEvaluator(SessionStorageEvaluator sessionStorageEvaluator) {
        this.sessionStorageEvaluator = sessionStorageEvaluator;
    }

    @Override // org.apache.shiro.mgt.SubjectDAO
    public Subject save(Subject subject) throws InvalidSessionException, NoSuchFieldException {
        if (isSessionStorageEnabled(subject)) {
            saveToSession(subject);
        } else {
            log.trace("Session storage of subject state for Subject [{}] has been disabled: identity and authentication state are expected to be initialized on every request or invocation.", subject);
        }
        return subject;
    }

    protected void saveToSession(Subject subject) throws InvalidSessionException, NoSuchFieldException {
        mergePrincipals(subject);
        mergeAuthenticationState(subject);
    }

    private static boolean isEmpty(PrincipalCollection pc) {
        return pc == null || pc.isEmpty();
    }

    protected void mergePrincipals(Subject subject) throws InvalidSessionException, NoSuchFieldException {
        PrincipalCollection currentPrincipals = null;
        if (subject.isRunAs() && (subject instanceof DelegatingSubject)) {
            try {
                Field field = DelegatingSubject.class.getDeclaredField("principals");
                field.setAccessible(true);
                currentPrincipals = (PrincipalCollection) field.get(subject);
            } catch (Exception e) {
                throw new IllegalStateException("Unable to access DelegatingSubject principals property.", e);
            }
        }
        if (currentPrincipals == null || currentPrincipals.isEmpty()) {
            currentPrincipals = subject.getPrincipals();
        }
        Session session = subject.getSession(false);
        if (session == null) {
            if (!isEmpty(currentPrincipals)) {
                subject.getSession().setAttribute(DefaultSubjectContext.PRINCIPALS_SESSION_KEY, currentPrincipals);
                return;
            }
            return;
        }
        PrincipalCollection existingPrincipals = (PrincipalCollection) session.getAttribute(DefaultSubjectContext.PRINCIPALS_SESSION_KEY);
        if (isEmpty(currentPrincipals)) {
            if (!isEmpty(existingPrincipals)) {
                session.removeAttribute(DefaultSubjectContext.PRINCIPALS_SESSION_KEY);
            }
        } else if (!currentPrincipals.equals(existingPrincipals)) {
            session.setAttribute(DefaultSubjectContext.PRINCIPALS_SESSION_KEY, currentPrincipals);
        }
    }

    protected void mergeAuthenticationState(Subject subject) throws InvalidSessionException {
        Session session = subject.getSession(false);
        if (session == null) {
            if (subject.isAuthenticated()) {
                subject.getSession().setAttribute(DefaultSubjectContext.AUTHENTICATED_SESSION_KEY, Boolean.TRUE);
                return;
            }
            return;
        }
        Boolean existingAuthc = (Boolean) session.getAttribute(DefaultSubjectContext.AUTHENTICATED_SESSION_KEY);
        if (subject.isAuthenticated()) {
            if (existingAuthc == null || !existingAuthc.booleanValue()) {
                session.setAttribute(DefaultSubjectContext.AUTHENTICATED_SESSION_KEY, Boolean.TRUE);
                return;
            }
            return;
        }
        if (existingAuthc != null) {
            session.removeAttribute(DefaultSubjectContext.AUTHENTICATED_SESSION_KEY);
        }
    }

    protected void removeFromSession(Subject subject) throws InvalidSessionException {
        Session session = subject.getSession(false);
        if (session != null) {
            session.removeAttribute(DefaultSubjectContext.AUTHENTICATED_SESSION_KEY);
            session.removeAttribute(DefaultSubjectContext.PRINCIPALS_SESSION_KEY);
        }
    }

    @Override // org.apache.shiro.mgt.SubjectDAO
    public void delete(Subject subject) throws InvalidSessionException {
        removeFromSession(subject);
    }
}
