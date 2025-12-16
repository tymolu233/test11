package org.springframework.boot.autoconfigure.flyway;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import javax.sql.DataSource;
import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.MigrationVersion;
import org.flywaydb.core.api.callback.Callback;
import org.flywaydb.core.api.configuration.FluentConfiguration;
import org.flywaydb.core.api.migration.JavaMigration;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.condition.AnyNestedCondition;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.JdbcTemplateAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.boot.context.properties.ConfigurationPropertiesBinding;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.context.properties.PropertyMapper;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.jdbc.DatabaseDriver;
import org.springframework.boot.sql.init.dependency.DatabaseInitializationDependencyConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ConfigurationCondition;
import org.springframework.context.annotation.Import;
import org.springframework.core.convert.TypeDescriptor;
import org.springframework.core.convert.converter.GenericConverter;
import org.springframework.core.p008io.ResourceLoader;
import org.springframework.jdbc.datasource.SimpleDriverDataSource;
import org.springframework.jdbc.support.JdbcUtils;
import org.springframework.jdbc.support.MetaDataAccessException;
import org.springframework.util.Assert;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

@Configuration(proxyBeanMethods = false)
@ConditionalOnClass({Flyway.class})
@AutoConfigureAfter({DataSourceAutoConfiguration.class, JdbcTemplateAutoConfiguration.class, HibernateJpaAutoConfiguration.class})
@Conditional({FlywayDataSourceCondition.class})
@ConditionalOnProperty(prefix = "spring.flyway", name = {"enabled"}, matchIfMissing = true)
@Import({DatabaseInitializationDependencyConfigurer.class})
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/flyway/FlywayAutoConfiguration.class */
public class FlywayAutoConfiguration {
    @ConfigurationPropertiesBinding
    @Bean
    public StringOrNumberToMigrationVersionConverter stringOrNumberMigrationVersionConverter() {
        return new StringOrNumberToMigrationVersionConverter();
    }

    @Bean
    public FlywaySchemaManagementProvider flywayDefaultDdlModeProvider(ObjectProvider<Flyway> flyways) {
        return new FlywaySchemaManagementProvider(flyways);
    }

    @EnableConfigurationProperties({FlywayProperties.class})
    @Configuration(proxyBeanMethods = false)
    @ConditionalOnClass({JdbcUtils.class})
    @ConditionalOnMissingBean({Flyway.class})
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/flyway/FlywayAutoConfiguration$FlywayConfiguration.class */
    public static class FlywayConfiguration {
        @Bean
        public Flyway flyway(FlywayProperties properties, ResourceLoader resourceLoader, ObjectProvider<DataSource> dataSource, @FlywayDataSource ObjectProvider<DataSource> flywayDataSource, ObjectProvider<FlywayConfigurationCustomizer> fluentConfigurationCustomizers, ObjectProvider<JavaMigration> javaMigrations, ObjectProvider<Callback> callbacks) {
            FluentConfiguration configuration = new FluentConfiguration(resourceLoader.getClassLoader());
            configureDataSource(configuration, properties, flywayDataSource.getIfAvailable(), dataSource.getIfUnique());
            checkLocationExists(configuration.getDataSource(), properties, resourceLoader);
            configureProperties(configuration, properties);
            List<Callback> orderedCallbacks = (List) callbacks.orderedStream().collect(Collectors.toList());
            configureCallbacks(configuration, orderedCallbacks);
            fluentConfigurationCustomizers.orderedStream().forEach(customizer -> {
                customizer.customize(configuration);
            });
            configureFlywayCallbacks(configuration, orderedCallbacks);
            List<JavaMigration> migrations = (List) javaMigrations.stream().collect(Collectors.toList());
            configureJavaMigrations(configuration, migrations);
            return configuration.load();
        }

        private void configureDataSource(FluentConfiguration configuration, FlywayProperties properties, DataSource flywayDataSource, DataSource dataSource) {
            DataSource migrationDataSource = getMigrationDataSource(properties, flywayDataSource, dataSource);
            configuration.dataSource(migrationDataSource);
        }

