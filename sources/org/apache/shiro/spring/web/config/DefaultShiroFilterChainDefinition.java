package org.apache.shiro.spring.web.config;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-spring-1.13.0.jar:org/apache/shiro/spring/web/config/DefaultShiroFilterChainDefinition.class */
public class DefaultShiroFilterChainDefinition implements ShiroFilterChainDefinition {
    private final Map<String, String> filterChainDefinitionMap = new LinkedHashMap();

    public void addPathDefinition(String antPath, String definition) {
        this.filterChainDefinitionMap.put(antPath, definition);
    }

    public void addPathDefinitions(Map<String, String> pathDefinitions) {
        this.filterChainDefinitionMap.putAll(pathDefinitions);
    }

    @Override // org.apache.shiro.spring.web.config.ShiroFilterChainDefinition
    public Map<String, String> getFilterChainMap() {
        return this.filterChainDefinitionMap;
    }
}
