package org.springframework.boot.autoconfigure.r2dbc;

import io.r2dbc.pool.ConnectionPool;
import io.r2dbc.pool.ConnectionPoolConfiguration;
import io.r2dbc.spi.ConnectionFactory;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionOutcome;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.SpringBootCondition;
import org.springframework.boot.autoconfigure.r2dbc.R2dbcProperties;
import org.springframework.boot.context.properties.PropertyMapper;
import org.springframework.boot.context.properties.bind.BindResult;
import org.springframework.boot.context.properties.bind.Bindable;
import org.springframework.boot.context.properties.bind.Binder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.core.p008io.ResourceLoader;
import org.springframework.core.type.AnnotatedTypeMetadata;
import org.springframework.util.ClassUtils;
import org.springframework.util.StringUtils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/r2dbc/ConnectionFactoryConfigurations.class */
abstract class ConnectionFactoryConfigurations {
    ConnectionFactoryConfigurations() {
    }

    protected static ConnectionFactory createConnectionFactory(R2dbcProperties properties, ClassLoader classLoader, List<ConnectionFactoryOptionsBuilderCustomizer> optionsCustomizers) {
        try {
            return org.springframework.boot.r2dbc.ConnectionFactoryBuilder.withOptions(new ConnectionFactoryOptionsInitializer().initialize(properties, () -> {
                return org.springframework.boot.r2dbc.EmbeddedDatabaseConnection.get(classLoader);
            })).configure(options -> {
                Iterator it = optionsCustomizers.iterator();
                while (it.hasNext()) {
                    ConnectionFactoryOptionsBuilderCustomizer optionsCustomizer = (ConnectionFactoryOptionsBuilderCustomizer) it.next();
                    optionsCustomizer.customize(options);
                }
            }).build();
        } catch (IllegalStateException ex) {
            String message = ex.getMessage();
            if (message != null && message.contains("driver=pool") && !ClassUtils.isPresent("io.r2dbc.pool.ConnectionPool", classLoader)) {
                throw new MissingR2dbcPoolDependencyException();
            }
            throw ex;
        }
    }

    @ConditionalOnMissingBean({ConnectionFactory.class})
    @Configuration(proxyBeanMethods = false)
    @Conditional({PooledConnectionFactoryCondition.class})
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/r2dbc/ConnectionFactoryConfigurations$PoolConfiguration.class */
    static class PoolConfiguration {
        PoolConfiguration() {
        }

        @Configuration(proxyBeanMethods = false)
        @ConditionalOnClass({ConnectionPool.class})
        /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/r2dbc/ConnectionFactoryConfigurations$PoolConfiguration$PooledConnectionFactoryConfiguration.class */
        static class PooledConnectionFactoryConfiguration {
            PooledConnectionFactoryConfiguration() {
            }

            @Bean(destroyMethod = "dispose")
            ConnectionPool connectionFactory(R2dbcProperties properties, ResourceLoader resourceLoader, ObjectProvider<ConnectionFactoryOptionsBuilderCustomizer> customizers) {
                ConnectionFactory connectionFactory = ConnectionFactoryConfigurations.createConnectionFactory(properties, resourceLoader.getClassLoader(), (List) customizers.orderedStream().collect(Collectors.toList()));
                R2dbcProperties.Pool pool = properties.getPool();
                PropertyMapper map = PropertyMapper.get().alwaysApplyingWhenNonNull();
                ConnectionPoolConfiguration.Builder builder = ConnectionPoolConfiguration.builder(connectionFactory);
                PropertyMapper.Source sourceFrom = map.from((PropertyMapper) pool.getMaxIdleTime());
                builder.getClass();
                sourceFrom.m47to(builder::maxIdleTime);
                PropertyMapper.Source sourceFrom2 = map.from((PropertyMapper) pool.getMaxLifeTime());
                builder.getClass();
                sourceFrom2.m47to(builder::maxLifeTime);
                PropertyMapper.Source sourceFrom3 = map.from((PropertyMapper) pool.getMaxAcquireTime());
                builder.getClass();
                sourceFrom3.m47to(builder::maxAcquireTime);
                PropertyMapper.Source sourceFrom4 = map.from((PropertyMapper) pool.getMaxCreateConnectionTime());
                builder.getClass();
                sourceFrom4.m47to(builder::maxCreateConnectionTime);
                PropertyMapper.Source sourceFrom5 = map.from((PropertyMapper) Integer.valueOf(pool.getInitialSize()));
                builder.getClass();
                sourceFrom5.m47to((v1) -> {
                    r1.initialSize(v1);
                });
                PropertyMapper.Source sourceFrom6 = map.from((PropertyMapper) Integer.valueOf(pool.getMaxSize()));
                builder.getClass();
                sourceFrom6.m47to((v1) -> {
                    r1.maxSize(v1);
                });
                PropertyMapper.Source sourceWhenHasText = map.from((PropertyMapper) pool.getValidationQuery()).whenHasText();
                builder.getClass();
                sourceWhenHasText.m47to(builder::validationQuery);
                PropertyMapper.Source sourceFrom7 = map.from((PropertyMapper) pool.getValidationDepth());
                builder.getClass();
                sourceFrom7.m47to(builder::validationDepth);
                return new ConnectionPool(builder.build());
            }
        }
    }

    @ConditionalOnMissingBean({ConnectionFactory.class})
    @Configuration(proxyBeanMethods = false)
    @ConditionalOnProperty(prefix = "spring.r2dbc.pool", value = {"enabled"}, havingValue = "false", matchIfMissing = true)
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/r2dbc/ConnectionFactoryConfigurations$GenericConfiguration.class */
    static class GenericConfiguration {
        GenericConfiguration() {
        }

        @Bean
        ConnectionFactory connectionFactory(R2dbcProperties properties, ResourceLoader resourceLoader, ObjectProvider<ConnectionFactoryOptionsBuilderCustomizer> customizers) {
            return ConnectionFactoryConfigurations.createConnectionFactory(properties, resourceLoader.getClassLoader(), (List) customizers.orderedStream().collect(Collectors.toList()));
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/r2dbc/ConnectionFactoryConfigurations$PooledConnectionFactoryCondition.class */
    static class PooledConnectionFactoryCondition extends SpringBootCondition {
        PooledConnectionFactoryCondition() {
        }

        @Override // org.springframework.boot.autoconfigure.condition.SpringBootCondition
        public ConditionOutcome getMatchOutcome(ConditionContext context, AnnotatedTypeMetadata metadata) {
            BindResult<R2dbcProperties.Pool> pool = Binder.get(context.getEnvironment()).bind("spring.r2dbc.pool", Bindable.m49of(R2dbcProperties.Pool.class));
            if (hasPoolUrl(context.getEnvironment())) {
                if (pool.isBound()) {
                    throw new MultipleConnectionPoolConfigurationsException();
                }
                return ConditionOutcome.noMatch("URL-based pooling has been configured");
            }
            if (pool.isBound() && !ClassUtils.isPresent("io.r2dbc.pool.ConnectionPool", context.getClassLoader())) {
                throw new MissingR2dbcPoolDependencyException();
            }
            if (pool.orElseGet(R2dbcProperties.Pool::new).isEnabled()) {
                return ConditionOutcome.match("Property-based pooling is enabled");
            }
            return ConditionOutcome.noMatch("Property-based pooling is disabled");
        }

        private boolean hasPoolUrl(Environment environment) {
            String url = environment.getProperty("spring.r2dbc.url");
            return StringUtils.hasText(url) && url.contains(":pool:");
        }
    }
}