        private DataSource getMigrationDataSource(FlywayProperties properties, DataSource flywayDataSource, DataSource dataSource) {
            if (flywayDataSource != null) {
                return flywayDataSource;
            }
            if (properties.getUrl() != null) {
                DataSourceBuilder<?> builder = DataSourceBuilder.create().type(SimpleDriverDataSource.class);
                builder.url(properties.getUrl());
                applyCommonBuilderProperties(properties, builder);
                return builder.build();
            }
            if (properties.getUser() != null && dataSource != null) {
                DataSourceBuilder<?> builder2 = DataSourceBuilder.derivedFrom(dataSource).type(SimpleDriverDataSource.class);
                applyCommonBuilderProperties(properties, builder2);
                return builder2.build();
            }
            Assert.state(dataSource != null, "Flyway migration DataSource missing");
            return dataSource;
        }

        private void applyCommonBuilderProperties(FlywayProperties properties, DataSourceBuilder<?> builder) {
            builder.username(properties.getUser());
            builder.password(properties.getPassword());
            if (StringUtils.hasText(properties.getDriverClassName())) {
                builder.driverClassName(properties.getDriverClassName());
            }
        }

        private void checkLocationExists(DataSource dataSource, FlywayProperties properties, ResourceLoader resourceLoader) {
            if (properties.isCheckLocation()) {
                List<String> locations = new LocationResolver(dataSource).resolveLocations(properties.getLocations());
                if (!hasAtLeastOneLocation(resourceLoader, locations)) {
                    throw new FlywayMigrationScriptMissingException(locations);
                }
            }
        }

