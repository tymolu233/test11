package org.apache.shiro.spring.web.config;

import java.util.List;
import org.apache.shiro.authc.Authenticator;
import org.apache.shiro.authc.pam.AuthenticationStrategy;
import org.apache.shiro.authz.Authorizer;
import org.apache.shiro.mgt.RememberMeManager;
import org.apache.shiro.mgt.SessionStorageEvaluator;
import org.apache.shiro.mgt.SessionsSecurityManager;
import org.apache.shiro.mgt.SubjectDAO;
import org.apache.shiro.mgt.SubjectFactory;
import org.apache.shiro.realm.Realm;
import org.apache.shiro.session.mgt.SessionFactory;
import org.apache.shiro.session.mgt.SessionManager;
import org.apache.shiro.session.mgt.eis.SessionDAO;
import org.apache.shiro.spring.web.ShiroUrlPathHelper;
import org.apache.shiro.web.servlet.Cookie;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-spring-1.13.0.jar:org/apache/shiro/spring/web/config/ShiroWebConfiguration.class */
public class ShiroWebConfiguration extends AbstractShiroWebConfiguration {
    @Override // org.apache.shiro.spring.config.AbstractShiroConfiguration
    @Bean
    protected SubjectDAO subjectDAO() {
        return super.subjectDAO();
    }

    @Override // org.apache.shiro.spring.web.config.AbstractShiroWebConfiguration, org.apache.shiro.spring.config.AbstractShiroConfiguration
    @Bean
    protected SessionStorageEvaluator sessionStorageEvaluator() {
        return super.sessionStorageEvaluator();
    }

    @Override // org.apache.shiro.spring.config.AbstractShiroConfiguration
    @Bean
    protected SessionFactory sessionFactory() {
        return super.sessionFactory();
    }

    @Override // org.apache.shiro.spring.config.AbstractShiroConfiguration
    @Bean
    protected SessionDAO sessionDAO() {
        return super.sessionDAO();
    }

    @Override // org.apache.shiro.spring.web.config.AbstractShiroWebConfiguration
    @Bean(name = {"sessionCookieTemplate"})
    protected Cookie sessionCookieTemplate() {
        return super.sessionCookieTemplate();
    }

    @Override // org.apache.shiro.spring.web.config.AbstractShiroWebConfiguration
    @Bean(name = {"rememberMeCookieTemplate"})
    protected Cookie rememberMeCookieTemplate() {
        return super.rememberMeCookieTemplate();
    }

    @Override // org.apache.shiro.spring.web.config.AbstractShiroWebConfiguration, org.apache.shiro.spring.config.AbstractShiroConfiguration
    @Bean
    protected RememberMeManager rememberMeManager() {
        return super.rememberMeManager();
    }

    @Override // org.apache.shiro.spring.web.config.AbstractShiroWebConfiguration, org.apache.shiro.spring.config.AbstractShiroConfiguration
    @Bean
    protected SubjectFactory subjectFactory() {
        return super.subjectFactory();
    }

    @Override // org.apache.shiro.spring.config.AbstractShiroConfiguration
    @Bean
    protected Authorizer authorizer() {
        return super.authorizer();
    }

    @Override // org.apache.shiro.spring.config.AbstractShiroConfiguration
    @Bean
    protected AuthenticationStrategy authenticationStrategy() {
        return super.authenticationStrategy();
    }

    @Override // org.apache.shiro.spring.config.AbstractShiroConfiguration
    @Bean
    protected Authenticator authenticator() {
        return super.authenticator();
    }

    @Override // org.apache.shiro.spring.web.config.AbstractShiroWebConfiguration, org.apache.shiro.spring.config.AbstractShiroConfiguration
    @Bean
    protected SessionManager sessionManager() {
        return super.sessionManager();
    }

    @Override // org.apache.shiro.spring.config.AbstractShiroConfiguration
    @Bean
    protected SessionsSecurityManager securityManager(List<Realm> realms) {
        return super.securityManager(realms);
    }

    @Override // org.apache.shiro.spring.web.config.AbstractShiroWebConfiguration
    @Bean
    protected ShiroFilterChainDefinition shiroFilterChainDefinition() {
        return super.shiroFilterChainDefinition();
    }

    @Override // org.apache.shiro.spring.web.config.AbstractShiroWebConfiguration
    @Bean
    protected ShiroUrlPathHelper shiroUrlPathHelper() {
        return super.shiroUrlPathHelper();
    }
}
