package org.springframework.boot.r2dbc;

import io.r2dbc.pool.ConnectionPool;
import io.r2dbc.pool.ConnectionPoolConfiguration;
import io.r2dbc.pool.PoolingConnectionFactoryProvider;
import io.r2dbc.spi.ConnectionFactories;
import io.r2dbc.spi.ConnectionFactory;
import io.r2dbc.spi.ConnectionFactoryOptions;
import io.r2dbc.spi.ValidationDepth;
import java.time.Duration;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import org.springframework.boot.context.properties.PropertyMapper;
import org.springframework.util.Assert;
import org.springframework.util.ClassUtils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/r2dbc/ConnectionFactoryBuilder.class */
public final class ConnectionFactoryBuilder {
    private static final OptionsCapableWrapper optionsCapableWrapper;
    private static final String COLON = ":";
    private final ConnectionFactoryOptions.Builder optionsBuilder;

    static {
        if (ClassUtils.isPresent("io.r2dbc.pool.ConnectionPool", ConnectionFactoryBuilder.class.getClassLoader())) {
            optionsCapableWrapper = new PoolingAwareOptionsCapableWrapper();
        } else {
            optionsCapableWrapper = new OptionsCapableWrapper();
        }
    }

    private ConnectionFactoryBuilder(ConnectionFactoryOptions.Builder optionsBuilder) {
        this.optionsBuilder = optionsBuilder;
    }

    public static ConnectionFactoryBuilder withUrl(String url) {
        Assert.hasText(url, (Supplier<String>) () -> {
            return "Url must not be null";
        });
        return withOptions(ConnectionFactoryOptions.parse(url).mutate());
    }

    public static ConnectionFactoryBuilder withOptions(ConnectionFactoryOptions.Builder options) {
        return new ConnectionFactoryBuilder(options);
    }

    @Deprecated
    public static ConnectionFactoryBuilder derivefrom(ConnectionFactory connectionFactory) {
        return derivedFrom(connectionFactory);
    }

    public static ConnectionFactoryBuilder derivedFrom(ConnectionFactory connectionFactory) {
        ConnectionFactoryOptions options = extractOptionsIfPossible(connectionFactory);
        if (options == null) {
            throw new IllegalArgumentException("ConnectionFactoryOptions could not be extracted from " + connectionFactory);
        }
        return withOptions(options.mutate());
    }

    private static ConnectionFactoryOptions extractOptionsIfPossible(ConnectionFactory connectionFactory) {
        OptionsCapableConnectionFactory optionsCapable = OptionsCapableConnectionFactory.unwrapFrom(connectionFactory);
        if (optionsCapable != null) {
            return optionsCapable.getOptions();
        }
        return null;
    }

    public ConnectionFactoryBuilder configure(Consumer<ConnectionFactoryOptions.Builder> options) {
        options.accept(this.optionsBuilder);
        return this;
    }

    public ConnectionFactoryBuilder username(String username) {
        return configure(options -> {
            options.option(ConnectionFactoryOptions.USER, username);
        });
    }

    public ConnectionFactoryBuilder password(CharSequence password) {
        return configure(options -> {
            options.option(ConnectionFactoryOptions.PASSWORD, password);
        });
    }

    public ConnectionFactoryBuilder hostname(String host) {
        return configure(options -> {
            options.option(ConnectionFactoryOptions.HOST, host);
        });
    }

    public ConnectionFactoryBuilder port(int port) {
        return configure(options -> {
            options.option(ConnectionFactoryOptions.PORT, Integer.valueOf(port));
        });
    }

    public ConnectionFactoryBuilder database(String database) {
        return configure(options -> {
            options.option(ConnectionFactoryOptions.DATABASE, database);
        });
    }

    public ConnectionFactory build() {
        ConnectionFactoryOptions options = buildOptions();
        return optionsCapableWrapper.buildAndWrap(options);
    }

