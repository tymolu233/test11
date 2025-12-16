package com.example.doctoolkit.shiro;

import ch.qos.logback.classic.ClassicConstants;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.shiro.mgt.RememberMeManager;
import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.web.mgt.CookieRememberMeManager;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/example/doctoolkit/shiro/ShiroConfig.class */
public class ShiroConfig {
    @Bean
    public UserRealm getRealm() {
        return new UserRealm();
    }

    @Bean
    RememberMeManager cookieRememberMeManager() {
        CookieRememberMeManager cookieRememberMeManager = new CookieRememberMeManager();
        cookieRememberMeManager.setCipherKey(Base64.getDecoder().decode("mxpYFvXYP6NuuTJ3xs9ybg=="));
        return cookieRememberMeManager;
    }

    @Bean
    SecurityManager securityManager(UserRealm userRealm, RememberMeManager cookieRememberMeManager) {
        DefaultWebSecurityManager manager = new DefaultWebSecurityManager();
        manager.setRealm(userRealm);
        manager.setRememberMeManager(cookieRememberMeManager);
        return manager;
    }

    @Bean
    public ShiroFilterFactoryBean ShiroFilterFactoryBean(SecurityManager securityManager) {
        ShiroFilterFactoryBean shiroFilterFactoryBean = new ShiroFilterFactoryBean();
        shiroFilterFactoryBean.setSecurityManager(securityManager);
        shiroFilterFactoryBean.setLoginUrl("/admin/login");
        shiroFilterFactoryBean.setUnauthorizedUrl("/admin/loginFailed");
        Map filterMap = new LinkedHashMap();
        filterMap.put("/admin/login", "anon");
        filterMap.put("/admin/doLogin", "anon");
        filterMap.put("/admin/loginFailed", "anon");
        filterMap.put("/admin/home", ClassicConstants.USER_MDC_KEY);
        shiroFilterFactoryBean.setFilterChainDefinitionMap(filterMap);
        return shiroFilterFactoryBean;
    }
}
