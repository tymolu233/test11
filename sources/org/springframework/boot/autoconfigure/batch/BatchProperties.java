package org.springframework.boot.autoconfigure.batch;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.DeprecatedConfigurationProperty;
import org.springframework.boot.sql.init.DatabaseInitializationMode;

@ConfigurationProperties(prefix = "spring.batch")
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/batch/BatchProperties.class */
public class BatchProperties {
    private final Job job = new Job();
    private final Jdbc jdbc = new Jdbc();

    @DeprecatedConfigurationProperty(replacement = "spring.batch.jdbc.schema")
    @Deprecated
    public String getSchema() {
        return this.jdbc.getSchema();
    }

    @Deprecated
    public void setSchema(String schema) {
        this.jdbc.setSchema(schema);
    }

    @DeprecatedConfigurationProperty(replacement = "spring.batch.jdbc.table-prefix")
    @Deprecated
    public String getTablePrefix() {
        return this.jdbc.getTablePrefix();
    }

    @Deprecated
    public void setTablePrefix(String tablePrefix) {
        this.jdbc.setTablePrefix(tablePrefix);
    }

    @DeprecatedConfigurationProperty(replacement = "spring.batch.jdbc.initialize-schema")
    @Deprecated
    public DatabaseInitializationMode getInitializeSchema() {
        return this.jdbc.getInitializeSchema();
    }

    @Deprecated
    public void setInitializeSchema(DatabaseInitializationMode initializeSchema) {
        this.jdbc.setInitializeSchema(initializeSchema);
    }

    public Job getJob() {
        return this.job;
    }

    public Jdbc getJdbc() {
        return this.jdbc;
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/batch/BatchProperties$Job.class */
    public static class Job {
        private String names = "";

        public String getNames() {
            return this.names;
        }

        public void setNames(String names) {
            this.names = names;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/batch/BatchProperties$Jdbc.class */
    public static class Jdbc {
        private static final String DEFAULT_SCHEMA_LOCATION = "classpath:org/springframework/batch/core/schema-@@platform@@.sql";
        private String platform;
        private String tablePrefix;
        private String schema = DEFAULT_SCHEMA_LOCATION;
        private DatabaseInitializationMode initializeSchema = DatabaseInitializationMode.EMBEDDED;

        public String getSchema() {
            return this.schema;
        }

        public void setSchema(String schema) {
            this.schema = schema;
        }

        public String getPlatform() {
            return this.platform;
        }

        public void setPlatform(String platform) {
            this.platform = platform;
        }

        public String getTablePrefix() {
            return this.tablePrefix;
        }

        public void setTablePrefix(String tablePrefix) {
            this.tablePrefix = tablePrefix;
        }

        public DatabaseInitializationMode getInitializeSchema() {
            return this.initializeSchema;
        }

        public void setInitializeSchema(DatabaseInitializationMode initializeSchema) {
            this.initializeSchema = initializeSchema;
        }
    }
}
