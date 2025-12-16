package com.drew.metadata.exif.makernotes;

import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.StringValue;
import com.drew.metadata.TagDescriptor;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/exif/makernotes/ReconyxHyperFire2MakernoteDescriptor.class */
public class ReconyxHyperFire2MakernoteDescriptor extends TagDescriptor<ReconyxHyperFire2MakernoteDirectory> {
    public ReconyxHyperFire2MakernoteDescriptor(@NotNull ReconyxHyperFire2MakernoteDirectory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    @Nullable
    public String getDescription(int tagType) {
        switch (tagType) {
            case 48:
                String dtFirm = ((ReconyxHyperFire2MakernoteDirectory) this._directory).getString(tagType);
                try {
                    DateFormat parser = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
                    break;
                } catch (ParseException e) {
                    return null;
                }
            case 54:
                int[] sequence = ((ReconyxHyperFire2MakernoteDirectory) this._directory).getIntArray(tagType);
                if (sequence != null) {
                    break;
                }
                break;
            case 62:
                String date = ((ReconyxHyperFire2MakernoteDirectory) this._directory).getString(tagType);
                try {
                    DateFormat parser2 = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
                    break;
                } catch (ParseException e2) {
                    return null;
                }
            case 98:
            case 100:
                Double value = ((ReconyxHyperFire2MakernoteDirectory) this._directory).getDoubleObject(tagType);
                DecimalFormat formatter = new DecimalFormat("0.000");
                if (value != null) {
                    break;
                }
                break;
            case 126:
                StringValue svalue = ((ReconyxHyperFire2MakernoteDirectory) this._directory).getStringValue(tagType);
                if (svalue != null) {
                    break;
                }
                break;
        }
        return String.format("%d", ((ReconyxHyperFire2MakernoteDirectory) this._directory).getInteger(tagType));
    }
}
