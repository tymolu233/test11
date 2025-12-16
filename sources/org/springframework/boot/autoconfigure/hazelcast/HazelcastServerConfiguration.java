package org.springframework.boot.autoconfigure.hazelcast;

import com.hazelcast.config.Config;
import com.hazelcast.config.XmlConfigBuilder;
import com.hazelcast.config.YamlConfigBuilder;
import com.hazelcast.core.Hazelcast;
import com.hazelcast.core.HazelcastInstance;
import java.io.IOException;
import java.net.URL;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnSingleCandidate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.p008io.Resource;
import org.springframework.core.p008io.ResourceLoader;
import org.springframework.util.ResourceUtils;
import org.springframework.util.StringUtils;

@ConditionalOnMissingBean({HazelcastInstance.class})
@Configuration(proxyBeanMethods = false)
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/hazelcast/HazelcastServerConfiguration.class */
class HazelcastServerConfiguration {
    static final String CONFIG_SYSTEM_PROPERTY = "hazelcast.config";

    HazelcastServerConfiguration() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HazelcastInstance getHazelcastInstance(Config config) {
        if (StringUtils.hasText(config.getInstanceName())) {
            return Hazelcast.getOrCreateHazelcastInstance(config);
        }
        return Hazelcast.newHazelcastInstance(config);
    }

    @ConditionalOnMissingBean({Config.class})
    @Configuration(proxyBeanMethods = false)
    @Conditional({ConfigAvailableCondition.class})
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/hazelcast/HazelcastServerConfiguration$HazelcastServerConfigFileConfiguration.class */
    static class HazelcastServerConfigFileConfiguration {
        HazelcastServerConfigFileConfiguration() {
        }

        @Bean
        HazelcastInstance hazelcastInstance(HazelcastProperties properties, ResourceLoader resourceLoader) throws IOException {
            Resource configLocation = properties.resolveConfigLocation();
            Config config = configLocation != null ? loadConfig(configLocation) : Config.load();
            config.setClassLoader(resourceLoader.getClassLoader());
            return HazelcastServerConfiguration.getHazelcastInstance(config);
        }

        private Config loadConfig(Resource configLocation) throws IOException {
            URL configUrl = configLocation.getURL();
            Config config = loadConfig(configUrl);
            if (ResourceUtils.isFileURL(configUrl)) {
                config.setConfigurationFile(configLocation.getFile());
            } else {
                config.setConfigurationUrl(configUrl);
            }
            return config;
        }

        private static Config loadConfig(URL configUrl) throws IOException {
            String configFileName = configUrl.getPath();
            if (configFileName.endsWith(".yaml") || configFileName.endsWith(".yml")) {
                return new YamlConfigBuilder(configUrl).build();
            }
            return new XmlConfigBuilder(configUrl).build();
        }
    }

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnSingleCandidate(Config.class)
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/hazelcast/HazelcastServerConfiguration$HazelcastServerConfigConfiguration.class */
    static class HazelcastServerConfigConfiguration {
        HazelcastServerConfigConfiguration() {
        }

        @Bean
        HazelcastInstance hazelcastInstance(Config config) {
            return HazelcastServerConfiguration.getHazelcastInstance(config);
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/hazelcast/HazelcastServerConfiguration$ConfigAvailableCondition.class */
    static class ConfigAvailableCondition extends HazelcastConfigResourceCondition {
        ConfigAvailableCondition() {
            super(HazelcastServerConfiguration.CONFIG_SYSTEM_PROPERTY, "file:./hazelcast.xml", "classpath:/hazelcast.xml", "file:./hazelcast.yaml", "classpath:/hazelcast.yaml", "file:./hazelcast.yml", "classpath:/hazelcast.yml");
        }
    }
}