        private void configureProperties(FluentConfiguration configuration, FlywayProperties properties) {
            PropertyMapper map = PropertyMapper.get().alwaysApplyingWhenNonNull();
            String[] locations = (String[]) new LocationResolver(configuration.getDataSource()).resolveLocations(properties.getLocations()).toArray(new String[0]);
            configureFailOnMissingLocations(configuration, properties.isFailOnMissingLocations());
            PropertyMapper.Source sourceFrom = map.from((PropertyMapper) locations);
            configuration.getClass();
            sourceFrom.m47to(configuration::locations);
            PropertyMapper.Source sourceFrom2 = map.from((PropertyMapper) properties.getEncoding());
            configuration.getClass();
            sourceFrom2.m47to(configuration::encoding);
            PropertyMapper.Source sourceFrom3 = map.from((PropertyMapper) Integer.valueOf(properties.getConnectRetries()));
            configuration.getClass();
            sourceFrom3.m47to((v1) -> {
                r1.connectRetries(v1);
            });
            map.from((PropertyMapper) properties.getConnectRetriesInterval()).m47to(interval -> {
                configuration.connectRetriesInterval((int) interval.getSeconds());
            });
            map.from((PropertyMapper) properties.getLockRetryCount()).m47to(lockRetryCount -> {
                configuration.lockRetryCount(lockRetryCount.intValue());
            });
            map.from((PropertyMapper) properties.getDefaultSchema()).m47to(schema -> {
                configuration.defaultSchema(schema);
            });
            PropertyMapper.Source sourceM46as = map.from((PropertyMapper) properties.getSchemas()).m46as((v0) -> {
                return StringUtils.toStringArray(v0);
            });
            configuration.getClass();
            sourceM46as.m47to(configuration::schemas);
            configureCreateSchemas(configuration, properties.isCreateSchemas());
            PropertyMapper.Source sourceFrom4 = map.from((PropertyMapper) properties.getTable());
            configuration.getClass();
            sourceFrom4.m47to(configuration::table);
            map.from((PropertyMapper) properties.getTablespace()).m47to(tablespace -> {
                configuration.tablespace(tablespace);
            });
            PropertyMapper.Source sourceFrom5 = map.from((PropertyMapper) properties.getBaselineDescription());
            configuration.getClass();
            sourceFrom5.m47to(configuration::baselineDescription);
            PropertyMapper.Source sourceFrom6 = map.from((PropertyMapper) properties.getBaselineVersion());
            configuration.getClass();
            sourceFrom6.m47to(configuration::baselineVersion);
            PropertyMapper.Source sourceFrom7 = map.from((PropertyMapper) properties.getInstalledBy());
            configuration.getClass();
            sourceFrom7.m47to(configuration::installedBy);
            PropertyMapper.Source sourceFrom8 = map.from((PropertyMapper) properties.getPlaceholders());
            configuration.getClass();
            sourceFrom8.m47to(configuration::placeholders);
            PropertyMapper.Source sourceFrom9 = map.from((PropertyMapper) properties.getPlaceholderPrefix());
            configuration.getClass();
            sourceFrom9.m47to(configuration::placeholderPrefix);
            PropertyMapper.Source sourceFrom10 = map.from((PropertyMapper) properties.getPlaceholderSuffix());
            configuration.getClass();
            sourceFrom10.m47to(configuration::placeholderSuffix);
            PropertyMapper.Source sourceFrom11 = map.from((PropertyMapper) Boolean.valueOf(properties.isPlaceholderReplacement()));
            configuration.getClass();
            sourceFrom11.m47to((v1) -> {
                r1.placeholderReplacement(v1);
            });
            PropertyMapper.Source sourceFrom12 = map.from((PropertyMapper) properties.getSqlMigrationPrefix());
            configuration.getClass();
            sourceFrom12.m47to(configuration::sqlMigrationPrefix);
            PropertyMapper.Source sourceM46as2 = map.from((PropertyMapper) properties.getSqlMigrationSuffixes()).m46as((v0) -> {
                return StringUtils.toStringArray(v0);
            });
            configuration.getClass();
            sourceM46as2.m47to(configuration::sqlMigrationSuffixes);
            PropertyMapper.Source sourceFrom13 = map.from((PropertyMapper) properties.getSqlMigrationSeparator());
            configuration.getClass();
            sourceFrom13.m47to(configuration::sqlMigrationSeparator);
            PropertyMapper.Source sourceFrom14 = map.from((PropertyMapper) properties.getRepeatableSqlMigrationPrefix());
            configuration.getClass();
            sourceFrom14.m47to(configuration::repeatableSqlMigrationPrefix);
            PropertyMapper.Source sourceFrom15 = map.from((PropertyMapper) properties.getTarget());
            configuration.getClass();
            sourceFrom15.m47to(configuration::target);
            PropertyMapper.Source sourceFrom16 = map.from((PropertyMapper) Boolean.valueOf(properties.isBaselineOnMigrate()));
            configuration.getClass();
            sourceFrom16.m47to((v1) -> {
                r1.baselineOnMigrate(v1);
            });
            PropertyMapper.Source sourceFrom17 = map.from((PropertyMapper) Boolean.valueOf(properties.isCleanDisabled()));
            configuration.getClass();
            sourceFrom17.m47to((v1) -> {
                r1.cleanDisabled(v1);
            });
            PropertyMapper.Source sourceFrom18 = map.from((PropertyMapper) Boolean.valueOf(properties.isCleanOnValidationError()));
            configuration.getClass();
            sourceFrom18.m47to((v1) -> {
                r1.cleanOnValidationError(v1);
            });
            PropertyMapper.Source sourceFrom19 = map.from((PropertyMapper) Boolean.valueOf(properties.isGroup()));
            configuration.getClass();
            sourceFrom19.m47to((v1) -> {
                r1.group(v1);
            });
            configureIgnoredMigrations(configuration, properties, map);
            PropertyMapper.Source sourceFrom20 = map.from((PropertyMapper) Boolean.valueOf(properties.isMixed()));
            configuration.getClass();
            sourceFrom20.m47to((v1) -> {
                r1.mixed(v1);
            });
            PropertyMapper.Source sourceFrom21 = map.from((PropertyMapper) Boolean.valueOf(properties.isOutOfOrder()));
            configuration.getClass();
            sourceFrom21.m47to((v1) -> {
                r1.outOfOrder(v1);
            });
            PropertyMapper.Source sourceFrom22 = map.from((PropertyMapper) Boolean.valueOf(properties.isSkipDefaultCallbacks()));
            configuration.getClass();
            sourceFrom22.m47to((v1) -> {
                r1.skipDefaultCallbacks(v1);
            });
            PropertyMapper.Source sourceFrom23 = map.from((PropertyMapper) Boolean.valueOf(properties.isSkipDefaultResolvers()));
            configuration.getClass();
            sourceFrom23.m47to((v1) -> {
                r1.skipDefaultResolvers(v1);
            });
            configureValidateMigrationNaming(configuration, properties.isValidateMigrationNaming());
            PropertyMapper.Source sourceFrom24 = map.from((PropertyMapper) Boolean.valueOf(properties.isValidateOnMigrate()));
            configuration.getClass();
            sourceFrom24.m47to((v1) -> {
                r1.validateOnMigrate(v1);
            });
            PropertyMapper.Source sourceM46as3 = map.from((PropertyMapper) properties.getInitSqls()).whenNot((v0) -> {
                return CollectionUtils.isEmpty(v0);
            }).m46as(initSqls -> {
                return StringUtils.collectionToDelimitedString(initSqls, "\n");
            });
            configuration.getClass();
            sourceM46as3.m47to(configuration::initSql);
            map.from((PropertyMapper) properties.getScriptPlaceholderPrefix()).m47to(prefix -> {
                configuration.scriptPlaceholderPrefix(prefix);
            });
            map.from((PropertyMapper) properties.getScriptPlaceholderSuffix()).m47to(suffix -> {
                configuration.scriptPlaceholderSuffix(suffix);
            });
            PropertyMapper.Source sourceFrom25 = map.from((PropertyMapper) properties.getBatch());
            configuration.getClass();
            sourceFrom25.m47to((v1) -> {
                r1.batch(v1);
            });
            PropertyMapper.Source sourceFrom26 = map.from((PropertyMapper) properties.getDryRunOutput());
            configuration.getClass();
            sourceFrom26.m47to(configuration::dryRunOutput);
            PropertyMapper.Source sourceFrom27 = map.from((PropertyMapper) properties.getErrorOverrides());
            configuration.getClass();
            sourceFrom27.m47to(configuration::errorOverrides);
            PropertyMapper.Source sourceFrom28 = map.from((PropertyMapper) properties.getLicenseKey());
            configuration.getClass();
            sourceFrom28.m47to(configuration::licenseKey);
            PropertyMapper.Source sourceFrom29 = map.from((PropertyMapper) properties.getOracleSqlplus());
            configuration.getClass();
            sourceFrom29.m47to((v1) -> {
                r1.oracleSqlplus(v1);
            });
            map.from((PropertyMapper) properties.getOracleSqlplusWarn()).m47to(oracleSqlplusWarn -> {
                configuration.oracleSqlplusWarn(oracleSqlplusWarn.booleanValue());
            });
            PropertyMapper.Source sourceFrom30 = map.from((PropertyMapper) properties.getStream());
            configuration.getClass();
            sourceFrom30.m47to((v1) -> {
                r1.stream(v1);
            });
            PropertyMapper.Source sourceFrom31 = map.from((PropertyMapper) properties.getUndoSqlMigrationPrefix());
            configuration.getClass();
            sourceFrom31.m47to(configuration::undoSqlMigrationPrefix);
            map.from((PropertyMapper) properties.getCherryPick()).m47to(cherryPick -> {
                configuration.cherryPick(cherryPick);
            });
            map.from((PropertyMapper) properties.getJdbcProperties()).whenNot((v0) -> {
                return v0.isEmpty();
            }).m47to(jdbcProperties -> {
                configuration.jdbcProperties(jdbcProperties);
            });
            map.from((PropertyMapper) properties.getKerberosConfigFile()).m47to(configFile -> {
                configuration.kerberosConfigFile(configFile);
            });
            map.from((PropertyMapper) properties.getOracleKerberosCacheFile()).m47to(cacheFile -> {
                configuration.oracleKerberosCacheFile(cacheFile);
            });
            map.from((PropertyMapper) properties.getOutputQueryResults()).m47to(outputQueryResults -> {
                configuration.outputQueryResults(outputQueryResults.booleanValue());
            });
            map.from((PropertyMapper) properties.getSqlServerKerberosLoginFile()).m47to(sqlServerKerberosLoginFile -> {
                configuration.sqlServerKerberosLoginFile(sqlServerKerberosLoginFile);
            });
            map.from((PropertyMapper) properties.getSkipExecutingMigrations()).m47to(skipExecutingMigrations -> {
                configuration.skipExecutingMigrations(skipExecutingMigrations.booleanValue());
            });
            map.from((PropertyMapper) properties.getIgnoreMigrationPatterns()).whenNot((v0) -> {
                return v0.isEmpty();
            }).m47to(ignoreMigrationPatterns -> {
                configuration.ignoreMigrationPatterns((String[]) ignoreMigrationPatterns.toArray(new String[0]));
            });
            map.from((PropertyMapper) properties.getDetectEncoding()).m47to(detectEncoding -> {
                configuration.detectEncoding(detectEncoding.booleanValue());
            });
            map.from((PropertyMapper) properties.getBaselineMigrationPrefix()).m47to(baselineMigrationPrefix -> {
                configuration.baselineMigrationPrefix(baselineMigrationPrefix);
            });
        }

