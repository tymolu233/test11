package org.springframework.boot.web.reactive.context;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import org.springframework.core.p008io.AbstractResource;
import org.springframework.core.p008io.Resource;
import org.springframework.util.StringUtils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-2.6.13.jar:org/springframework/boot/web/reactive/context/FilteredReactiveWebContextResource.class */
class FilteredReactiveWebContextResource extends AbstractResource {
    private final String path;

    FilteredReactiveWebContextResource(String path) {
        this.path = path;
    }

    @Override // org.springframework.core.p008io.AbstractResource, org.springframework.core.p008io.Resource
    public boolean exists() {
        return false;
    }

    @Override // org.springframework.core.p008io.AbstractResource, org.springframework.core.p008io.Resource
    public Resource createRelative(String relativePath) throws IOException {
        String pathToUse = StringUtils.applyRelativePath(this.path, relativePath);
        return new FilteredReactiveWebContextResource(pathToUse);
    }

    @Override // org.springframework.core.p008io.Resource
    public String getDescription() {
        return "ReactiveWebContext resource [" + this.path + "]";
    }

    @Override // org.springframework.core.p008io.InputStreamSource
    public InputStream getInputStream() throws IOException {
        throw new FileNotFoundException(getDescription() + " cannot be opened because it does not exist");
    }
}
