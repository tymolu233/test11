package org.apache.shiro.subject.support;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.HostAuthenticationToken;
import org.apache.shiro.authz.AuthorizationException;
import org.apache.shiro.authz.Permission;
import org.apache.shiro.authz.UnauthenticatedException;
import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.session.InvalidSessionException;
import org.apache.shiro.session.ProxiedSession;
import org.apache.shiro.session.Session;
import org.apache.shiro.session.SessionException;
import org.apache.shiro.session.mgt.DefaultSessionContext;
import org.apache.shiro.session.mgt.SessionContext;
import org.apache.shiro.subject.ExecutionException;
import org.apache.shiro.subject.PrincipalCollection;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.util.CollectionUtils;
import org.apache.shiro.util.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/subject/support/DelegatingSubject.class */
public class DelegatingSubject implements Subject {
    private static final Logger log;
    private static final String RUN_AS_PRINCIPALS_SESSION_KEY;
    protected PrincipalCollection principals;
    protected boolean authenticated;
    protected String host;
    protected Session session;
    protected boolean sessionCreationEnabled;
    protected transient SecurityManager securityManager;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !DelegatingSubject.class.desiredAssertionStatus();
        log = LoggerFactory.getLogger((Class<?>) DelegatingSubject.class);
        RUN_AS_PRINCIPALS_SESSION_KEY = DelegatingSubject.class.getName() + ".RUN_AS_PRINCIPALS_SESSION_KEY";
    }

    public DelegatingSubject(SecurityManager securityManager) {
        this(null, false, null, null, securityManager);
    }

    public DelegatingSubject(PrincipalCollection principals, boolean authenticated, String host, Session session, SecurityManager securityManager) {
        this(principals, authenticated, host, session, true, securityManager);
    }

    public DelegatingSubject(PrincipalCollection principals, boolean authenticated, String host, Session session, boolean sessionCreationEnabled, SecurityManager securityManager) {
        if (securityManager == null) {
            throw new IllegalArgumentException("SecurityManager argument cannot be null.");
        }
        this.securityManager = securityManager;
        this.principals = principals;
        this.authenticated = authenticated;
        this.host = host;
        if (session != null) {
            this.session = decorate(session);
        }
        this.sessionCreationEnabled = sessionCreationEnabled;
    }

    protected Session decorate(Session session) {
        if (session == null) {
            throw new IllegalArgumentException("session cannot be null");
        }
        return new StoppingAwareProxiedSession(session, this);
    }

    public SecurityManager getSecurityManager() {
        return this.securityManager;
    }

    private static boolean isEmpty(PrincipalCollection pc) {
        return pc == null || pc.isEmpty();
    }

    protected boolean hasPrincipals() {
        return !isEmpty(getPrincipals());
    }

    public String getHost() {
        return this.host;
    }

    private Object getPrimaryPrincipal(PrincipalCollection principals) {
        if (!isEmpty(principals)) {
            return principals.getPrimaryPrincipal();
        }
        return null;
    }

    @Override // org.apache.shiro.subject.Subject
    public Object getPrincipal() {
        return getPrimaryPrincipal(getPrincipals());
    }

    @Override // org.apache.shiro.subject.Subject
    public PrincipalCollection getPrincipals() {
        List<PrincipalCollection> runAsPrincipals = getRunAsPrincipalsStack();
        return CollectionUtils.isEmpty(runAsPrincipals) ? this.principals : runAsPrincipals.get(0);
    }

    @Override // org.apache.shiro.subject.Subject
    public boolean isPermitted(String permission) {
        return hasPrincipals() && this.securityManager.isPermitted(getPrincipals(), permission);
    }

    @Override // org.apache.shiro.subject.Subject
    public boolean isPermitted(Permission permission) {
        return hasPrincipals() && this.securityManager.isPermitted(getPrincipals(), permission);
    }

    @Override // org.apache.shiro.subject.Subject
    public boolean[] isPermitted(String... permissions) {
        if (hasPrincipals()) {
            return this.securityManager.isPermitted(getPrincipals(), permissions);
        }
        return new boolean[permissions.length];
    }

    @Override // org.apache.shiro.subject.Subject
    public boolean[] isPermitted(List<Permission> permissions) {
        if (hasPrincipals()) {
            return this.securityManager.isPermitted(getPrincipals(), permissions);
        }
        return new boolean[permissions.size()];
    }

    @Override // org.apache.shiro.subject.Subject
    public boolean isPermittedAll(String... permissions) {
        return hasPrincipals() && this.securityManager.isPermittedAll(getPrincipals(), permissions);
    }

    @Override // org.apache.shiro.subject.Subject
    public boolean isPermittedAll(Collection<Permission> permissions) {
        return hasPrincipals() && this.securityManager.isPermittedAll(getPrincipals(), permissions);
    }

    protected void assertAuthzCheckPossible() throws AuthorizationException {
        if (!hasPrincipals()) {
            String msg = "This subject is anonymous - it does not have any identifying principals and authorization operations require an identity to check against.  A Subject instance will acquire these identifying principals automatically after a successful login is performed be executing " + Subject.class.getName() + ".login(AuthenticationToken) or when 'Remember Me' functionality is enabled by the SecurityManager.  This exception can also occur when a previously logged-in Subject has logged out which makes it anonymous again.  Because an identity is currently not known due to any of these conditions, authorization is denied.";
            throw new UnauthenticatedException(msg);
        }
    }

    @Override // org.apache.shiro.subject.Subject
    public void checkPermission(String permission) throws AuthorizationException {
        assertAuthzCheckPossible();
        this.securityManager.checkPermission(getPrincipals(), permission);
    }

    @Override // org.apache.shiro.subject.Subject
    public void checkPermission(Permission permission) throws AuthorizationException {
        assertAuthzCheckPossible();
        this.securityManager.checkPermission(getPrincipals(), permission);
    }

    @Override // org.apache.shiro.subject.Subject
    public void checkPermissions(String... permissions) throws AuthorizationException {
        assertAuthzCheckPossible();
        this.securityManager.checkPermissions(getPrincipals(), permissions);
    }

    @Override // org.apache.shiro.subject.Subject
    public void checkPermissions(Collection<Permission> permissions) throws AuthorizationException {
        assertAuthzCheckPossible();
        this.securityManager.checkPermissions(getPrincipals(), permissions);
    }

    @Override // org.apache.shiro.subject.Subject
    public boolean hasRole(String roleIdentifier) {
        return hasPrincipals() && this.securityManager.hasRole(getPrincipals(), roleIdentifier);
    }

    @Override // org.apache.shiro.subject.Subject
    public boolean[] hasRoles(List<String> roleIdentifiers) {
        if (hasPrincipals()) {
            return this.securityManager.hasRoles(getPrincipals(), roleIdentifiers);
        }
        return new boolean[roleIdentifiers.size()];
    }

    @Override // org.apache.shiro.subject.Subject
    public boolean hasAllRoles(Collection<String> roleIdentifiers) {
        return hasPrincipals() && this.securityManager.hasAllRoles(getPrincipals(), roleIdentifiers);
    }

    @Override // org.apache.shiro.subject.Subject
    public void checkRole(String role) throws AuthorizationException {
        assertAuthzCheckPossible();
        this.securityManager.checkRole(getPrincipals(), role);
    }

    @Override // org.apache.shiro.subject.Subject
    public void checkRoles(String... roleIdentifiers) throws AuthorizationException {
        assertAuthzCheckPossible();
        this.securityManager.checkRoles(getPrincipals(), roleIdentifiers);
    }

    @Override // org.apache.shiro.subject.Subject
    public void checkRoles(Collection<String> roles) throws AuthorizationException {
        assertAuthzCheckPossible();
        this.securityManager.checkRoles(getPrincipals(), roles);
    }

    @Override // org.apache.shiro.subject.Subject
    public void login(AuthenticationToken token) throws AuthenticationException {
        PrincipalCollection principals;
        clearRunAsIdentitiesInternal();
        Subject subject = this.securityManager.login(this, token);
        String host = null;
        if (subject instanceof DelegatingSubject) {
            DelegatingSubject delegating = (DelegatingSubject) subject;
            principals = delegating.principals;
            host = delegating.host;
        } else {
            principals = subject.getPrincipals();
        }
        if (principals == null || principals.isEmpty()) {
            throw new IllegalStateException("Principals returned from securityManager.login( token ) returned a null or empty value.  This value must be non null and populated with one or more elements.");
        }
        this.principals = principals;
        this.authenticated = true;
        if (token instanceof HostAuthenticationToken) {
            host = ((HostAuthenticationToken) token).getHost();
        }
        if (host != null) {
            this.host = host;
        }
        Session session = subject.getSession(false);
        if (session != null) {
            this.session = decorate(session);
        } else {
            this.session = null;
        }
    }

    @Override // org.apache.shiro.subject.Subject
    public boolean isAuthenticated() {
        return this.authenticated && hasPrincipals();
    }

    @Override // org.apache.shiro.subject.Subject
    public boolean isRemembered() {
        PrincipalCollection principals = getPrincipals();
        return (principals == null || principals.isEmpty() || isAuthenticated()) ? false : true;
    }

    protected boolean isSessionCreationEnabled() {
        return this.sessionCreationEnabled;
    }

    @Override // org.apache.shiro.subject.Subject
    public Session getSession() {
        return getSession(true);
    }

    @Override // org.apache.shiro.subject.Subject
    public Session getSession(boolean create) {
        if (log.isTraceEnabled()) {
            log.trace("attempting to get session; create = " + create + "; session is null = " + (this.session == null) + "; session has id = " + ((this.session == null || this.session.getId() == null) ? false : true));
        }
        if (this.session == null && create) {
            if (!isSessionCreationEnabled()) {
                String msg = "Session creation has been disabled for the current subject.  This exception indicates that there is either a programming error (using a session when it should never be used) or that Shiro's configuration needs to be adjusted to allow Sessions to be created for the current Subject.  See the " + DisabledSessionException.class.getName() + " JavaDoc for more.";
                throw new DisabledSessionException(msg);
            }
            log.trace("Starting session for host {}", getHost());
            SessionContext sessionContext = createSessionContext();
            Session session = this.securityManager.start(sessionContext);
            this.session = decorate(session);
        }
        return this.session;
    }

    protected SessionContext createSessionContext() {
        SessionContext sessionContext = new DefaultSessionContext();
        if (StringUtils.hasText(this.host)) {
            sessionContext.setHost(this.host);
        }
        return sessionContext;
    }

    private void clearRunAsIdentitiesInternal() {
        try {
            clearRunAsIdentities();
        } catch (SessionException se) {
            log.debug("Encountered session exception trying to clear 'runAs' identities during logout.  This can generally safely be ignored.", (Throwable) se);
        }
    }

    @Override // org.apache.shiro.subject.Subject
    public void logout() {
        try {
            clearRunAsIdentitiesInternal();
            this.securityManager.logout(this);
        } finally {
            this.session = null;
            this.principals = null;
            this.authenticated = false;
        }
    }

    public void sessionStopped() {
        this.session = null;
    }

    @Override // org.apache.shiro.subject.Subject
    public <V> V execute(Callable<V> callable) throws ExecutionException {
        Callable<V> associated = associateWith(callable);
        try {
            return associated.call();
        } catch (Throwable t) {
            throw new ExecutionException(t);
        }
    }

    @Override // org.apache.shiro.subject.Subject
    public void execute(Runnable runnable) {
        Runnable associated = associateWith(runnable);
        associated.run();
    }

    @Override // org.apache.shiro.subject.Subject
    public <V> Callable<V> associateWith(Callable<V> callable) {
        return new SubjectCallable(this, callable);
    }

    @Override // org.apache.shiro.subject.Subject
    public Runnable associateWith(Runnable runnable) {
        if (runnable instanceof Thread) {
            throw new UnsupportedOperationException("This implementation does not support Thread arguments because of JDK ThreadLocal inheritance mechanisms required by Shiro.  Instead, the method argument should be a non-Thread Runnable and the return value from this method can then be given to an ExecutorService or another Thread.");
        }
        return new SubjectRunnable(this, runnable);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/subject/support/DelegatingSubject$StoppingAwareProxiedSession.class */
    private class StoppingAwareProxiedSession extends ProxiedSession {
        private final DelegatingSubject owner;

        /* synthetic */ StoppingAwareProxiedSession(DelegatingSubject x0, Session x1, DelegatingSubject x2, C03551 x3) {
            this(x1, x2);
        }

        private StoppingAwareProxiedSession(Session target, DelegatingSubject owningSubject) {
            super(target);
            this.owner = owningSubject;
        }

        @Override // org.apache.shiro.session.ProxiedSession, org.apache.shiro.session.Session
        public void stop() throws InvalidSessionException {
            super.stop();
            this.owner.sessionStopped();
        }
    }

    @Override // org.apache.shiro.subject.Subject
    public void runAs(PrincipalCollection principals) throws InvalidSessionException, NullPointerException {
        if (!hasPrincipals()) {
            String msg = "This subject does not yet have an identity.  Assuming the identity of another Subject is only allowed for Subjects with an existing identity.  Try logging this subject in first, or using the " + Subject.Builder.class.getName() + " to build ad hoc Subject instances with identities as necessary.";
            throw new IllegalStateException(msg);
        }
        pushIdentity(principals);
    }

    @Override // org.apache.shiro.subject.Subject
    public boolean isRunAs() {
        List<PrincipalCollection> stack = getRunAsPrincipalsStack();
        return !CollectionUtils.isEmpty(stack);
    }

    @Override // org.apache.shiro.subject.Subject
    public PrincipalCollection getPreviousPrincipals() {
        PrincipalCollection previousPrincipals = null;
        List<PrincipalCollection> stack = getRunAsPrincipalsStack();
        int stackSize = stack != null ? stack.size() : 0;
        if (stackSize > 0) {
            if (stackSize == 1) {
                previousPrincipals = this.principals;
            } else {
                if (!$assertionsDisabled && stack == null) {
                    throw new AssertionError();
                }
                previousPrincipals = stack.get(1);
            }
        }
        return previousPrincipals;
    }

    @Override // org.apache.shiro.subject.Subject
    public PrincipalCollection releaseRunAs() {
        return popIdentity();
    }

    private List<PrincipalCollection> getRunAsPrincipalsStack() {
        Session session = getSession(false);
        if (session != null) {
            try {
                return (List) session.getAttribute(RUN_AS_PRINCIPALS_SESSION_KEY);
            } catch (SessionException se) {
                log.debug("Encountered session exception trying to get 'runAs' principal stack.  This can generally safely be ignored.", (Throwable) se);
                return null;
            }
        }
        return null;
    }

    private void clearRunAsIdentities() throws InvalidSessionException {
        Session session = getSession(false);
        if (session != null) {
            session.removeAttribute(RUN_AS_PRINCIPALS_SESSION_KEY);
        }
    }

    private void pushIdentity(PrincipalCollection principals) throws InvalidSessionException, NullPointerException {
        if (isEmpty(principals)) {
            throw new NullPointerException("Specified Subject principals cannot be null or empty for 'run as' functionality.");
        }
        List<PrincipalCollection> stack = getRunAsPrincipalsStack();
        if (stack == null) {
            stack = new CopyOnWriteArrayList();
        }
        stack.add(0, principals);
        Session session = getSession();
        session.setAttribute(RUN_AS_PRINCIPALS_SESSION_KEY, stack);
    }

    private PrincipalCollection popIdentity() throws InvalidSessionException {
        PrincipalCollection popped = null;
        List<PrincipalCollection> stack = getRunAsPrincipalsStack();
        if (!CollectionUtils.isEmpty(stack)) {
            popped = stack.remove(0);
            if (!CollectionUtils.isEmpty(stack)) {
                Session session = getSession();
                session.setAttribute(RUN_AS_PRINCIPALS_SESSION_KEY, stack);
            } else {
                clearRunAsIdentities();
            }
        }
        return popped;
    }
}
