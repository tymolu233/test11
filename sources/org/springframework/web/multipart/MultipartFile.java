package org.springframework.web.multipart;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import org.springframework.core.p008io.InputStreamSource;
import org.springframework.core.p008io.Resource;
import org.springframework.lang.Nullable;
import org.springframework.util.FileCopyUtils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-web-5.3.23.jar:org/springframework/web/multipart/MultipartFile.class */
public interface MultipartFile extends InputStreamSource {
    String getName();

    @Nullable
    String getOriginalFilename();

    @Nullable
    String getContentType();

    boolean isEmpty();

    long getSize();

    byte[] getBytes() throws IOException;

    @Override // org.springframework.core.p008io.InputStreamSource
    InputStream getInputStream() throws IOException;

    void transferTo(File dest) throws IllegalStateException, IOException;

    default Resource getResource() {
        return new MultipartFileResource(this);
    }

    default void transferTo(Path dest) throws IllegalStateException, IOException {
        FileCopyUtils.copy(getInputStream(), Files.newOutputStream(dest, new OpenOption[0]));
    }
}
