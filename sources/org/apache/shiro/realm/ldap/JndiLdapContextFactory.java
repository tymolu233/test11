package org.apache.shiro.realm.ldap;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import javax.naming.AuthenticationException;
import javax.naming.NamingException;
import javax.naming.ldap.Control;
import javax.naming.ldap.InitialLdapContext;
import javax.naming.ldap.LdapContext;
import org.apache.shiro.util.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/realm/ldap/JndiLdapContextFactory.class */
public class JndiLdapContextFactory implements LdapContextFactory {
    protected static final String SUN_CONNECTION_POOLING_PROPERTY = "com.sun.jndi.ldap.connect.pool";
    protected static final String DEFAULT_CONTEXT_FACTORY_CLASS_NAME = "com.sun.jndi.ldap.LdapCtxFactory";
    protected static final String SIMPLE_AUTHENTICATION_MECHANISM_NAME = "simple";
    protected static final String DEFAULT_REFERRAL = "follow";
    private static final Logger log = LoggerFactory.getLogger((Class<?>) JndiLdapContextFactory.class);
    private Map<String, Object> environment = new HashMap();
    private boolean poolingEnabled;
    private String systemPassword;
    private String systemUsername;

    public JndiLdapContextFactory() {
        setContextFactoryClassName(DEFAULT_CONTEXT_FACTORY_CLASS_NAME);
        setReferral(DEFAULT_REFERRAL);
        this.poolingEnabled = true;
    }

    public void setAuthenticationMechanism(String authenticationMechanism) {
        setEnvironmentProperty("java.naming.security.authentication", authenticationMechanism);
    }

    public String getAuthenticationMechanism() {
        return (String) getEnvironmentProperty("java.naming.security.authentication");
    }

    public void setContextFactoryClassName(String contextFactoryClassName) {
        setEnvironmentProperty("java.naming.factory.initial", contextFactoryClassName);
    }

    public String getContextFactoryClassName() {
        return (String) getEnvironmentProperty("java.naming.factory.initial");
    }

    public Map getEnvironment() {
        return this.environment;
    }

    public void setEnvironment(Map env) {
        this.environment = env;
    }

    private Object getEnvironmentProperty(String name) {
        return this.environment.get(name);
    }

    private void setEnvironmentProperty(String name, String value) {
        if (StringUtils.hasText(value)) {
            this.environment.put(name, value);
        } else {
            this.environment.remove(name);
        }
    }

    public boolean isPoolingEnabled() {
        return this.poolingEnabled;
    }

    public void setPoolingEnabled(boolean poolingEnabled) {
        this.poolingEnabled = poolingEnabled;
    }

    public void setReferral(String referral) {
        setEnvironmentProperty("java.naming.referral", referral);
    }

    public String getReferral() {
        return (String) getEnvironmentProperty("java.naming.referral");
    }

    public void setUrl(String url) {
        setEnvironmentProperty("java.naming.provider.url", url);
    }

    public String getUrl() {
        return (String) getEnvironmentProperty("java.naming.provider.url");
    }

    public void setSystemPassword(String systemPassword) {
        this.systemPassword = systemPassword;
    }

    public String getSystemPassword() {
        return this.systemPassword;
    }

    public void setSystemUsername(String systemUsername) {
        this.systemUsername = systemUsername;
    }

    public String getSystemUsername() {
        return this.systemUsername;
    }

    @Override // org.apache.shiro.realm.ldap.LdapContextFactory
    public LdapContext getSystemLdapContext() throws NamingException {
        return getLdapContext((Object) getSystemUsername(), (Object) getSystemPassword());
    }

    @Override // org.apache.shiro.realm.ldap.LdapContextFactory
    @Deprecated
    public LdapContext getLdapContext(String username, String password) throws NamingException {
        return getLdapContext((Object) username, (Object) password);
    }

    protected boolean isPoolingConnections(Object principal) {
        return isPoolingEnabled() && principal != null && principal.equals(getSystemUsername());
    }

    @Override // org.apache.shiro.realm.ldap.LdapContextFactory
    public LdapContext getLdapContext(Object principal, Object credentials) throws IllegalStateException, NamingException, AuthenticationException {
        String url = getUrl();
        if (url == null) {
            throw new IllegalStateException("An LDAP URL must be specified of the form ldap://<hostname>:<port>");
        }
        Hashtable<String, Object> env = new Hashtable<>(this.environment);
        Object authcMech = getAuthenticationMechanism();
        if (authcMech == null && (principal != null || credentials != null)) {
            env.put("java.naming.security.authentication", SIMPLE_AUTHENTICATION_MECHANISM_NAME);
        }
        if (principal != null) {
            env.put("java.naming.security.principal", principal);
        }
        if (credentials != null) {
            env.put("java.naming.security.credentials", credentials);
        }
        boolean pooling = isPoolingConnections(principal);
        if (pooling) {
            env.put(SUN_CONNECTION_POOLING_PROPERTY, "true");
        }
        if (log.isDebugEnabled()) {
            Logger logger = log;
            Object[] objArr = new Object[3];
            objArr[0] = url;
            objArr[1] = principal;
            objArr[2] = pooling ? "enabled" : "disabled";
            logger.debug("Initializing LDAP context using URL [{}] and principal [{}] with pooling {}", objArr);
        }
        validateAuthenticationInfo(env);
        return createLdapContext(env);
    }

    protected LdapContext createLdapContext(Hashtable env) throws NamingException {
        return new InitialLdapContext(env, (Control[]) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.naming.AuthenticationException */
    protected void validateAuthenticationInfo(Hashtable<String, Object> environment) throws AuthenticationException {
        if (SIMPLE_AUTHENTICATION_MECHANISM_NAME.equals(environment.get("java.naming.security.authentication")) && environment.get("java.naming.security.principal") != null && StringUtils.hasText(String.valueOf(environment.get("java.naming.security.principal")))) {
            Object credentials = environment.get("java.naming.security.credentials");
            if (credentials == null || (((credentials instanceof byte[]) && ((byte[]) credentials).length <= 0) || (((credentials instanceof char[]) && ((char[]) credentials).length <= 0) || (String.class.isInstance(credentials) && !StringUtils.hasText(String.valueOf(credentials)))))) {
                throw new AuthenticationException("LDAP Simple authentication requires both a principal and credentials.");
            }
        }
    }
}