        private void configureIgnoredMigrations(FluentConfiguration configuration, FlywayProperties properties, PropertyMapper map) {
            PropertyMapper.Source sourceFrom = map.from((PropertyMapper) Boolean.valueOf(properties.isIgnoreMissingMigrations()));
            configuration.getClass();
            sourceFrom.m47to((v1) -> {
                r1.ignoreMissingMigrations(v1);
            });
            PropertyMapper.Source sourceFrom2 = map.from((PropertyMapper) Boolean.valueOf(properties.isIgnoreIgnoredMigrations()));
            configuration.getClass();
            sourceFrom2.m47to((v1) -> {
                r1.ignoreIgnoredMigrations(v1);
            });
            PropertyMapper.Source sourceFrom3 = map.from((PropertyMapper) Boolean.valueOf(properties.isIgnorePendingMigrations()));
            configuration.getClass();
            sourceFrom3.m47to((v1) -> {
                r1.ignorePendingMigrations(v1);
            });
            PropertyMapper.Source sourceFrom4 = map.from((PropertyMapper) Boolean.valueOf(properties.isIgnoreFutureMigrations()));
            configuration.getClass();
            sourceFrom4.m47to((v1) -> {
                r1.ignoreFutureMigrations(v1);
            });
        }

        private void configureFailOnMissingLocations(FluentConfiguration configuration, boolean failOnMissingLocations) {
            try {
                configuration.failOnMissingLocations(failOnMissingLocations);
            } catch (NoSuchMethodError e) {
            }
        }

