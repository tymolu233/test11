package org.springframework.boot.loader.jar;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:org/springframework/boot/loader/jar/FileHeader.class */
interface FileHeader {
    boolean hasName(CharSequence name, char suffix);

    long getLocalHeaderOffset();

    long getCompressedSize();

    long getSize();

    int getMethod();
}
