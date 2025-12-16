package com.drew.metadata.exif.makernotes;

import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.TagDescriptor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/exif/makernotes/SonyTag9050bDescriptor.class */
public class SonyTag9050bDescriptor extends TagDescriptor<SonyTag9050bDirectory> {
    public SonyTag9050bDescriptor(@NotNull SonyTag9050bDirectory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    @Nullable
    public String getDescription(int tagType) {
        switch (tagType) {
            case 57:
                return getFlashStatusDescription();
            case 70:
                return getSonyExposureTimeDescription();
            case 136:
                return getInternalSerialNumberDescription();
            default:
                return super.getDescription(tagType);
        }
    }

    @Nullable
    public String getInternalSerialNumberDescription() {
        int[] values = ((SonyTag9050bDirectory) this._directory).getIntArray(136);
        if (values == null) {
            return null;
        }
        StringBuilder sn = new StringBuilder();
        for (int value : values) {
            sn.append(String.format("%02x", Integer.valueOf(value)));
        }
        return sn.toString();
    }

    @Nullable
    public String getSonyExposureTimeDescription() {
        Float value = ((SonyTag9050bDirectory) this._directory).getFloatObject(70);
        if (value == null) {
            return null;
        }
        if (value.floatValue() == 0.0f) {
            return "0";
        }
        return String.format("1/%s", Integer.valueOf((int) (0.5d + (1.0f / value.floatValue()))));
    }

    @Nullable
    public String getFlashStatusDescription() {
        Integer value = ((SonyTag9050bDirectory) this._directory).getInteger(57);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "No flash present";
            case 2:
                return "Flash inhibited";
            case 64:
                return "Built-in flash present";
            case 65:
                return "Built-in flash fired";
            case 66:
                return "Built-in flash inhibited";
            case 128:
                return "External flash present";
            case 129:
                return "External flash fired";
            default:
                return "Unknown (" + value + ")";
        }
    }
}
