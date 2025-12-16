package org.apache.shiro.authc.pam;

import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.UnknownAccountException;
import org.apache.shiro.realm.Realm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/authc/pam/AllSuccessfulStrategy.class */
public class AllSuccessfulStrategy extends AbstractAuthenticationStrategy {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) AllSuccessfulStrategy.class);

    @Override // org.apache.shiro.authc.pam.AbstractAuthenticationStrategy, org.apache.shiro.authc.pam.AuthenticationStrategy
    public AuthenticationInfo beforeAttempt(Realm realm, AuthenticationToken token, AuthenticationInfo info) throws AuthenticationException {
        if (!realm.supports(token)) {
            String msg = "Realm [" + realm + "] of type [" + realm.getClass().getName() + "] does not support  the submitted AuthenticationToken [" + token + "].  The [" + getClass().getName() + "] implementation requires all configured realm(s) to support and be able to process the submitted AuthenticationToken.";
            throw new UnsupportedTokenException(msg);
        }
        return info;
    }

    @Override // org.apache.shiro.authc.pam.AbstractAuthenticationStrategy, org.apache.shiro.authc.pam.AuthenticationStrategy
    public AuthenticationInfo afterAttempt(Realm realm, AuthenticationToken token, AuthenticationInfo info, AuthenticationInfo aggregate, Throwable t) throws AuthenticationException {
        if (t != null) {
            if (t instanceof AuthenticationException) {
                throw ((AuthenticationException) t);
            }
            String msg = "Unable to acquire account data from realm [" + realm + "].  The [" + getClass().getName() + " implementation requires all configured realm(s) to operate successfully for a successful authentication.";
            throw new AuthenticationException(msg, t);
        }
        if (info == null) {
            String msg2 = "Realm [" + realm + "] could not find any associated account data for the submitted AuthenticationToken [" + token + "].  The [" + getClass().getName() + "] implementation requires all configured realm(s) to acquire valid account data for a submitted token during the log-in process.";
            throw new UnknownAccountException(msg2);
        }
        log.debug("Account successfully authenticated using realm [{}]", realm);
        merge(info, aggregate);
        return aggregate;
    }
}
