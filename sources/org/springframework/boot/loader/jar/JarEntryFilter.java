package org.springframework.boot.loader.jar;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:org/springframework/boot/loader/jar/JarEntryFilter.class */
interface JarEntryFilter {
    AsciiBytes apply(AsciiBytes name);
}
