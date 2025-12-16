package org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/documentinterchange/taggedpdf/StandardStructureTypes.class */
public class StandardStructureTypes {
    public static final String DOCUMENT = "Document";
    public static final String PART = "Part";
    public static final String ART = "Art";
    public static final String SECT = "Sect";
    public static final String DIV = "Div";
    public static final String BLOCK_QUOTE = "BlockQuote";
    public static final String CAPTION = "Caption";
    public static final String TOC = "TOC";
    public static final String TOCI = "TOCI";
    public static final String INDEX = "Index";
    public static final String NON_STRUCT = "NonStruct";
    public static final String PRIVATE = "Private";

    /* renamed from: P */
    public static final String f429P = "P";

    /* renamed from: H */
    public static final String f430H = "H";

    /* renamed from: H1 */
    public static final String f431H1 = "H1";

    /* renamed from: H2 */
    public static final String f432H2 = "H2";

    /* renamed from: H3 */
    public static final String f433H3 = "H3";

    /* renamed from: H4 */
    public static final String f434H4 = "H4";

    /* renamed from: H5 */
    public static final String f435H5 = "H5";

    /* renamed from: H6 */
    public static final String f436H6 = "H6";

    /* renamed from: L */
    public static final String f437L = "L";

    /* renamed from: LI */
    public static final String f438LI = "LI";
    public static final String LBL = "Lbl";
    public static final String L_BODY = "LBody";
    public static final String TABLE = "Table";

    /* renamed from: TR */
    public static final String f439TR = "TR";

    /* renamed from: TH */
    public static final String f440TH = "TH";

    /* renamed from: TD */
    public static final String f441TD = "TD";
    public static final String T_HEAD = "THead";
    public static final String T_BODY = "TBody";
    public static final String T_FOOT = "TFoot";
    public static final String SPAN = "Span";
    public static final String QUOTE = "Quote";
    public static final String NOTE = "Note";
    public static final String REFERENCE = "Reference";
    public static final String BIB_ENTRY = "BibEntry";
    public static final String CODE = "Code";
    public static final String LINK = "Link";
    public static final String ANNOT = "Annot";
    public static final String RUBY = "Ruby";

    /* renamed from: RB */
    public static final String f442RB = "RB";

    /* renamed from: RT */
    public static final String f443RT = "RT";

    /* renamed from: RP */
    public static final String f444RP = "RP";
    public static final String WARICHU = "Warichu";

    /* renamed from: WT */
    public static final String f445WT = "WT";

    /* renamed from: WP */
    public static final String f446WP = "WP";
    public static final String Figure = "Figure";
    public static final String FORMULA = "Formula";
    public static final String FORM = "Form";
    private static final Log LOG = LogFactory.getLog((Class<?>) StandardStructureTypes.class);
    public static List<String> types = new ArrayList();

    static {
        Field[] fields = StandardStructureTypes.class.getFields();
        for (Field field : fields) {
            if (Modifier.isFinal(field.getModifiers())) {
                try {
                    types.add(field.get(null).toString());
                } catch (IllegalAccessException e) {
                    LOG.error(e, e);
                } catch (IllegalArgumentException e2) {
                    LOG.error(e2, e2);
                }
            }
        }
        Collections.sort(types);
    }

    private StandardStructureTypes() {
    }
}
