package org.springframework.boot.autoconfigure.r2dbc;

import io.r2dbc.spi.ConnectionFactories;
import io.r2dbc.spi.ConnectionFactory;
import io.r2dbc.spi.ConnectionFactoryOptions;
import java.util.function.Consumer;
import java.util.function.Supplier;

@Deprecated
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/r2dbc/ConnectionFactoryBuilder.class */
public final class ConnectionFactoryBuilder {
    private final ConnectionFactoryOptions.Builder optionsBuilder;

    private ConnectionFactoryBuilder(ConnectionFactoryOptions.Builder optionsBuilder) {
        this.optionsBuilder = optionsBuilder;
    }

    /* renamed from: of */
    public static ConnectionFactoryBuilder m37of(R2dbcProperties properties, Supplier<EmbeddedDatabaseConnection> embeddedDatabaseConnection) {
        return new ConnectionFactoryBuilder(new ConnectionFactoryOptionsInitializer().initialize(properties, adapt(embeddedDatabaseConnection)));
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
        return ConnectionFactories.get(buildOptions());
    }

    public ConnectionFactoryOptions buildOptions() {
        return this.optionsBuilder.build();
    }

    private static Supplier<org.springframework.boot.r2dbc.EmbeddedDatabaseConnection> adapt(Supplier<EmbeddedDatabaseConnection> embeddedDatabaseConnection) {
        return () -> {
            EmbeddedDatabaseConnection connection = (EmbeddedDatabaseConnection) embeddedDatabaseConnection.get();
            if (connection != null) {
                return org.springframework.boot.r2dbc.EmbeddedDatabaseConnection.valueOf(connection.name());
            }
            return null;
        };
    }
}
