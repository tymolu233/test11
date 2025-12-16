package com.drew.imaging;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/imaging/TypeChecker.class */
public interface TypeChecker {
    int getByteCount();

    FileType checkType(byte[] bArr);
}
