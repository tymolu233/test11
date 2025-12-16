package org.springframework.boot.autoconfigure.jdbc;

import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import javax.sql.DataSource;
import org.apache.shiro.config.Ini;
import org.springframework.beans.factory.BeanClassLoaderAware;
import org.springframework.beans.factory.BeanCreationException;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.DeprecatedConfigurationProperty;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.jdbc.DataSourceInitializationMode;
import org.springframework.boot.jdbc.DatabaseDriver;
import org.springframework.boot.jdbc.EmbeddedDatabaseConnection;
import org.springframework.util.Assert;
import org.springframework.util.ClassUtils;
import org.springframework.util.StringUtils;

@ConfigurationProperties(prefix = "spring.datasource")
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/jdbc/DataSourceProperties.class */
public class DataSourceProperties implements BeanClassLoaderAware, InitializingBean {
    private ClassLoader classLoader;
    private String name;
    private Class<? extends DataSource> type;
    private String driverClassName;
    private String url;
    private String username;
    private String password;
    private String jndiName;
    private List<String> schema;

    @Deprecated
    private String schemaUsername;

    @Deprecated
    private String schemaPassword;

    @Deprecated
    private List<String> data;

    @Deprecated
    private String dataUsername;

    @Deprecated
    private String dataPassword;

    @Deprecated
    private Charset sqlScriptEncoding;
    private EmbeddedDatabaseConnection embeddedDatabaseConnection;
    private String uniqueName;
    private boolean generateUniqueName = true;

    @Deprecated
    private DataSourceInitializationMode initializationMode = DataSourceInitializationMode.EMBEDDED;

    @Deprecated
    private String platform = "all";

    @Deprecated
    private boolean continueOnError = false;

    @Deprecated
    private String separator = Ini.COMMENT_SEMICOLON;

    /* renamed from: xa */
    private C0495Xa f666xa = new C0495Xa();

    @Override // org.springframework.beans.factory.BeanClassLoaderAware
    public void setBeanClassLoader(ClassLoader classLoader) {
        this.classLoader = classLoader;
    }

    @Override // org.springframework.beans.factory.InitializingBean
    public void afterPropertiesSet() throws Exception {
        if (this.embeddedDatabaseConnection == null) {
            this.embeddedDatabaseConnection = EmbeddedDatabaseConnection.get(this.classLoader);
        }
    }

    public DataSourceBuilder<?> initializeDataSourceBuilder() {
        return DataSourceBuilder.create(getClassLoader()).type(getType()).driverClassName(determineDriverClassName()).url(determineUrl()).username(determineUsername()).password(determinePassword());
    }

    public boolean isGenerateUniqueName() {
        return this.generateUniqueName;
    }

