package org.apache.fontbox.cff;

import com.drew.metadata.avi.AviDirectory;
import com.drew.metadata.exif.ExifDirectoryBase;
import com.drew.metadata.iptc.IptcDirectory;
import org.springframework.asm.Opcodes;
import org.thymeleaf.standard.processor.StandardSwitchTagProcessor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/fontbox-2.0.30.jar:org/apache/fontbox/cff/CFFExpertSubsetCharset.class */
public final class CFFExpertSubsetCharset extends CFFCharset {
    private static final int CHAR_CODE = 0;
    private static final int CHAR_NAME = 1;
    private static final Object[][] CFF_EXPERT_SUBSET_CHARSET_TABLE = {new Object[]{0, ".notdef"}, new Object[]{1, "space"}, new Object[]{231, "dollaroldstyle"}, new Object[]{232, "dollarsuperior"}, new Object[]{235, "parenleftsuperior"}, new Object[]{236, "parenrightsuperior"}, new Object[]{237, "twodotenleader"}, new Object[]{238, "onedotenleader"}, new Object[]{13, "comma"}, new Object[]{14, "hyphen"}, new Object[]{15, "period"}, new Object[]{99, "fraction"}, new Object[]{239, "zerooldstyle"}, new Object[]{240, "oneoldstyle"}, new Object[]{241, "twooldstyle"}, new Object[]{242, "threeoldstyle"}, new Object[]{243, "fouroldstyle"}, new Object[]{244, "fiveoldstyle"}, new Object[]{245, "sixoldstyle"}, new Object[]{246, "sevenoldstyle"}, new Object[]{247, "eightoldstyle"}, new Object[]{248, "nineoldstyle"}, new Object[]{27, "colon"}, new Object[]{28, "semicolon"}, new Object[]{249, "commasuperior"}, new Object[]{Integer.valueOf(StandardSwitchTagProcessor.PRECEDENCE), "threequartersemdash"}, new Object[]{251, "periodsuperior"}, new Object[]{253, "asuperior"}, new Object[]{Integer.valueOf(ExifDirectoryBase.TAG_NEW_SUBFILE_TYPE), "bsuperior"}, new Object[]{255, "centsuperior"}, new Object[]{256, "dsuperior"}, new Object[]{257, "esuperior"}, new Object[]{258, "isuperior"}, new Object[]{259, "lsuperior"}, new Object[]{260, "msuperior"}, new Object[]{261, "nsuperior"}, new Object[]{262, "osuperior"}, new Object[]{263, "rsuperior"}, new Object[]{264, "ssuperior"}, new Object[]{265, "tsuperior"}, new Object[]{266, "ff"}, new Object[]{109, "fi"}, new Object[]{Integer.valueOf(Opcodes.FDIV), "fl"}, new Object[]{267, "ffi"}, new Object[]{268, "ffl"}, new Object[]{269, "parenleftinferior"}, new Object[]{270, "parenrightinferior"}, new Object[]{272, "hyphensuperior"}, new Object[]{300, "colonmonetary"}, new Object[]{301, "onefitted"}, new Object[]{302, "rupiah"}, new Object[]{305, "centoldstyle"}, new Object[]{314, "figuredash"}, new Object[]{Integer.valueOf(ExifDirectoryBase.TAG_ARTIST), "hypheninferior"}, new Object[]{158, "onequarter"}, new Object[]{155, "onehalf"}, new Object[]{163, "threequarters"}, new Object[]{Integer.valueOf(AviDirectory.TAG_DATETIME_ORIGINAL), "oneeighth"}, new Object[]{321, "threeeighths"}, new Object[]{Integer.valueOf(ExifDirectoryBase.TAG_TILE_WIDTH), "fiveeighths"}, new Object[]{Integer.valueOf(ExifDirectoryBase.TAG_TILE_LENGTH), "seveneighths"}, new Object[]{Integer.valueOf(ExifDirectoryBase.TAG_TILE_OFFSETS), "onethird"}, new Object[]{Integer.valueOf(ExifDirectoryBase.TAG_TILE_BYTE_COUNTS), "twothirds"}, new Object[]{Integer.valueOf(IptcDirectory.TAG_DATE_SENT), "zerosuperior"}, new Object[]{150, "onesuperior"}, new Object[]{164, "twosuperior"}, new Object[]{169, "threesuperior"}, new Object[]{327, "foursuperior"}, new Object[]{328, "fivesuperior"}, new Object[]{329, "sixsuperior"}, new Object[]{Integer.valueOf(ExifDirectoryBase.TAG_SUB_IFD_OFFSET), "sevensuperior"}, new Object[]{331, "eightsuperior"}, new Object[]{332, "ninesuperior"}, new Object[]{333, "zeroinferior"}, new Object[]{334, "oneinferior"}, new Object[]{335, "twoinferior"}, new Object[]{Integer.valueOf(IptcDirectory.TAG_TIME_SENT), "threeinferior"}, new Object[]{337, "fourinferior"}, new Object[]{Integer.valueOf(ExifDirectoryBase.TAG_EXTRA_SAMPLES), "fiveinferior"}, new Object[]{Integer.valueOf(ExifDirectoryBase.TAG_SAMPLE_FORMAT), "sixinferior"}, new Object[]{340, "seveninferior"}, new Object[]{341, "eightinferior"}, new Object[]{Integer.valueOf(ExifDirectoryBase.TAG_TRANSFER_RANGE), "nineinferior"}, new Object[]{343, "centinferior"}, new Object[]{344, "dollarinferior"}, new Object[]{345, "periodinferior"}, new Object[]{Integer.valueOf(IptcDirectory.TAG_CODED_CHARACTER_SET), "commainferior"}};
    private static final CFFExpertSubsetCharset INSTANCE = new CFFExpertSubsetCharset();

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object[], java.lang.Object[][]] */
    static {
        int gid = 0;
        for (Object[] charsetEntry : CFF_EXPERT_SUBSET_CHARSET_TABLE) {
            int i = gid;
            gid++;
            INSTANCE.addSID(i, ((Integer) charsetEntry[0]).intValue(), charsetEntry[1].toString());
        }
    }

    private CFFExpertSubsetCharset() {
        super(false);
    }

    public static CFFExpertSubsetCharset getInstance() {
        return INSTANCE;
    }
}
