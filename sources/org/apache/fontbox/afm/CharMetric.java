package org.apache.fontbox.afm;

import java.util.ArrayList;
import java.util.List;
import org.apache.fontbox.util.BoundingBox;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/fontbox-2.0.30.jar:org/apache/fontbox/afm/CharMetric.class */
public class CharMetric {
    private int characterCode;

    /* renamed from: wx */
    private float f259wx;
    private float w0x;
    private float w1x;

    /* renamed from: wy */
    private float f260wy;
    private float w0y;
    private float w1y;

    /* renamed from: w */
    private float[] f261w;

    /* renamed from: w0 */
    private float[] f262w0;

    /* renamed from: w1 */
    private float[] f263w1;

    /* renamed from: vv */
    private float[] f264vv;
    private String name;
    private BoundingBox boundingBox;
    private List<Ligature> ligatures = new ArrayList();

    public BoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    public void setBoundingBox(BoundingBox bBox) {
        this.boundingBox = bBox;
    }

    public int getCharacterCode() {
        return this.characterCode;
    }

    public void setCharacterCode(int cCode) {
        this.characterCode = cCode;
    }

    public void addLigature(Ligature ligature) {
        this.ligatures.add(ligature);
    }

    public List<Ligature> getLigatures() {
        return this.ligatures;
    }

    public void setLigatures(List<Ligature> lig) {
        this.ligatures = lig;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String n) {
        this.name = n;
    }

    public float[] getVv() {
        return this.f264vv;
    }

    public void setVv(float[] vvValue) {
        this.f264vv = vvValue;
    }

    public float[] getW() {
        return this.f261w;
    }

    public void setW(float[] wValue) {
        this.f261w = wValue;
    }

    public float[] getW0() {
        return this.f262w0;
    }

    public void setW0(float[] w0Value) {
        this.f262w0 = w0Value;
    }

    public float getW0x() {
        return this.w0x;
    }

    public void setW0x(float w0xValue) {
        this.w0x = w0xValue;
    }

    public float getW0y() {
        return this.w0y;
    }

    public void setW0y(float w0yValue) {
        this.w0y = w0yValue;
    }

    public float[] getW1() {
        return this.f263w1;
    }

    public void setW1(float[] w1Value) {
        this.f263w1 = w1Value;
    }

    public float getW1x() {
        return this.w1x;
    }

    public void setW1x(float w1xValue) {
        this.w1x = w1xValue;
    }

    public float getW1y() {
        return this.w1y;
    }

    public void setW1y(float w1yValue) {
        this.w1y = w1yValue;
    }

    public float getWx() {
        return this.f259wx;
    }

    public void setWx(float wxValue) {
        this.f259wx = wxValue;
    }

    public float getWy() {
        return this.f260wy;
    }

    public void setWy(float wyValue) {
        this.f260wy = wyValue;
    }
}