    public void setGenerateUniqueName(boolean generateUniqueName) {
        this.generateUniqueName = generateUniqueName;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Class<? extends DataSource> getType() {
        return this.type;
    }

    public void setType(Class<? extends DataSource> type) {
        this.type = type;
    }

    public String getDriverClassName() {
        return this.driverClassName;
    }

    public void setDriverClassName(String driverClassName) {
        this.driverClassName = driverClassName;
    }

    public String determineDriverClassName() {
        if (StringUtils.hasText(this.driverClassName)) {
            Assert.state(driverClassIsLoadable(), (Supplier<String>) () -> {
                return "Cannot load driver class: " + this.driverClassName;
            });
            return this.driverClassName;
        }
        String driverClassName = null;
        if (StringUtils.hasText(this.url)) {
            driverClassName = DatabaseDriver.fromJdbcUrl(this.url).getDriverClassName();
        }
        if (!StringUtils.hasText(driverClassName)) {
            driverClassName = this.embeddedDatabaseConnection.getDriverClassName();
        }
        if (!StringUtils.hasText(driverClassName)) {
            throw new DataSourceBeanCreationException("Failed to determine a suitable driver class", this, this.embeddedDatabaseConnection);
        }
        return driverClassName;
    }

    private boolean driverClassIsLoadable() {
        try {
            ClassUtils.forName(this.driverClassName, null);
            return true;
        } catch (UnsupportedClassVersionError ex) {
            throw ex;
        } catch (Throwable th) {
            return false;
        }
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String determineUrl() {
        if (StringUtils.hasText(this.url)) {
            return this.url;
        }
        String databaseName = determineDatabaseName();
        String url = databaseName != null ? this.embeddedDatabaseConnection.getUrl(databaseName) : null;
        if (!StringUtils.hasText(url)) {
            throw new DataSourceBeanCreationException("Failed to determine suitable jdbc url", this, this.embeddedDatabaseConnection);
        }
        return url;
    }

    public String determineDatabaseName() {
        if (this.generateUniqueName) {
            if (this.uniqueName == null) {
                this.uniqueName = UUID.randomUUID().toString();
            }
            return this.uniqueName;
        }
        if (StringUtils.hasLength(this.name)) {
            return this.name;
        }
        if (this.embeddedDatabaseConnection != EmbeddedDatabaseConnection.NONE) {
            return "testdb";
        }
        return null;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String determineUsername() {
        if (StringUtils.hasText(this.username)) {
            return this.username;
        }
        if (EmbeddedDatabaseConnection.isEmbedded(determineDriverClassName(), determineUrl())) {
            return "sa";
        }
        return null;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String determinePassword() {
        if (StringUtils.hasText(this.password)) {
            return this.password;
        }
        if (EmbeddedDatabaseConnection.isEmbedded(determineDriverClassName(), determineUrl())) {
            return "";
        }
        return null;
    }

    public String getJndiName() {
        return this.jndiName;
    }

    public void setJndiName(String jndiName) {
        this.jndiName = jndiName;
    }

    @DeprecatedConfigurationProperty(replacement = "spring.sql.init.mode")
    @Deprecated
    public DataSourceInitializationMode getInitializationMode() {
        return this.initializationMode;
    }

    @Deprecated
    public void setInitializationMode(DataSourceInitializationMode initializationMode) {
        this.initializationMode = initializationMode;
    }

    @DeprecatedConfigurationProperty(replacement = "spring.sql.init.platform")
    @Deprecated
    public String getPlatform() {
        return this.platform;
    }

    @Deprecated
    public void setPlatform(String platform) {
        this.platform = platform;
    }

    @DeprecatedConfigurationProperty(replacement = "spring.sql.init.schema-locations")
    @Deprecated
    public List<String> getSchema() {
        return this.schema;
    }

    @Deprecated
    public void setSchema(List<String> schema) {
        this.schema = schema;
    }

    @DeprecatedConfigurationProperty(replacement = "spring.sql.init.username")
    @Deprecated
    public String getSchemaUsername() {
        return this.schemaUsername;
    }

    @Deprecated
    public void setSchemaUsername(String schemaUsername) {
        this.schemaUsername = schemaUsername;
    }

    @DeprecatedConfigurationProperty(replacement = "spring.sql.init.password")
    @Deprecated
    public String getSchemaPassword() {
        return this.schemaPassword;
    }

    @Deprecated
    public void setSchemaPassword(String schemaPassword) {
        this.schemaPassword = schemaPassword;
    }

    @DeprecatedConfigurationProperty(replacement = "spring.sql.init.data-locations")
    @Deprecated
    public List<String> getData() {
        return this.data;
    }

    @Deprecated
    public void setData(List<String> data) {
        this.data = data;
    }

    @DeprecatedConfigurationProperty(replacement = "spring.sql.init.username")
    @Deprecated
    public String getDataUsername() {
        return this.dataUsername;
    }

    @Deprecated
    public void setDataUsername(String dataUsername) {
        this.dataUsername = dataUsername;
    }

    @DeprecatedConfigurationProperty(replacement = "spring.sql.init.password")
    @Deprecated
    public String getDataPassword() {
        return this.dataPassword;
    }

    @Deprecated
    public void setDataPassword(String dataPassword) {
        this.dataPassword = dataPassword;
    }

    @DeprecatedConfigurationProperty(replacement = "spring.sql.init.continue-on-error")
    @Deprecated
    public boolean isContinueOnError() {
        return this.continueOnError;
    }

    @Deprecated
    public void setContinueOnError(boolean continueOnError) {
        this.continueOnError = continueOnError;
    }

    @DeprecatedConfigurationProperty(replacement = "spring.sql.init.separator")
    @Deprecated
    public String getSeparator() {
        return this.separator;
    }

    @Deprecated
    public void setSeparator(String separator) {
        this.separator = separator;
    }

    @DeprecatedConfigurationProperty(replacement = "spring.sql.init.encoding")
    @Deprecated
    public Charset getSqlScriptEncoding() {
        return this.sqlScriptEncoding;
    }

    @Deprecated
    public void setSqlScriptEncoding(Charset sqlScriptEncoding) {
        this.sqlScriptEncoding = sqlScriptEncoding;
    }

    public EmbeddedDatabaseConnection getEmbeddedDatabaseConnection() {
        return this.embeddedDatabaseConnection;
    }

    public void setEmbeddedDatabaseConnection(EmbeddedDatabaseConnection embeddedDatabaseConnection) {
        this.embeddedDatabaseConnection = embeddedDatabaseConnection;
    }

    public ClassLoader getClassLoader() {
        return this.classLoader;
    }

    public C0495Xa getXa() {
        return this.f666xa;
    }

    public void setXa(C0495Xa xa) {
        this.f666xa = xa;
    }

    /* renamed from: org.springframework.boot.autoconfigure.jdbc.DataSourceProperties$Xa */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/jdbc/DataSourceProperties$Xa.class */
    public static class C0495Xa {
        private String dataSourceClassName;
        private Map<String, String> properties = new LinkedHashMap();

        public String getDataSourceClassName() {
            return this.dataSourceClassName;
        }

        public void setDataSourceClassName(String dataSourceClassName) {
            this.dataSourceClassName = dataSourceClassName;
        }

        public Map<String, String> getProperties() {
            return this.properties;
        }

        public void setProperties(Map<String, String> properties) {
            this.properties = properties;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/jdbc/DataSourceProperties$DataSourceBeanCreationException.class */
    static class DataSourceBeanCreationException extends BeanCreationException {
        private final DataSourceProperties properties;
        private final EmbeddedDatabaseConnection connection;

        DataSourceBeanCreationException(String message, DataSourceProperties properties, EmbeddedDatabaseConnection connection) {
            super(message);
            this.properties = properties;
            this.connection = connection;
        }

        DataSourceProperties getProperties() {
            return this.properties;
        }

        EmbeddedDatabaseConnection getConnection() {
            return this.connection;
        }
    }
}
