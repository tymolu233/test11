package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/interactive/annotation/handlers/PDAppearanceHandler.class */
public interface PDAppearanceHandler {
    void generateAppearanceStreams();

    void generateNormalAppearance();

    void generateRolloverAppearance();

    void generateDownAppearance();
}
