package com.drew.metadata.mov;

import com.drew.imaging.quicktime.QuickTimeHandler;
import com.drew.lang.SequentialByteArrayReader;
import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.Metadata;
import com.drew.metadata.mov.atoms.Atom;
import com.drew.metadata.mov.metadata.QuickTimeMetadataDirectory;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/QuickTimeMetadataHandler.class */
public abstract class QuickTimeMetadataHandler extends QuickTimeHandler<QuickTimeDirectory> {
    protected abstract void processKeys(@NotNull SequentialByteArrayReader sequentialByteArrayReader) throws IOException;

    protected abstract void processData(@NotNull byte[] bArr, @NotNull SequentialByteArrayReader sequentialByteArrayReader) throws IOException;

    public QuickTimeMetadataHandler(Metadata metadata) {
        super(metadata);
    }

    @Override // com.drew.imaging.quicktime.QuickTimeHandler
    @NotNull
    protected QuickTimeDirectory createDirectory() {
        return new QuickTimeMetadataDirectory();
    }

    @Override // com.drew.imaging.quicktime.QuickTimeHandler
    protected boolean shouldAcceptAtom(@NotNull Atom atom) {
        return atom.type.equals("hdlr") || atom.type.equals(QuickTimeAtomTypes.ATOM_KEYS) || atom.type.equals("data");
    }

    @Override // com.drew.imaging.quicktime.QuickTimeHandler
    protected boolean shouldAcceptContainer(@NotNull Atom atom) {
        return atom.type.equals("ilst");
    }

    @Override // com.drew.imaging.quicktime.QuickTimeHandler
    protected QuickTimeHandler<?> processAtom(@NotNull Atom atom, @Nullable byte[] payload, QuickTimeContext context) throws IOException {
        if (payload != null) {
            SequentialByteArrayReader reader = new SequentialByteArrayReader(payload);
            if (atom.type.equals(QuickTimeAtomTypes.ATOM_KEYS)) {
                processKeys(reader);
            } else if (atom.type.equals("data")) {
                processData(payload, reader);
            }
        }
        return this;
    }
}
