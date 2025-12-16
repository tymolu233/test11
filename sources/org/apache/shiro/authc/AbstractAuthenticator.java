package org.apache.shiro.authc;

import java.util.ArrayList;
import java.util.Collection;
import org.apache.shiro.subject.PrincipalCollection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/AbstractAuthenticator.class */
public abstract class AbstractAuthenticator implements Authenticator, LogoutAware {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) AbstractAuthenticator.class);
    private Collection<AuthenticationListener> listeners = new ArrayList();

    protected abstract AuthenticationInfo doAuthenticate(AuthenticationToken authenticationToken) throws AuthenticationException;

    public void setAuthenticationListeners(Collection<AuthenticationListener> listeners) {
        if (listeners == null) {
            this.listeners = new ArrayList();
        } else {
            this.listeners = listeners;
        }
    }

    public Collection<AuthenticationListener> getAuthenticationListeners() {
        return this.listeners;
    }

    protected void notifySuccess(AuthenticationToken token, AuthenticationInfo info) {
        for (AuthenticationListener listener : this.listeners) {
            listener.onSuccess(token, info);
        }
    }

    protected void notifyFailure(AuthenticationToken token, AuthenticationException ae) {
        for (AuthenticationListener listener : this.listeners) {
            listener.onFailure(token, ae);
        }
    }

    protected void notifyLogout(PrincipalCollection principals) {
        for (AuthenticationListener listener : this.listeners) {
            listener.onLogout(principals);
        }
    }

    @Override // org.apache.shiro.authc.LogoutAware
    public void onLogout(PrincipalCollection principals) {
        notifyLogout(principals);
    }

    @Override // org.apache.shiro.authc.Authenticator
    public final AuthenticationInfo authenticate(AuthenticationToken token) throws AuthenticationException {
        if (token == null) {
            throw new IllegalArgumentException("Method argument (authentication token) cannot be null.");
        }
        log.trace("Authentication attempt received for token [{}]", token);
        try {
            AuthenticationInfo info = doAuthenticate(token);
            if (info == null) {
                throw new AuthenticationException("No account information found for authentication token [" + token + "] by this Authenticator instance.  Please check that it is configured correctly.");
            }
            log.debug("Authentication successful for token [{}].  Returned account [{}]", token, info);
            notifySuccess(token, info);
            return info;
        } catch (Throwable t) {
            AuthenticationException ae = null;
            if (t instanceof AuthenticationException) {
                ae = (AuthenticationException) t;
            }
            if (ae == null) {
                String msg = "Authentication failed for token submission [" + token + "].  Possible unexpected error? (Typical or expected login exceptions should extend from AuthenticationException).";
                ae = new AuthenticationException(msg, t);
                if (log.isWarnEnabled()) {
                    log.warn(msg, t);
                }
            }
            try {
                notifyFailure(token, ae);
            } catch (Throwable t2) {
                if (log.isWarnEnabled()) {
                    log.warn("Unable to send notification for failed authentication attempt - listener error?.  Please check your AuthenticationListener implementation(s).  Logging sending exception and propagating original AuthenticationException instead...", t2);
                }
            }
            throw ae;
        }
    }
}
