package org.springframework.boot.autoconfigure.flyway;

import java.util.ArrayList;
import java.util.List;

@Deprecated
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/flyway/FlywayMigrationScriptMissingException.class */
public class FlywayMigrationScriptMissingException extends RuntimeException {
    private final List<String> locations;

    FlywayMigrationScriptMissingException(List<String> locations) {
        super(locations.isEmpty() ? "Migration script locations not configured" : "Cannot find migration scripts in: " + locations + " (please add migration scripts or check your Flyway configuration)");
        this.locations = new ArrayList(locations);
    }

    public List<String> getLocations() {
        return this.locations;
    }
}
