package org.apache.shiro.spring.web.config;

import java.util.List;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-spring-1.13.0.jar:org/apache/shiro/spring/web/config/ShiroWebFilterConfiguration.class */
public class ShiroWebFilterConfiguration extends AbstractShiroWebFilterConfiguration {
    @Override // org.apache.shiro.spring.web.config.AbstractShiroWebFilterConfiguration
    @Bean
    protected ShiroFilterFactoryBean shiroFilterFactoryBean() {
        return super.shiroFilterFactoryBean();
    }

    @Override // org.apache.shiro.spring.web.config.AbstractShiroWebFilterConfiguration
    @Bean(name = {"globalFilters"})
    protected List<String> globalFilters() {
        return super.globalFilters();
    }
}
