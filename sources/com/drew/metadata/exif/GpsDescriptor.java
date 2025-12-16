package com.drew.metadata.exif;

import com.drew.lang.GeoLocation;
import com.drew.lang.Rational;
import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.TagDescriptor;
import java.text.DecimalFormat;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.interactive.measurement.PDNumberFormatDictionary;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/exif/GpsDescriptor.class */
public class GpsDescriptor extends TagDescriptor<GpsDirectory> {
    public GpsDescriptor(@NotNull GpsDirectory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    @Nullable
    public String getDescription(int tagType) {
        switch (tagType) {
            case 0:
                return getGpsVersionIdDescription();
            case 1:
            case 3:
            case 8:
            case 18:
            case 19:
            case 21:
            case 29:
            default:
                return super.getDescription(tagType);
            case 2:
                return getGpsLatitudeDescription();
            case 4:
                return getGpsLongitudeDescription();
            case 5:
                return getGpsAltitudeRefDescription();
            case 6:
                return getGpsAltitudeDescription();
            case 7:
                return getGpsTimeStampDescription();
            case 9:
                return getGpsStatusDescription();
            case 10:
                return getGpsMeasureModeDescription();
            case 11:
                return getGpsDopDescription();
            case 12:
                return getGpsSpeedRefDescription();
            case 13:
                return getGpsSpeedDescription();
            case 14:
            case 16:
            case 23:
                return getGpsDirectionReferenceDescription(tagType);
            case 15:
            case 17:
            case 24:
                return getGpsDirectionDescription(tagType);
            case 20:
                return getGpsDestLatitudeDescription();
            case 22:
                return getGpsDestLongitudeDescription();
            case 25:
                return getGpsDestinationReferenceDescription();
            case 26:
                return getGpsDestDistanceDescription();
            case 27:
                return getGpsProcessingMethodDescription();
            case 28:
                return getGpsAreaInformationDescription();
            case 30:
                return getGpsDifferentialDescription();
            case 31:
                return getGpsHPositioningErrorDescription();
        }
    }

    @Nullable
    private String getGpsVersionIdDescription() {
        return getVersionBytesDescription(0, 1);
    }

    @Nullable
    public String getGpsLatitudeDescription() {
        GeoLocation location = ((GpsDirectory) this._directory).getGeoLocation();
        if (location == null) {
            return null;
        }
        return GeoLocation.decimalToDegreesMinutesSecondsString(location.getLatitude());
    }

    @Nullable
    public String getGpsLongitudeDescription() {
        GeoLocation location = ((GpsDirectory) this._directory).getGeoLocation();
        if (location == null) {
            return null;
        }
        return GeoLocation.decimalToDegreesMinutesSecondsString(location.getLongitude());
    }

    @Nullable
    public String getGpsTimeStampDescription() {
        Rational[] timeComponents = ((GpsDirectory) this._directory).getRationalArray(7);
        DecimalFormat df = new DecimalFormat("00.000");
        if (timeComponents == null) {
            return null;
        }
        return String.format("%02d:%02d:%s UTC", Integer.valueOf(timeComponents[0].intValue()), Integer.valueOf(timeComponents[1].intValue()), df.format(timeComponents[2].doubleValue()));
    }

    @Nullable
    public String getGpsDestLatitudeDescription() {
        return getGeoLocationDimension(20, 19, "S");
    }

    @Nullable
    public String getGpsDestLongitudeDescription() {
        return getGeoLocationDimension(22, 21, "W");
    }

    @Nullable
    private String getGeoLocationDimension(int tagValue, int tagRef, String positiveRef) {
        Double dec;
        Rational[] values = ((GpsDirectory) this._directory).getRationalArray(tagValue);
        String ref = ((GpsDirectory) this._directory).getString(tagRef);
        if (values == null || values.length != 3 || ref == null || (dec = GeoLocation.degreesMinutesSecondsToDecimal(values[0], values[1], values[2], ref.equalsIgnoreCase(positiveRef))) == null) {
            return null;
        }
        return GeoLocation.decimalToDegreesMinutesSecondsString(dec.doubleValue());
    }

    @Nullable
    public String getGpsDestinationReferenceDescription() {
        String value = ((GpsDirectory) this._directory).getString(25);
        if (value == null) {
            return null;
        }
        String distanceRef = value.trim();
        if (OperatorName.STROKING_COLOR_CMYK.equalsIgnoreCase(distanceRef)) {
            return "kilometers";
        }
        if (OperatorName.SET_LINE_MITERLIMIT.equalsIgnoreCase(distanceRef)) {
            return "miles";
        }
        if ("N".equalsIgnoreCase(distanceRef)) {
            return "knots";
        }
        return "Unknown (" + distanceRef + ")";
    }

    @Nullable
    public String getGpsDestDistanceDescription() {
        Rational value = ((GpsDirectory) this._directory).getRational(26);
        if (value == null) {
            return null;
        }
        String unit = getGpsDestinationReferenceDescription();
        Object[] objArr = new Object[2];
        objArr[0] = new DecimalFormat("0.##").format(value.doubleValue());
        objArr[1] = unit == null ? "unit" : unit.toLowerCase();
        return String.format("%s %s", objArr);
    }

    @Nullable
    public String getGpsDirectionDescription(int tagType) {
        String string;
        Rational angle = ((GpsDirectory) this._directory).getRational(tagType);
        if (angle != null) {
            string = new DecimalFormat("0.##").format(angle.doubleValue());
        } else {
            string = ((GpsDirectory) this._directory).getString(tagType);
        }
        String value = string;
        if (value == null || value.trim().length() == 0) {
            return null;
        }
        return value.trim() + " degrees";
    }

    @Nullable
    public String getGpsDirectionReferenceDescription(int tagType) {
        String value = ((GpsDirectory) this._directory).getString(tagType);
        if (value == null) {
            return null;
        }
        String gpsDistRef = value.trim();
        if (PDNumberFormatDictionary.FRACTIONAL_DISPLAY_TRUNCATE.equalsIgnoreCase(gpsDistRef)) {
            return "True direction";
        }
        if (OperatorName.SET_LINE_MITERLIMIT.equalsIgnoreCase(gpsDistRef)) {
            return "Magnetic direction";
        }
        return "Unknown (" + gpsDistRef + ")";
    }

    @Nullable
    public String getGpsDopDescription() {
        Rational value = ((GpsDirectory) this._directory).getRational(11);
        if (value == null) {
            return null;
        }
        return new DecimalFormat("0.##").format(value.doubleValue());
    }

    @Nullable
    public String getGpsSpeedRefDescription() {
        String value = ((GpsDirectory) this._directory).getString(12);
        if (value == null) {
            return null;
        }
        String gpsSpeedRef = value.trim();
        if (OperatorName.STROKING_COLOR_CMYK.equalsIgnoreCase(gpsSpeedRef)) {
            return "km/h";
        }
        if (OperatorName.SET_LINE_MITERLIMIT.equalsIgnoreCase(gpsSpeedRef)) {
            return "mph";
        }
        if ("N".equalsIgnoreCase(gpsSpeedRef)) {
            return "knots";
        }
        return "Unknown (" + gpsSpeedRef + ")";
    }

    @Nullable
    public String getGpsSpeedDescription() {
        Rational value = ((GpsDirectory) this._directory).getRational(13);
        if (value == null) {
            return null;
        }
        String unit = getGpsSpeedRefDescription();
        Object[] objArr = new Object[2];
        objArr[0] = new DecimalFormat("0.##").format(value.doubleValue());
        objArr[1] = unit == null ? "unit" : unit.toLowerCase();
        return String.format("%s %s", objArr);
    }

    @Nullable
    public String getGpsMeasureModeDescription() {
        String value = ((GpsDirectory) this._directory).getString(10);
        if (value == null) {
            return null;
        }
        String gpsSpeedMeasureMode = value.trim();
        if ("2".equalsIgnoreCase(gpsSpeedMeasureMode)) {
            return "2-dimensional measurement";
        }
        if ("3".equalsIgnoreCase(gpsSpeedMeasureMode)) {
            return "3-dimensional measurement";
        }
        return "Unknown (" + gpsSpeedMeasureMode + ")";
    }

    @Nullable
    public String getGpsStatusDescription() {
        String value = ((GpsDirectory) this._directory).getString(9);
        if (value == null) {
            return null;
        }
        String gpsStatus = value.trim();
        if ("A".equalsIgnoreCase(gpsStatus)) {
            return "Active (Measurement in progress)";
        }
        if ("V".equalsIgnoreCase(gpsStatus)) {
            return "Void (Measurement Interoperability)";
        }
        return "Unknown (" + gpsStatus + ")";
    }

    @Nullable
    public String getGpsAltitudeRefDescription() {
        return getIndexedDescription(5, "Sea level", "Below sea level");
    }

    @Nullable
    public String getGpsAltitudeDescription() {
        Rational value = ((GpsDirectory) this._directory).getRational(6);
        if (value == null) {
            return null;
        }
        return new DecimalFormat("0.##").format(value.doubleValue()) + " metres";
    }

    @Nullable
    public String getGpsProcessingMethodDescription() {
        return getEncodedTextDescription(27);
    }

    @Nullable
    public String getGpsAreaInformationDescription() {
        return getEncodedTextDescription(28);
    }

    @Nullable
    public String getGpsDifferentialDescription() {
        return getIndexedDescription(30, "No Correction", "Differential Corrected");
    }

    @Nullable
    public String getGpsHPositioningErrorDescription() {
        Rational value = ((GpsDirectory) this._directory).getRational(31);
        if (value == null) {
            return null;
        }
        return new DecimalFormat("0.##").format(value.doubleValue()) + " metres";
    }

    @Nullable
    public String getDegreesMinutesSecondsDescription() {
        GeoLocation location = ((GpsDirectory) this._directory).getGeoLocation();
        if (location == null) {
            return null;
        }
        return location.toDMSString();
    }
}
