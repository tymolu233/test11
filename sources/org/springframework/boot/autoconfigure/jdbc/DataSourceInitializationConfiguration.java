package org.springframework.boot.autoconfigure.jdbc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.sql.DataSource;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.AnyNestedCondition;
import org.springframework.boot.autoconfigure.condition.ConditionMessage;
import org.springframework.boot.autoconfigure.condition.ConditionOutcome;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnSingleCandidate;
import org.springframework.boot.autoconfigure.condition.SpringBootCondition;
import org.springframework.boot.autoconfigure.sql.init.SqlDataSourceScriptDatabaseInitializer;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.jdbc.DataSourceInitializationMode;
import org.springframework.boot.jdbc.init.DataSourceScriptDatabaseInitializer;
import org.springframework.boot.sql.init.DatabaseInitializationMode;
import org.springframework.boot.sql.init.DatabaseInitializationSettings;
import org.springframework.boot.sql.init.dependency.DatabaseInitializationDependencyConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ConfigurationCondition;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Import;
import org.springframework.core.env.Environment;
import org.springframework.core.type.AnnotatedTypeMetadata;
import org.springframework.jdbc.datasource.SimpleDriverDataSource;
import org.springframework.util.StringUtils;

@Deprecated
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/jdbc/DataSourceInitializationConfiguration.class */
class DataSourceInitializationConfiguration {
    DataSourceInitializationConfiguration() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static DataSource determineDataSource(Supplier<DataSource> dataSource, String username, String password) {
        if (StringUtils.hasText(username) && StringUtils.hasText(password)) {
            return DataSourceBuilder.derivedFrom(dataSource.get()).type(SimpleDriverDataSource.class).username(username).password(password).build();
        }
        return dataSource.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<String> scriptLocations(List<String> locations, String fallback, String platform) {
        if (locations != null) {
            return locations;
        }
        List<String> fallbackLocations = new ArrayList<>();
        fallbackLocations.add("optional:classpath*:" + fallback + "-" + platform + ".sql");
        fallbackLocations.add("optional:classpath*:" + fallback + ".sql");
        return fallbackLocations;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static DatabaseInitializationMode mapMode(DataSourceInitializationMode mode) {
        switch (mode) {
            case ALWAYS:
                return DatabaseInitializationMode.ALWAYS;
            case EMBEDDED:
                return DatabaseInitializationMode.EMBEDDED;
            case NEVER:
                return DatabaseInitializationMode.NEVER;
            default:
                throw new IllegalStateException("Unexpected initialization mode '" + mode + OperatorName.SHOW_TEXT_LINE);
        }
    }

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnSingleCandidate(DataSource.class)
    @ConditionalOnMissingBean({DataSourceScriptDatabaseInitializer.class})
    @Conditional({DifferentCredentialsCondition.class})
    @Import({DatabaseInitializationDependencyConfigurer.class})
    /* renamed from: org.springframework.boot.autoconfigure.jdbc.DataSourceInitializationConfiguration$InitializationSpecificCredentialsDataSourceInitializationConfiguration */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/jdbc/DataSourceInitializationConfiguration$InitializationSpecificCredentialsDataSourceInitializationConfiguration.class */
    static class C0494x3cbf6927 {
        C0494x3cbf6927() {
        }

        @Bean
        SqlDataSourceScriptDatabaseInitializer ddlOnlyScriptDataSourceInitializer(ObjectProvider<DataSource> dataSource, DataSourceProperties properties) {
            DatabaseInitializationSettings settings = new DatabaseInitializationSettings();
            settings.setSchemaLocations(DataSourceInitializationConfiguration.scriptLocations(properties.getSchema(), "schema", properties.getPlatform()));
            settings.setContinueOnError(properties.isContinueOnError());
            settings.setSeparator(properties.getSeparator());
            settings.setEncoding(properties.getSqlScriptEncoding());
            settings.setMode(DataSourceInitializationConfiguration.mapMode(properties.getInitializationMode()));
            dataSource.getClass();
            DataSource initializationDataSource = DataSourceInitializationConfiguration.determineDataSource(dataSource::getObject, properties.getSchemaUsername(), properties.getSchemaPassword());
            return new SqlDataSourceScriptDatabaseInitializer(initializationDataSource, settings);
        }

        @DependsOn({"ddlOnlyScriptDataSourceInitializer"})
        @Bean
        SqlDataSourceScriptDatabaseInitializer dmlOnlyScriptDataSourceInitializer(ObjectProvider<DataSource> dataSource, DataSourceProperties properties) {
            DatabaseInitializationSettings settings = new DatabaseInitializationSettings();
            settings.setDataLocations(DataSourceInitializationConfiguration.scriptLocations(properties.getData(), "data", properties.getPlatform()));
            settings.setContinueOnError(properties.isContinueOnError());
            settings.setSeparator(properties.getSeparator());
            settings.setEncoding(properties.getSqlScriptEncoding());
            settings.setMode(DataSourceInitializationConfiguration.mapMode(properties.getInitializationMode()));
            dataSource.getClass();
            DataSource initializationDataSource = DataSourceInitializationConfiguration.determineDataSource(dataSource::getObject, properties.getDataUsername(), properties.getDataPassword());
            return new SqlDataSourceScriptDatabaseInitializer(initializationDataSource, settings);
        }

        /* renamed from: org.springframework.boot.autoconfigure.jdbc.DataSourceInitializationConfiguration$InitializationSpecificCredentialsDataSourceInitializationConfiguration$DifferentCredentialsCondition */
        /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/jdbc/DataSourceInitializationConfiguration$InitializationSpecificCredentialsDataSourceInitializationConfiguration$DifferentCredentialsCondition.class */
        static class DifferentCredentialsCondition extends AnyNestedCondition {
            DifferentCredentialsCondition() {
                super(ConfigurationCondition.ConfigurationPhase.PARSE_CONFIGURATION);
            }

            @ConditionalOnProperty(prefix = "spring.datasource", name = {"schema-username"})
            /* renamed from: org.springframework.boot.autoconfigure.jdbc.DataSourceInitializationConfiguration$InitializationSpecificCredentialsDataSourceInitializationConfiguration$DifferentCredentialsCondition$SchemaCredentials */
            /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/jdbc/DataSourceInitializationConfiguration$InitializationSpecificCredentialsDataSourceInitializationConfiguration$DifferentCredentialsCondition$SchemaCredentials.class */
            static class SchemaCredentials {
                SchemaCredentials() {
                }
            }

            @ConditionalOnProperty(prefix = "spring.datasource", name = {"data-username"})
            /* renamed from: org.springframework.boot.autoconfigure.jdbc.DataSourceInitializationConfiguration$InitializationSpecificCredentialsDataSourceInitializationConfiguration$DifferentCredentialsCondition$DataCredentials */
            /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/jdbc/DataSourceInitializationConfiguration$InitializationSpecificCredentialsDataSourceInitializationConfiguration$DifferentCredentialsCondition$DataCredentials.class */
            static class DataCredentials {
                DataCredentials() {
                }
            }
        }
    }

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnSingleCandidate(DataSource.class)
    @ConditionalOnMissingBean({DataSourceScriptDatabaseInitializer.class})
    @Conditional({DataSourceInitializationCondition.class})
    @Import({DatabaseInitializationDependencyConfigurer.class})
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/jdbc/DataSourceInitializationConfiguration$SharedCredentialsDataSourceInitializationConfiguration.class */
    static class SharedCredentialsDataSourceInitializationConfiguration {
        SharedCredentialsDataSourceInitializationConfiguration() {
        }

        @Bean
        SqlDataSourceScriptDatabaseInitializer scriptDataSourceInitializer(DataSource dataSource, DataSourceProperties properties) {
            DatabaseInitializationSettings settings = new DatabaseInitializationSettings();
            settings.setSchemaLocations(DataSourceInitializationConfiguration.scriptLocations(properties.getSchema(), "schema", properties.getPlatform()));
            settings.setDataLocations(DataSourceInitializationConfiguration.scriptLocations(properties.getData(), "data", properties.getPlatform()));
            settings.setContinueOnError(properties.isContinueOnError());
            settings.setSeparator(properties.getSeparator());
            settings.setEncoding(properties.getSqlScriptEncoding());
            settings.setMode(DataSourceInitializationConfiguration.mapMode(properties.getInitializationMode()));
            return new SqlDataSourceScriptDatabaseInitializer(dataSource, settings);
        }

        /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/jdbc/DataSourceInitializationConfiguration$SharedCredentialsDataSourceInitializationConfiguration$DataSourceInitializationCondition.class */
        static class DataSourceInitializationCondition extends SpringBootCondition {
            private static final Set<String> INITIALIZATION_PROPERTIES = Collections.unmodifiableSet(new HashSet(Arrays.asList("spring.datasource.initialization-mode", "spring.datasource.platform", "spring.datasource.schema", "spring.datasource.schema[0]", "spring.datasource.schema-username", "spring.datasource.schema-password", "spring.datasource.data", "spring.datasource.data[0]", "spring.datasource.data-username", "spring.datasource.data-password", "spring.datasource.continue-on-error", "spring.datasource.separator", "spring.datasource.sql-script-encoding")));

            DataSourceInitializationCondition() {
            }

            @Override // org.springframework.boot.autoconfigure.condition.SpringBootCondition
            public ConditionOutcome getMatchOutcome(ConditionContext context, AnnotatedTypeMetadata metadata) {
                ConditionMessage.Builder message = ConditionMessage.forCondition("DataSource Initialization", new Object[0]);
                Environment environment = context.getEnvironment();
                Stream<String> stream = INITIALIZATION_PROPERTIES.stream();
                environment.getClass();
                Set<String> configuredProperties = (Set) stream.filter(environment::containsProperty).collect(Collectors.toSet());
                if (configuredProperties.isEmpty()) {
                    return ConditionOutcome.noMatch(message.didNotFind("configured properties").items(INITIALIZATION_PROPERTIES));
                }
                return ConditionOutcome.match(message.found("configured property", "configured properties").items(configuredProperties));
            }
        }
    }
}
