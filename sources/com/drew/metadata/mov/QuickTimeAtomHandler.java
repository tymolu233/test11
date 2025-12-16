package com.drew.metadata.mov;

import com.drew.imaging.quicktime.QuickTimeHandler;
import com.drew.lang.SequentialByteArrayReader;
import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.Metadata;
import com.drew.metadata.mov.atoms.Atom;
import com.drew.metadata.mov.atoms.FileTypeCompatibilityAtom;
import com.drew.metadata.mov.atoms.HandlerReferenceAtom;
import com.drew.metadata.mov.atoms.MediaHeaderAtom;
import com.drew.metadata.mov.atoms.MovieHeaderAtom;
import com.drew.metadata.mov.atoms.TrackHeaderAtom;
import com.drew.metadata.mov.atoms.canon.CanonThumbnailAtom;
import com.drew.metadata.xmp.XmpReader;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/QuickTimeAtomHandler.class */
public class QuickTimeAtomHandler extends QuickTimeHandler<QuickTimeDirectory> {
    private QuickTimeHandlerFactory handlerFactory;

    public QuickTimeAtomHandler(Metadata metadata) {
        super(metadata);
        this.handlerFactory = new QuickTimeHandlerFactory(this);
    }

    @Override // com.drew.imaging.quicktime.QuickTimeHandler
    @NotNull
    protected QuickTimeDirectory createDirectory() {
        return new QuickTimeDirectory();
    }

    @Override // com.drew.imaging.quicktime.QuickTimeHandler
    public boolean shouldAcceptAtom(@NotNull Atom atom) {
        return atom.type.equals("ftyp") || atom.type.equals("mvhd") || atom.type.equals("hdlr") || atom.type.equals("mdhd") || atom.type.equals(QuickTimeAtomTypes.ATOM_CANON_THUMBNAIL) || atom.type.equals(QuickTimeAtomTypes.ATOM_ADOBE_XMP) || atom.type.equals("tkhd");
    }

    @Override // com.drew.imaging.quicktime.QuickTimeHandler
    public boolean shouldAcceptContainer(@NotNull Atom atom) {
        return atom.type.equals("trak") || atom.type.equals("udta") || atom.type.equals("meta") || atom.type.equals("moov") || atom.type.equals("mdia");
    }

    @Override // com.drew.imaging.quicktime.QuickTimeHandler
    public QuickTimeHandler<?> processAtom(@NotNull Atom atom, @Nullable byte[] payload, QuickTimeContext context) throws IOException {
        if (payload != null) {
            SequentialReader reader = new SequentialByteArrayReader(payload);
            if (atom.type.equals("mvhd")) {
                MovieHeaderAtom movieHeaderAtom = new MovieHeaderAtom(reader, atom);
                movieHeaderAtom.addMetadata(this.directory);
            } else if (atom.type.equals("ftyp")) {
                FileTypeCompatibilityAtom fileTypeCompatibilityAtom = new FileTypeCompatibilityAtom(reader, atom);
                fileTypeCompatibilityAtom.addMetadata(this.directory);
            } else {
                if (atom.type.equals("hdlr")) {
                    HandlerReferenceAtom handlerReferenceAtom = new HandlerReferenceAtom(reader, atom);
                    return this.handlerFactory.getHandler(handlerReferenceAtom.getComponentType(), this.metadata, context);
                }
                if (atom.type.equals("mdhd")) {
                    new MediaHeaderAtom(reader, atom, context);
                } else if (atom.type.equals(QuickTimeAtomTypes.ATOM_CANON_THUMBNAIL)) {
                    CanonThumbnailAtom canonThumbnailAtom = new CanonThumbnailAtom(reader);
                    canonThumbnailAtom.addMetadata(this.directory);
                } else if (atom.type.equals(QuickTimeAtomTypes.ATOM_ADOBE_XMP)) {
                    new XmpReader().extract(payload, this.metadata, this.directory);
                } else if (atom.type.equals("tkhd")) {
                    TrackHeaderAtom trackHeaderAtom = new TrackHeaderAtom(reader, atom);
                    trackHeaderAtom.addMetadata(this.directory);
                }
            }
        } else if (atom.type.equals("cmov")) {
            this.directory.addError("Compressed QuickTime movies not supported");
        }
        return this;
    }
}