        private void configureCreateSchemas(FluentConfiguration configuration, boolean createSchemas) {
            try {
                configuration.createSchemas(createSchemas);
            } catch (NoSuchMethodError e) {
            }
        }

        private void configureValidateMigrationNaming(FluentConfiguration configuration, boolean validateMigrationNaming) {
            try {
                configuration.validateMigrationNaming(validateMigrationNaming);
            } catch (NoSuchMethodError e) {
            }
        }

        private void configureCallbacks(FluentConfiguration configuration, List<Callback> callbacks) {
            if (!callbacks.isEmpty()) {
                configuration.callbacks((Callback[]) callbacks.toArray(new Callback[0]));
            }
        }

        private void configureFlywayCallbacks(FluentConfiguration flyway, List<Callback> callbacks) {
            if (!callbacks.isEmpty()) {
                flyway.callbacks((Callback[]) callbacks.toArray(new Callback[0]));
            }
        }

        private void configureJavaMigrations(FluentConfiguration flyway, List<JavaMigration> migrations) {
            if (!migrations.isEmpty()) {
                try {
                    flyway.javaMigrations((JavaMigration[]) migrations.toArray(new JavaMigration[0]));
                } catch (NoSuchMethodError e) {
                }
            }
        }

        private boolean hasAtLeastOneLocation(ResourceLoader resourceLoader, Collection<String> locations) {
            for (String location : locations) {
                if (resourceLoader.getResource(normalizePrefix(location)).exists()) {
                    return true;
                }
            }
            return false;
        }

