package com.drew.metadata.exif.makernotes;

import com.drew.lang.Rational;
import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.TagDescriptor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/exif/makernotes/AppleMakernoteDescriptor.class */
public class AppleMakernoteDescriptor extends TagDescriptor<AppleMakernoteDirectory> {
    public AppleMakernoteDescriptor(@NotNull AppleMakernoteDirectory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    @Nullable
    public String getDescription(int tagType) {
        switch (tagType) {
            case 8:
                return getAccelerationVectorDescription();
            case 10:
                return getHdrImageTypeDescription();
            default:
                return super.getDescription(tagType);
        }
    }

    @Nullable
    public String getHdrImageTypeDescription() {
        return getIndexedDescription(10, 3, "HDR Image", "Original Image");
    }

    @Nullable
    public String getAccelerationVectorDescription() {
        Rational[] values = ((AppleMakernoteDirectory) this._directory).getRationalArray(8);
        if (values == null || values.length != 3) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[2];
        objArr[0] = Double.valueOf(values[0].getAbsolute().doubleValue());
        objArr[1] = values[0].isPositive() ? "left" : "right";
        StringBuilder sbAppend = sb.append(String.format("%.2fg %s, ", objArr));
        Object[] objArr2 = new Object[2];
        objArr2[0] = Double.valueOf(values[1].getAbsolute().doubleValue());
        objArr2[1] = values[1].isPositive() ? "down" : "up";
        StringBuilder sbAppend2 = sbAppend.append(String.format("%.2fg %s, ", objArr2));
        Object[] objArr3 = new Object[2];
        objArr3[0] = Double.valueOf(values[2].getAbsolute().doubleValue());
        objArr3[1] = values[2].isPositive() ? "forward" : "backward";
        return sbAppend2.append(String.format("%.2fg %s", objArr3)).toString();
    }
}
