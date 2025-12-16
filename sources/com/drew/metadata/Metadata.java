package com.drew.metadata;

import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/Metadata.class */
public final class Metadata {

    @NotNull
    private final List<Directory> _directories = new ArrayList();

    @NotNull
    public Iterable<Directory> getDirectories() {
        return this._directories;
    }

    @NotNull
    public <T extends Directory> Collection<T> getDirectoriesOfType(Class<T> type) {
        ArrayList arrayList = new ArrayList();
        for (Directory dir : this._directories) {
            if (type.isAssignableFrom(dir.getClass())) {
                arrayList.add(dir);
            }
        }
        return arrayList;
    }

    public int getDirectoryCount() {
        return this._directories.size();
    }

    public <T extends Directory> void addDirectory(@NotNull T directory) {
        if (directory == null) {
            throw new IllegalArgumentException("Directory may not be null.");
        }
        this._directories.add(directory);
    }

    @Nullable
    public <T extends Directory> T getFirstDirectoryOfType(@NotNull Class<T> type) {
        Iterator<Directory> it = this._directories.iterator();
        while (it.hasNext()) {
            T t = (T) it.next();
            if (type.isAssignableFrom(t.getClass())) {
                return t;
            }
        }
        return null;
    }

    public boolean containsDirectoryOfType(Class<? extends Directory> type) {
        for (Directory dir : this._directories) {
            if (type.isAssignableFrom(dir.getClass())) {
                return true;
            }
        }
        return false;
    }

    public boolean hasErrors() {
        for (Directory directory : getDirectories()) {
            if (directory.hasErrors()) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        String str;
        int count = getDirectoryCount();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(count);
        if (count == 1) {
            str = "directory";
        } else {
            str = "directories";
        }
        objArr[1] = str;
        return String.format("Metadata (%d %s)", objArr);
    }
}
