package com.drew.metadata.file;

import com.drew.lang.annotations.NotNull;
import com.drew.metadata.Metadata;
import java.io.File;
import java.io.IOException;
import java.util.Date;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/file/FileSystemMetadataReader.class */
public class FileSystemMetadataReader {
    public void read(@NotNull File file, @NotNull Metadata metadata) throws IOException {
        if (!file.isFile()) {
            throw new IOException("File object must reference a file");
        }
        if (!file.exists()) {
            throw new IOException("File does not exist");
        }
        if (!file.canRead()) {
            throw new IOException("File is not readable");
        }
        FileSystemDirectory directory = (FileSystemDirectory) metadata.getFirstDirectoryOfType(FileSystemDirectory.class);
        if (directory == null) {
            directory = new FileSystemDirectory();
            metadata.addDirectory(directory);
        }
        directory.setString(1, file.getName());
        directory.setLong(2, file.length());
        directory.setDate(3, new Date(file.lastModified()));
    }
}
