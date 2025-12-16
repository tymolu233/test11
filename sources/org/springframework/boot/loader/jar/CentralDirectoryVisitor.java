package org.springframework.boot.loader.jar;

import org.springframework.boot.loader.data.RandomAccessData;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:org/springframework/boot/loader/jar/CentralDirectoryVisitor.class */
interface CentralDirectoryVisitor {
    void visitStart(CentralDirectoryEndRecord endRecord, RandomAccessData centralDirectoryData);

    void visitFileHeader(CentralDirectoryFileHeader fileHeader, long dataOffset);

    void visitEnd();
}
