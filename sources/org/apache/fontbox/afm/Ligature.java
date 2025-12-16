package org.apache.fontbox.afm;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/fontbox-2.0.30.jar:org/apache/fontbox/afm/Ligature.class */
public class Ligature {
    private String successor;
    private String ligature;

    public String getLigature() {
        return this.ligature;
    }

    public void setLigature(String lig) {
        this.ligature = lig;
    }

    public String getSuccessor() {
        return this.successor;
    }

    public void setSuccessor(String successorValue) {
        this.successor = successorValue;
    }
}
