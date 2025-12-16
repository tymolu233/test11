package com.drew.metadata.mp4;

import com.drew.lang.Rational;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.TagDescriptor;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mp4/Mp4Descriptor.class */
public class Mp4Descriptor extends TagDescriptor<Mp4Directory> {
    public Mp4Descriptor(@NotNull Mp4Directory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    public String getDescription(int tagType) {
        switch (tagType) {
            case 1:
                return getMajorBrandDescription();
            case 3:
                return getCompatibleBrandsDescription();
            case 260:
                return getDurationDescription();
            default:
                return ((Mp4Directory) this._directory).getString(tagType);
        }
    }

    private String getMajorBrandDescription() {
        byte[] value = ((Mp4Directory) this._directory).getByteArray(1);
        if (value == null) {
            return null;
        }
        return Mp4Dictionary.lookup(1, new String(value));
    }

    private String getCompatibleBrandsDescription() {
        String[] values = ((Mp4Directory) this._directory).getStringArray(3);
        if (values == null) {
            return null;
        }
        ArrayList<String> compatibleBrandsValues = new ArrayList<>();
        for (String value : values) {
            String compatibleBrandsValue = Mp4Dictionary.lookup(1, value);
            compatibleBrandsValues.add(compatibleBrandsValue == null ? value : compatibleBrandsValue);
        }
        return Arrays.toString(compatibleBrandsValues.toArray());
    }

    private String getDurationDescription() {
        Rational duration = ((Mp4Directory) this._directory).getRational(260);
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