        private String normalizePrefix(String location) {
            return location.replace("filesystem:", "file:");
        }

        @ConditionalOnMissingBean
        @Bean
        public FlywayMigrationInitializer flywayInitializer(Flyway flyway, ObjectProvider<FlywayMigrationStrategy> migrationStrategy) {
            return new FlywayMigrationInitializer(flyway, migrationStrategy.getIfAvailable());
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/flyway/FlywayAutoConfiguration$LocationResolver.class */
    private static class LocationResolver {
        private static final String VENDOR_PLACEHOLDER = "{vendor}";
        private final DataSource dataSource;

        LocationResolver(DataSource dataSource) {
            this.dataSource = dataSource;
        }

        List<String> resolveLocations(List<String> locations) {
            if (usesVendorLocation(locations)) {
                DatabaseDriver databaseDriver = getDatabaseDriver();
                return replaceVendorLocations(locations, databaseDriver);
            }
            return locations;
        }

        private List<String> replaceVendorLocations(List<String> locations, DatabaseDriver databaseDriver) {
            if (databaseDriver == DatabaseDriver.UNKNOWN) {
                return locations;
            }
            String vendor = databaseDriver.getId();
            return (List) locations.stream().map(location -> {
                return location.replace(VENDOR_PLACEHOLDER, vendor);
            }).collect(Collectors.toList());
        }

        private DatabaseDriver getDatabaseDriver() {
            try {
                String url = (String) JdbcUtils.extractDatabaseMetaData(this.dataSource, (v0) -> {
                    return v0.getURL();
                });
                return DatabaseDriver.fromJdbcUrl(url);
            } catch (MetaDataAccessException ex) {
                throw new IllegalStateException((Throwable) ex);
            }
        }

        private boolean usesVendorLocation(Collection<String> locations) {
            for (String location : locations) {
                if (location.contains(VENDOR_PLACEHOLDER)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/flyway/FlywayAutoConfiguration$StringOrNumberToMigrationVersionConverter.class */
    static class StringOrNumberToMigrationVersionConverter implements GenericConverter {
        private static final Set<GenericConverter.ConvertiblePair> CONVERTIBLE_TYPES;

        StringOrNumberToMigrationVersionConverter() {
        }

        static {
            Set<GenericConverter.ConvertiblePair> types = new HashSet<>(2);
            types.add(new GenericConverter.ConvertiblePair(String.class, MigrationVersion.class));
            types.add(new GenericConverter.ConvertiblePair(Number.class, MigrationVersion.class));
            CONVERTIBLE_TYPES = Collections.unmodifiableSet(types);
        }

        @Override // org.springframework.core.convert.converter.GenericConverter
        public Set<GenericConverter.ConvertiblePair> getConvertibleTypes() {
            return CONVERTIBLE_TYPES;
        }

        @Override // org.springframework.core.convert.converter.GenericConverter
        public Object convert(Object source, TypeDescriptor sourceType, TypeDescriptor targetType) {
            String value = ObjectUtils.nullSafeToString(source);
            return MigrationVersion.fromVersion(value);
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/flyway/FlywayAutoConfiguration$FlywayDataSourceCondition.class */
    static final class FlywayDataSourceCondition extends AnyNestedCondition {
        FlywayDataSourceCondition() {
            super(ConfigurationCondition.ConfigurationPhase.REGISTER_BEAN);
        }

        @ConditionalOnBean({DataSource.class})
        /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/flyway/FlywayAutoConfiguration$FlywayDataSourceCondition$DataSourceBeanCondition.class */
        private static final class DataSourceBeanCondition {
            private DataSourceBeanCondition() {
            }
        }

        @ConditionalOnProperty(prefix = "spring.flyway", name = {"url"})
        /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/flyway/FlywayAutoConfiguration$FlywayDataSourceCondition$FlywayUrlCondition.class */
        private static final class FlywayUrlCondition {
            private FlywayUrlCondition() {
            }
        }
    }
}