    public ConnectionFactoryOptions buildOptions() {
        return this.optionsBuilder.build();
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/r2dbc/ConnectionFactoryBuilder$OptionsCapableWrapper.class */
    private static class OptionsCapableWrapper {
        private OptionsCapableWrapper() {
        }

        ConnectionFactory buildAndWrap(ConnectionFactoryOptions options) {
            ConnectionFactory connectionFactory = ConnectionFactories.get(options);
            return new OptionsCapableConnectionFactory(options, connectionFactory);
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/r2dbc/ConnectionFactoryBuilder$PoolingAwareOptionsCapableWrapper.class */
    static final class PoolingAwareOptionsCapableWrapper extends OptionsCapableWrapper {
        private final PoolingConnectionFactoryProvider poolingProvider;

        PoolingAwareOptionsCapableWrapper() {
            super();
            this.poolingProvider = new PoolingConnectionFactoryProvider();
        }

        @Override // org.springframework.boot.r2dbc.ConnectionFactoryBuilder.OptionsCapableWrapper
        ConnectionFactory buildAndWrap(ConnectionFactoryOptions options) {
            if (!this.poolingProvider.supports(options)) {
                return super.buildAndWrap(options);
            }
            ConnectionFactoryOptions delegateOptions = delegateFactoryOptions(options);
            ConnectionFactory connectionFactory = super.buildAndWrap(delegateOptions);
            ConnectionPoolConfiguration poolConfiguration = connectionPoolConfiguration(delegateOptions, connectionFactory);
            return new ConnectionPool(poolConfiguration);
        }

        private ConnectionFactoryOptions delegateFactoryOptions(ConnectionFactoryOptions options) {
            String protocol = (String) options.getRequiredValue(ConnectionFactoryOptions.PROTOCOL);
            if (protocol.trim().length() == 0) {
                throw new IllegalArgumentException(String.format("Protocol %s is not valid.", protocol));
            }
            String[] protocols = protocol.split(":", 2);
            String driverDelegate = protocols[0];
            String protocolDelegate = protocols.length != 2 ? "" : protocols[1];
            return ConnectionFactoryOptions.builder().from(options).option(ConnectionFactoryOptions.DRIVER, driverDelegate).option(ConnectionFactoryOptions.PROTOCOL, protocolDelegate).build();
        }

        ConnectionPoolConfiguration connectionPoolConfiguration(ConnectionFactoryOptions options, ConnectionFactory connectionFactory) {
            ConnectionPoolConfiguration.Builder builder = ConnectionPoolConfiguration.builder(connectionFactory);
            PropertyMapper map = PropertyMapper.get().alwaysApplyingWhenNonNull();
            PropertyMapper.Source sourceM46as = map.from((PropertyMapper) options.getValue(PoolingConnectionFactoryProvider.BACKGROUND_EVICTION_INTERVAL)).m46as(this::toDuration);
            builder.getClass();
            sourceM46as.m47to(builder::backgroundEvictionInterval);
            PropertyMapper.Source sourceM46as2 = map.from((PropertyMapper) options.getValue(PoolingConnectionFactoryProvider.INITIAL_SIZE)).m46as(this::toInteger);
            builder.getClass();
            sourceM46as2.m47to((v1) -> {
                r1.initialSize(v1);
            });
            PropertyMapper.Source sourceM46as3 = map.from((PropertyMapper) options.getValue(PoolingConnectionFactoryProvider.MAX_SIZE)).m46as(this::toInteger);
            builder.getClass();
            sourceM46as3.m47to((v1) -> {
                r1.maxSize(v1);
            });
            PropertyMapper.Source sourceM46as4 = map.from((PropertyMapper) options.getValue(PoolingConnectionFactoryProvider.ACQUIRE_RETRY)).m46as(this::toInteger);
            builder.getClass();
            sourceM46as4.m47to((v1) -> {
                r1.acquireRetry(v1);
            });
            PropertyMapper.Source sourceM46as5 = map.from((PropertyMapper) options.getValue(PoolingConnectionFactoryProvider.MAX_LIFE_TIME)).m46as(this::toDuration);
            builder.getClass();
            sourceM46as5.m47to(builder::maxLifeTime);
            PropertyMapper.Source sourceM46as6 = map.from((PropertyMapper) options.getValue(PoolingConnectionFactoryProvider.MAX_ACQUIRE_TIME)).m46as(this::toDuration);
            builder.getClass();
            sourceM46as6.m47to(builder::maxAcquireTime);
            PropertyMapper.Source sourceM46as7 = map.from((PropertyMapper) options.getValue(PoolingConnectionFactoryProvider.MAX_IDLE_TIME)).m46as(this::toDuration);
            builder.getClass();
            sourceM46as7.m47to(builder::maxIdleTime);
            PropertyMapper.Source sourceM46as8 = map.from((PropertyMapper) options.getValue(PoolingConnectionFactoryProvider.MAX_CREATE_CONNECTION_TIME)).m46as(this::toDuration);
            builder.getClass();
            sourceM46as8.m47to(builder::maxCreateConnectionTime);
            PropertyMapper.Source sourceFrom = map.from((PropertyMapper) options.getValue(PoolingConnectionFactoryProvider.POOL_NAME));
            builder.getClass();
            sourceFrom.m47to(builder::name);
            PropertyMapper.Source sourceM46as9 = map.from((PropertyMapper) options.getValue(PoolingConnectionFactoryProvider.REGISTER_JMX)).m46as(this::toBoolean);
            builder.getClass();
            sourceM46as9.m47to((v1) -> {
                r1.registerJmx(v1);
            });
            PropertyMapper.Source sourceFrom2 = map.from((PropertyMapper) options.getValue(PoolingConnectionFactoryProvider.VALIDATION_QUERY));
            builder.getClass();
            sourceFrom2.m47to(builder::validationQuery);
            PropertyMapper.Source sourceM46as10 = map.from((PropertyMapper) options.getValue(PoolingConnectionFactoryProvider.VALIDATION_DEPTH)).m46as(this::toValidationDepth);
            builder.getClass();
            sourceM46as10.m47to(builder::validationDepth);
            return builder.build();
        }

        private Integer toInteger(Object object) {
            return (Integer) toType(Integer.class, object, Integer::valueOf);
        }

        private Duration toDuration(Object object) {
            return (Duration) toType(Duration.class, object, (v0) -> {
                return Duration.parse(v0);
            });
        }

        private Boolean toBoolean(Object object) {
            return (Boolean) toType(Boolean.class, object, Boolean::valueOf);
        }

        private ValidationDepth toValidationDepth(Object object) {
            return (ValidationDepth) toType(ValidationDepth.class, object, string -> {
                return ValidationDepth.valueOf(string.toUpperCase(Locale.ENGLISH));
            });
        }

        private <T> T toType(Class<T> type, Object object, Function<String, T> converter) {
            if (type.isInstance(object)) {
                return type.cast(object);
            }
            if (object instanceof String) {
                return converter.apply((String) object);
            }
            throw new IllegalArgumentException("Cannot convert '" + object + "' to " + type.getName());
        }
    }
}
