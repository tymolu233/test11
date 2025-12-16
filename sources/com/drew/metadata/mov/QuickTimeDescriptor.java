package com.drew.metadata.mov;

import com.drew.lang.Rational;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.TagDescriptor;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/QuickTimeDescriptor.class */
public class QuickTimeDescriptor extends TagDescriptor<QuickTimeDirectory> {
    public QuickTimeDescriptor(@NotNull QuickTimeDirectory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    public String getDescription(int tagType) {
        switch (tagType) {
            case 260:
                return getDurationDescription();
            case 4096:
                return getMajorBrandDescription();
            case 4098:
                return getCompatibleBrandsDescription();
            default:
                return super.getDescription(tagType);
        }
    }

    private String getMajorBrandDescription() {
        byte[] value = ((QuickTimeDirectory) this._directory).getByteArray(4096);
        if (value == null) {
            return null;
        }
        return QuickTimeDictionary.lookup(4096, new String(value));
    }

    private String getCompatibleBrandsDescription() {
        String[] values = ((QuickTimeDirectory) this._directory).getStringArray(4098);
        if (values == null) {
            return null;
        }
        ArrayList<String> compatibleBrandsValues = new ArrayList<>();
        for (String value : values) {
            String compatibleBrandsValue = QuickTimeDictionary.lookup(4096, value);
            compatibleBrandsValues.add(compatibleBrandsValue == null ? value : compatibleBrandsValue);
        }
        return Arrays.toString(compatibleBrandsValues.toArray());
    }

    private String getDurationDescription() {
        Rational duration = ((QuickTimeDirectory) this._directory).getRational(260);
        if (duration == null) {
            return null;
        }
        double value = duration.doubleValue();
        Integer hours = Integer.valueOf((int) (value / Math.pow(60.0d, 2.0d)));
        Integer minutes = Integer.valueOf((int) ((value / Math.pow(60.0d, 1.0d)) - (hours.intValue() * 60)));
        Integer seconds = Integer.valueOf((int) Math.ceil((value / Math.pow(60.0d, 0.0d)) - (minutes.intValue() * 60)));
        return String.format("%1$02d:%2$02d:%3$02d", hours, minutes, seconds);
    }
}
