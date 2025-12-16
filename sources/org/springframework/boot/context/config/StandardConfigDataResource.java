package org.springframework.boot.context.config;

import java.io.IOException;
import org.springframework.core.p008io.FileSystemResource;
import org.springframework.core.p008io.FileUrlResource;
import org.springframework.core.p008io.Resource;
import org.springframework.util.Assert;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/context/config/StandardConfigDataResource.class */
public class StandardConfigDataResource extends ConfigDataResource {
    private final StandardConfigDataReference reference;
    private final Resource resource;
    private final boolean emptyDirectory;

    StandardConfigDataResource(StandardConfigDataReference reference, Resource resource) {
        this(reference, resource, false);
    }

    StandardConfigDataResource(StandardConfigDataReference reference, Resource resource, boolean emptyDirectory) {
        Assert.notNull(reference, "Reference must not be null");
        Assert.notNull(resource, "Resource must not be null");
        this.reference = reference;
        this.resource = resource;
        this.emptyDirectory = emptyDirectory;
    }

    StandardConfigDataReference getReference() {
        return this.reference;
    }

    public Resource getResource() {
        return this.resource;
    }

    public String getProfile() {
        return this.reference.getProfile();
    }

    boolean isEmptyDirectory() {
        return this.emptyDirectory;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        StandardConfigDataResource other = (StandardConfigDataResource) obj;
        return this.resource.equals(other.resource) && this.emptyDirectory == other.emptyDirectory;
    }

    public int hashCode() {
        return this.resource.hashCode();
    }

    public String toString() {
        if ((this.resource instanceof FileSystemResource) || (this.resource instanceof FileUrlResource)) {
            try {
                return "file [" + this.resource.getFile().toString() + "]";
            } catch (IOException e) {
            }
        }
        return this.resource.toString();
    }
}
