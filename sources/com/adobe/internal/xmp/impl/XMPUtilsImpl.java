package com.adobe.internal.xmp.impl;

import com.adobe.internal.xmp.XMPConst;
import com.adobe.internal.xmp.XMPException;
import com.adobe.internal.xmp.XMPMeta;
import com.adobe.internal.xmp.XMPMetaFactory;
import com.adobe.internal.xmp.XMPSchemaRegistry;
import com.adobe.internal.xmp.impl.xpath.XMPPath;
import com.adobe.internal.xmp.impl.xpath.XMPPathParser;
import com.adobe.internal.xmp.options.PropertyOptions;
import com.adobe.internal.xmp.options.TemplateOptions;
import com.adobe.internal.xmp.properties.XMPAliasInfo;
import com.drew.metadata.exif.makernotes.SonyType1MakernoteDirectory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.apache.pdfbox.contentstream.operator.OperatorName;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/xmpcore-6.1.11.jar:com/adobe/internal/xmp/impl/XMPUtilsImpl.class */
public class XMPUtilsImpl implements XMPConst {
    private static final int UCK_NORMAL = 0;
    private static final int UCK_SPACE = 1;
    private static final int UCK_COMMA = 2;
    private static final int UCK_SEMICOLON = 3;
    private static final int UCK_QUOTE = 4;
    private static final int UCK_CONTROL = 5;
    private static final String SPACES = " \u3000〿";
    private static final String COMMAS = ",，､﹐﹑、،՝";
    private static final String SEMICOLA = ";；﹔؛;";
    private static final String QUOTES = "\"«»〝〞〟―‹›";
    private static final String CONTROLS = "\u2028\u2029";
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !XMPUtilsImpl.class.desiredAssertionStatus();
    }

    private XMPUtilsImpl() {
    }

    public static String catenateArrayItems(XMPMeta xmp, String schemaNS, String arrayName, String separator, String quotes, boolean allowCommas) throws XMPException {
        ParameterAsserts.assertSchemaNS(schemaNS);
        ParameterAsserts.assertArrayName(arrayName);
        ParameterAsserts.assertImplementation(xmp);
        if (separator == null || separator.length() == 0) {
            separator = "; ";
        }
        if (quotes == null || quotes.length() == 0) {
            quotes = OperatorName.SHOW_TEXT_LINE_AND_SPACE;
        }
        XMPMetaImpl xmpImpl = (XMPMetaImpl) xmp;
        XMPPath arrayPath = XMPPathParser.expandXPath(schemaNS, arrayName);
        XMPNode arrayNode = XMPNodeUtils.findNode(xmpImpl.getRoot(), arrayPath, false, null);
        if (arrayNode == null) {
            return "";
        }
        if (!arrayNode.getOptions().isArray() || arrayNode.getOptions().isArrayAlternate()) {
            throw new XMPException("Named property must be non-alternate array", 4);
        }
        checkSeparator(separator);
        char openQuote = quotes.charAt(0);
        char closeQuote = checkQuotes(quotes, openQuote);
        StringBuffer catinatedString = new StringBuffer();
        Iterator it = arrayNode.iterateChildren();
        while (it.hasNext()) {
            XMPNode currItem = (XMPNode) it.next();
            if (currItem.getOptions().isCompositeProperty()) {
                throw new XMPException("Array items must be simple", 4);
            }
            String str = applyQuotes(currItem.getValue(), openQuote, closeQuote, allowCommas);
            catinatedString.append(str);
            if (it.hasNext()) {
                catinatedString.append(separator);
            }
        }
        return catinatedString.toString();
    }

    public static void separateArrayItems(XMPMeta xmp, String schemaNS, String arrayName, String catedStr, PropertyOptions arrayOptions, boolean preserveCommas) throws XMPException {
        StringBuilder itemValue;
        char nextChar;
        ParameterAsserts.assertSchemaNS(schemaNS);
        ParameterAsserts.assertArrayName(arrayName);
        if (catedStr == null) {
            throw new XMPException("Parameter must not be null", 4);
        }
        ParameterAsserts.assertImplementation(xmp);
        XMPMetaImpl xmpImpl = (XMPMetaImpl) xmp;
        XMPNode arrayNode = separateFindCreateArray(schemaNS, arrayName, arrayOptions, xmpImpl);
        int arrayElementLimit = Integer.MAX_VALUE;
        if (arrayNode != null && arrayOptions != null) {
            arrayElementLimit = arrayOptions.getArrayElementsLimit();
            if (arrayElementLimit == -1) {
                arrayElementLimit = Integer.MAX_VALUE;
            }
        }
        new StringBuilder("");
        int charKind = 0;
        char ch2 = 0;
        int itemEnd = 0;
        int endPos = catedStr.length();
        while (itemEnd < endPos && arrayNode.getChildrenLength() < arrayElementLimit) {
            int itemStart = itemEnd;
            while (itemStart < endPos) {
                ch2 = catedStr.charAt(itemStart);
                charKind = classifyCharacter(ch2);
                if (charKind == 0 || charKind == 4) {
                    break;
                } else {
                    itemStart++;
                }
            }
            if (itemStart < endPos) {
                if (charKind != 4) {
                    itemEnd = itemStart;
                    while (itemEnd < endPos) {
                        ch2 = catedStr.charAt(itemEnd);
                        charKind = classifyCharacter(ch2);
                        if (charKind != 0 && charKind != 4 && (charKind != 2 || !preserveCommas)) {
                            if (charKind != 1 || itemEnd + 1 >= endPos) {
                                break;
                            }
                            ch2 = catedStr.charAt(itemEnd + 1);
                            int nextKind = classifyCharacter(ch2);
                            if (nextKind != 0 && nextKind != 4 && (nextKind != 2 || !preserveCommas)) {
                                break;
                            }
                        }
                        itemEnd++;
                    }
                    itemValue = new StringBuilder(catedStr.substring(itemStart, itemEnd));
                } else {
                    char openQuote = ch2;
                    char closeQuote = getClosingQuote(openQuote);
                    itemValue = new StringBuilder("");
                    itemEnd = itemStart + 1;
                    while (true) {
                        if (itemEnd >= endPos) {
                            break;
                        }
                        ch2 = catedStr.charAt(itemEnd);
                        charKind = classifyCharacter(ch2);
                        if (charKind != 4 || !isSurroundingQuote(ch2, openQuote, closeQuote)) {
                            itemValue.append(ch2);
                        } else {
                            if (itemEnd + 1 < endPos) {
                                nextChar = catedStr.charAt(itemEnd + 1);
                                classifyCharacter(nextChar);
                            } else {
                                nextChar = ';';
                            }
                            if (ch2 == nextChar) {
                                itemValue.append(ch2);
                                itemEnd++;
                            } else if (!isClosingingQuote(ch2, openQuote, closeQuote)) {
                                itemValue.append(ch2);
                            } else {
                                itemEnd++;
                                break;
                            }
                        }
                        itemEnd++;
                    }
                }
                int foundIndex = -1;
                int oldChild = 1;
                while (true) {
                    if (oldChild > arrayNode.getChildrenLength()) {
                        break;
                    }
                    if (!itemValue.toString().equals(arrayNode.getChild(oldChild).getValue())) {
                        oldChild++;
                    } else {
                        foundIndex = oldChild;
                        break;
                    }
                }
                if (foundIndex < 0) {
                    XMPNode newItem = new XMPNode("[]", itemValue.toString(), null);
                    arrayNode.addChild(newItem);
                }
            } else {
                return;
            }
        }
    }

    private static XMPNode separateFindCreateArray(String schemaNS, String arrayName, PropertyOptions arrayOptions, XMPMetaImpl xmp) throws XMPException {
        PropertyOptions arrayOptions2 = XMPNodeUtils.verifySetOptions(arrayOptions, null);
        if (!arrayOptions2.isOnlyArrayOptions()) {
            throw new XMPException("Options can only provide array form", 103);
        }
        XMPPath arrayPath = XMPPathParser.expandXPath(schemaNS, arrayName);
        XMPNode arrayNode = XMPNodeUtils.findNode(xmp.getRoot(), arrayPath, false, null);
        if (arrayNode != null) {
            PropertyOptions arrayForm = arrayNode.getOptions();
            if (!arrayForm.isArray() || arrayForm.isArrayAlternate()) {
                throw new XMPException("Named property must be non-alternate array", 102);
            }
            if (arrayOptions2.equalArrayTypes(arrayForm)) {
                throw new XMPException("Mismatch of specified and existing array form", 102);
            }
        } else {
            arrayNode = XMPNodeUtils.findNode(xmp.getRoot(), arrayPath, true, arrayOptions2.setArray(true));
            if (arrayNode == null) {
                throw new XMPException("Failed to create named array", 102);
            }
        }
        return arrayNode;
    }

    public static void removeProperties(XMPMeta xmp, String schemaNS, String propName, boolean doAllProperties, boolean includeAliases) throws XMPException {
        ParameterAsserts.assertImplementation(xmp);
        XMPMetaImpl xmpImpl = (XMPMetaImpl) xmp;
        if (propName != null && propName.length() > 0) {
            if (schemaNS == null || schemaNS.length() == 0) {
                throw new XMPException("Property name requires schema namespace", 4);
            }
            XMPPath expPath = XMPPathParser.expandXPath(schemaNS, propName);
            XMPNode propNode = XMPNodeUtils.findNode(xmpImpl.getRoot(), expPath, false, null);
            if (propNode != null) {
                if (doAllProperties || !Utils.isInternalProperty(expPath.getSegment(0).getName(), expPath.getSegment(1).getName())) {
                    XMPNode parent = propNode.getParent();
                    parent.removeChild(propNode);
                    if (parent.getOptions().isSchemaNode() && !parent.hasChildren()) {
                        parent.getParent().removeChild(parent);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (schemaNS != null && schemaNS.length() > 0) {
            XMPNode schemaNode = XMPNodeUtils.findSchemaNode(xmpImpl.getRoot(), schemaNS, false);
            if (schemaNode != null && removeSchemaChildren(schemaNode, doAllProperties)) {
                xmpImpl.getRoot().removeChild(schemaNode);
            }
            if (includeAliases) {
                XMPAliasInfo[] aliases = XMPMetaFactory.getSchemaRegistry().findAliases(schemaNS);
                for (XMPAliasInfo info : aliases) {
                    XMPPath path = XMPPathParser.expandXPath(info.getNamespace(), info.getPropName());
                    XMPNode actualProp = XMPNodeUtils.findNode(xmpImpl.getRoot(), path, false, null);
                    if (actualProp != null) {
                        actualProp.getParent().removeChild(actualProp);
                    }
                }
                return;
            }
            return;
        }
        Iterator it = xmpImpl.getRoot().iterateChildren();
        while (it.hasNext()) {
            XMPNode schema = (XMPNode) it.next();
            if (removeSchemaChildren(schema, doAllProperties)) {
                it.remove();
            }
        }
    }

    public static void appendProperties(XMPMeta source, XMPMeta destination, boolean doAllProperties, boolean replaceOldValues, boolean deleteEmptyValues) throws XMPException {
        ParameterAsserts.assertImplementation(source);
        ParameterAsserts.assertImplementation(destination);
        XMPMetaImpl src = (XMPMetaImpl) source;
        XMPMetaImpl dest = (XMPMetaImpl) destination;
        Iterator it = src.getRoot().iterateChildren();
        while (it.hasNext()) {
            XMPNode sourceSchema = (XMPNode) it.next();
            XMPNode destSchema = XMPNodeUtils.findSchemaNode(dest.getRoot(), sourceSchema.getName(), false);
            boolean createdSchema = false;
            if (destSchema == null) {
                destSchema = new XMPNode(sourceSchema.getName(), sourceSchema.getValue(), new PropertyOptions().setSchemaNode(true));
                dest.getRoot().addChild(destSchema);
                createdSchema = true;
            }
            Iterator ic = sourceSchema.iterateChildren();
            while (ic.hasNext()) {
                XMPNode sourceProp = (XMPNode) ic.next();
                if (doAllProperties || !Utils.isInternalProperty(sourceSchema.getName(), sourceProp.getName())) {
                    appendSubtree(dest, sourceProp, destSchema, false, replaceOldValues, deleteEmptyValues);
                }
            }
            if (!destSchema.hasChildren() && (createdSchema || deleteEmptyValues)) {
                dest.getRoot().removeChild(destSchema);
            }
        }
    }

    private static boolean removeSchemaChildren(XMPNode schemaNode, boolean doAllProperties) {
        Iterator it = schemaNode.iterateChildren();
        while (it.hasNext()) {
            XMPNode currProp = (XMPNode) it.next();
            if (doAllProperties || !Utils.isInternalProperty(schemaNode.getName(), currProp.getName())) {
                it.remove();
            }
        }
        return !schemaNode.hasChildren();
    }

    private static void appendSubtree(XMPMetaImpl destXMP, XMPNode sourceNode, XMPNode destParent, boolean mergeCompound, boolean replaceOldValues, boolean deleteEmptyValues) throws XMPException {
        boolean z;
        XMPNode tempNode;
        XMPNode destNode = XMPNodeUtils.findChildNode(destParent, sourceNode.getName(), false);
        if (sourceNode.getOptions().isSimple()) {
            z = sourceNode.getValue() == null || sourceNode.getValue().length() == 0;
        } else {
            z = !sourceNode.hasChildren();
        }
        boolean valueIsEmpty = z;
        if (valueIsEmpty) {
            if (deleteEmptyValues && destNode != null) {
                destParent.removeChild(destNode);
                return;
            }
            return;
        }
        if (destNode == null) {
            XMPNode tempNode2 = (XMPNode) sourceNode.clone(true);
            if (tempNode2 != null) {
                destParent.addChild(tempNode2);
                return;
            }
            return;
        }
        PropertyOptions sourceForm = sourceNode.getOptions();
        boolean replaceThis = replaceOldValues;
        if (mergeCompound && !sourceForm.isSimple()) {
            replaceThis = false;
        }
        if (replaceThis) {
            destParent.removeChild(destNode);
            XMPNode tempNode3 = (XMPNode) sourceNode.clone(true);
            if (tempNode3 != null) {
                destParent.addChild(tempNode3);
                return;
            }
            return;
        }
        PropertyOptions destForm = destNode.getOptions();
        if (sourceForm.getOptions() != destForm.getOptions() || sourceForm.isSimple()) {
            return;
        }
        if (sourceForm.isStruct()) {
            Iterator it = sourceNode.iterateChildren();
            while (it.hasNext()) {
                XMPNode sourceField = (XMPNode) it.next();
                appendSubtree(destXMP, sourceField, destNode, mergeCompound, replaceOldValues, deleteEmptyValues);
                if (deleteEmptyValues && !destNode.hasChildren()) {
                    destParent.removeChild(destNode);
                }
            }
            return;
        }
        if (sourceForm.isArrayAltText()) {
            Iterator it2 = sourceNode.iterateChildren();
            while (it2.hasNext()) {
                XMPNode sourceItem = (XMPNode) it2.next();
                if (sourceItem.hasQualifier() && "xml:lang".equals(sourceItem.getQualifier(1).getName())) {
                    int destIndex = XMPNodeUtils.lookupLanguageItem(destNode, sourceItem.getQualifier(1).getValue());
                    if (sourceItem.getValue() == null || sourceItem.getValue().length() == 0) {
                        if (deleteEmptyValues && destIndex != -1) {
                            destNode.removeChild(destIndex);
                            if (!destNode.hasChildren()) {
                                destParent.removeChild(destNode);
                            }
                        }
                    } else if (destIndex == -1) {
                        if (!XMPConst.X_DEFAULT.equals(sourceItem.getQualifier(1).getValue()) || !destNode.hasChildren()) {
                            XMPNode tempNode4 = (XMPNode) sourceItem.clone(true);
                            if (tempNode4 != null) {
                                destNode.addChild(tempNode4);
                            }
                        } else {
                            XMPNode destItem = new XMPNode(sourceItem.getName(), sourceItem.getValue(), sourceItem.getOptions());
                            sourceItem.cloneSubtree(destItem, true);
                            destNode.addChild(1, destItem);
                        }
                    } else if (replaceOldValues) {
                        destNode.getChild(destIndex).setValue(sourceItem.getValue());
                    }
                }
            }
            return;
        }
        if (sourceForm.isArray()) {
            Iterator is = sourceNode.iterateChildren();
            while (is.hasNext()) {
                XMPNode sourceItem2 = (XMPNode) is.next();
                boolean match = false;
                Iterator id = destNode.iterateChildren();
                while (true) {
                    if (!id.hasNext()) {
                        break;
                    } else if (itemValuesMatch(sourceItem2, (XMPNode) id.next())) {
                        match = true;
                        break;
                    }
                }
                if (!match && (tempNode = (XMPNode) sourceItem2.clone(true)) != null) {
                    destNode.addChild(tempNode);
                }
            }
        }
    }

    private static boolean itemValuesMatch(XMPNode leftNode, XMPNode rightNode) throws XMPException {
        PropertyOptions leftForm = leftNode.getOptions();
        PropertyOptions rightForm = rightNode.getOptions();
        if (!leftForm.equals(rightForm)) {
            return false;
        }
        if (leftForm.isSimple()) {
            if (!leftNode.getValue().equals(rightNode.getValue()) || leftNode.getOptions().getHasLanguage() != rightNode.getOptions().getHasLanguage()) {
                return false;
            }
            if (leftNode.getOptions().getHasLanguage() && !leftNode.getQualifier(1).getValue().equals(rightNode.getQualifier(1).getValue())) {
                return false;
            }
            return true;
        }
        if (leftForm.isStruct()) {
            if (leftNode.getChildrenLength() != rightNode.getChildrenLength()) {
                return false;
            }
            Iterator it = leftNode.iterateChildren();
            while (it.hasNext()) {
                XMPNode leftField = (XMPNode) it.next();
                XMPNode rightField = XMPNodeUtils.findChildNode(rightNode, leftField.getName(), false);
                if (rightField == null || !itemValuesMatch(leftField, rightField)) {
                    return false;
                }
            }
            return true;
        }
        if (!$assertionsDisabled && !leftForm.isArray()) {
            throw new AssertionError();
        }
        Iterator il = leftNode.iterateChildren();
        while (il.hasNext()) {
            XMPNode leftItem = (XMPNode) il.next();
            boolean match = false;
            Iterator ir = rightNode.iterateChildren();
            while (true) {
                if (!ir.hasNext()) {
                    break;
                }
                XMPNode rightItem = (XMPNode) ir.next();
                if (itemValuesMatch(leftItem, rightItem)) {
                    match = true;
                    break;
                }
            }
            if (!match) {
                return false;
            }
        }
        return true;
    }

    public static void duplicateSubtree(XMPMeta source, XMPMeta dest, String sourceNS, String sourceRoot, String destNS, String destRoot, PropertyOptions options) throws XMPException {
        boolean fullSourceTree = false;
        boolean fullDestTree = false;
        ParameterAsserts.assertNotNull(source);
        ParameterAsserts.assertSchemaNS(sourceNS);
        ParameterAsserts.assertSchemaNS(sourceRoot);
        ParameterAsserts.assertNotNull(dest);
        ParameterAsserts.assertNotNull(destNS);
        ParameterAsserts.assertNotNull(destRoot);
        if (destNS.length() == 0) {
            destNS = sourceNS;
        }
        if (destRoot.length() == 0) {
            destRoot = sourceRoot;
        }
        if (sourceNS.equals("*")) {
            fullSourceTree = true;
        }
        if (destNS.equals("*")) {
            fullDestTree = true;
        }
        if (source == dest && (fullSourceTree | fullDestTree)) {
            throw new XMPException("Can't duplicate tree onto itself", 4);
        }
        if (fullSourceTree & fullDestTree) {
            throw new XMPException("Use Clone for full tree to full tree", 4);
        }
        if (fullSourceTree) {
            XMPNode destNode = XMPNodeUtils.findNode(((XMPMetaImpl) dest).getRoot(), XMPPathParser.expandXPath(destNS, destRoot), false, null);
            if (destNode == null || !destNode.getOptions().isStruct()) {
                throw new XMPException("Destination must be an existing struct", 102);
            }
            if (destNode.hasChildren()) {
                if (options != null && (options.getOptions() & 536870912) != 0) {
                    destNode.removeChildren();
                } else {
                    throw new XMPException("Destination must be an empty struct", 102);
                }
            }
            XMPMetaImpl sourceImpl = (XMPMetaImpl) source;
            int schemaLim = sourceImpl.getRoot().getChildrenLength();
            for (int schemaNum = 1; schemaNum <= schemaLim; schemaNum++) {
                XMPNode currSchema = sourceImpl.getRoot().getChild(schemaNum);
                int propLim = currSchema.getChildrenLength();
                for (int propNum = 1; propNum <= propLim; propNum++) {
                    destNode.addChild((XMPNode) currSchema.getChild(propNum).clone(false));
                }
            }
            return;
        }
        if (fullDestTree) {
            XMPMetaImpl srcImpl = (XMPMetaImpl) source;
            XMPMetaImpl dstImpl = (XMPMetaImpl) dest;
            XMPPath sourcePath = XMPPathParser.expandXPath(sourceNS, sourceRoot);
            XMPNode sourceNode = XMPNodeUtils.findNode(srcImpl.getRoot(), sourcePath, false, null);
            if (sourceNode == null || !sourceNode.getOptions().isStruct()) {
                throw new XMPException("Source must be an existing struct", 102);
            }
            XMPNode destNode2 = dstImpl.getRoot();
            if (destNode2.hasChildren()) {
                if (options != null && (options.getOptions() & 536870912) != 0) {
                    destNode2.removeChildren();
                } else {
                    throw new XMPException("Source must be an existing struct", 102);
                }
            }
            int fieldLim = sourceNode.getChildrenLength();
            for (int fieldNum = 1; fieldNum <= fieldLim; fieldNum++) {
                XMPNode currField = sourceNode.getChild(fieldNum);
                int colonPos = currField.getName().indexOf(58);
                if (colonPos != -1) {
                    String nsPrefix = new String(currField.getName().substring(0, colonPos + 1));
                    XMPSchemaRegistry nsRegister = XMPMetaFactory.getSchemaRegistry();
                    String nsURI = nsRegister.getNamespaceURI(nsPrefix);
                    if (nsURI == null) {
                        throw new XMPException("Source field namespace is not global", 101);
                    }
                    XMPNode destSchema = XMPNodeUtils.findSchemaNode(dstImpl.getRoot(), nsURI, true);
                    if (destSchema == null) {
                        throw new XMPException("Failed to find destination schema", 101);
                    }
                    destSchema.addChild((XMPNode) currField.clone(false));
                }
            }
            return;
        }
        XMPPath sourcePath2 = XMPPathParser.expandXPath(sourceNS, sourceRoot);
        XMPPath destPath = XMPPathParser.expandXPath(destNS, destRoot);
        XMPMetaImpl destImpl = (XMPMetaImpl) dest;
        XMPNode sourceNode2 = XMPNodeUtils.findNode(((XMPMetaImpl) source).getRoot(), sourcePath2, false, null);
        if (sourceNode2 == null) {
            throw new XMPException("Can't find source subtree", 102);
        }
        if (XMPNodeUtils.findNode(destImpl.getRoot(), destPath, false, null) != null) {
            throw new XMPException("Destination subtree must not exist", 102);
        }
        XMPNode destNode3 = XMPNodeUtils.findNode(destImpl.getRoot(), destPath, true, null);
        if (destNode3 == null) {
            throw new XMPException("Can't create destination root node", 102);
        }
        if (source == dest) {
            XMPNode parent = destNode3;
            while (true) {
                XMPNode testNode = parent;
                if (testNode == null) {
                    break;
                } else if (testNode != sourceNode2) {
                    parent = testNode.getParent();
                } else {
                    throw new XMPException("Destination subtree is within the source subtree", 102);
                }
            }
        }
        destNode3.setValue(sourceNode2.getValue());
        destNode3.setOptions(sourceNode2.getOptions());
        sourceNode2.cloneSubtree(destNode3, false);
    }

    private static void checkSeparator(String separator) throws XMPException {
        boolean haveSemicolon = false;
        for (int i = 0; i < separator.length(); i++) {
            int charKind = classifyCharacter(separator.charAt(i));
            if (charKind == 3) {
                if (haveSemicolon) {
                    throw new XMPException("Separator can have only one semicolon", 4);
                }
                haveSemicolon = true;
            } else if (charKind != 1) {
                throw new XMPException("Separator can have only spaces and one semicolon", 4);
            }
        }
        if (!haveSemicolon) {
            throw new XMPException("Separator must have one semicolon", 4);
        }
    }

    private static char checkQuotes(String quotes, char openQuote) throws XMPException {
        char closeQuote;
        int charKind = classifyCharacter(openQuote);
        if (charKind != 4) {
            throw new XMPException("Invalid quoting character", 4);
        }
        if (quotes.length() == 1) {
            closeQuote = openQuote;
        } else {
            closeQuote = quotes.charAt(1);
            int charKind2 = classifyCharacter(closeQuote);
            if (charKind2 != 4) {
                throw new XMPException("Invalid quoting character", 4);
            }
        }
        if (closeQuote != getClosingQuote(openQuote)) {
            throw new XMPException("Mismatched quote pair", 4);
        }
        return closeQuote;
    }

    private static int classifyCharacter(char ch2) {
        if (SPACES.indexOf(ch2) >= 0) {
            return 1;
        }
        if (8192 <= ch2 && ch2 <= 8203) {
            return 1;
        }
        if (COMMAS.indexOf(ch2) >= 0) {
            return 2;
        }
        if (SEMICOLA.indexOf(ch2) >= 0) {
            return 3;
        }
        if (QUOTES.indexOf(ch2) >= 0) {
            return 4;
        }
        if (12296 <= ch2 && ch2 <= 12303) {
            return 4;
        }
        if (8216 <= ch2 && ch2 <= 8223) {
            return 4;
        }
        if (ch2 < ' ' || CONTROLS.indexOf(ch2) >= 0) {
            return 5;
        }
        return 0;
    }

    private static char getClosingQuote(char openQuote) {
        switch (openQuote) {
            case '\"':
                return '\"';
            case 171:
                return (char) 187;
            case 187:
                return (char) 171;
            case 8213:
                return (char) 8213;
            case 8216:
                return (char) 8217;
            case 8218:
                return (char) 8219;
            case 8220:
                return (char) 8221;
            case SonyType1MakernoteDirectory.TAG_AF_POINT_SELECTED /* 8222 */:
                return (char) 8223;
            case 8249:
                return (char) 8250;
            case 8250:
                return (char) 8249;
            case 12296:
                return (char) 12297;
            case 12298:
                return (char) 12299;
            case 12300:
                return (char) 12301;
            case 12302:
                return (char) 12303;
            case 12317:
                return (char) 12319;
            default:
                return (char) 0;
        }
    }

    private static String applyQuotes(String item, char openQuote, char closeQuote, boolean allowCommas) {
        if (item == null) {
            item = "";
        }
        boolean prevSpace = false;
        int i = 0;
        while (i < item.length()) {
            char ch2 = item.charAt(i);
            int charKind = classifyCharacter(ch2);
            if (i == 0 && charKind == 4) {
                break;
            }
            if (charKind == 1) {
                if (prevSpace) {
                    break;
                }
                prevSpace = true;
                i++;
            } else {
                prevSpace = false;
                if (charKind == 3 || charKind == 5 || (charKind == 2 && !allowCommas)) {
                    break;
                }
                i++;
            }
        }
        if (i < item.length()) {
            StringBuffer newItem = new StringBuffer(item.length() + 2);
            int splitPoint = 0;
            while (splitPoint <= i && classifyCharacter(item.charAt(i)) != 4) {
                splitPoint++;
            }
            newItem.append(openQuote).append(item.substring(0, splitPoint));
            for (int charOffset = splitPoint; charOffset < item.length(); charOffset++) {
                newItem.append(item.charAt(charOffset));
                if (classifyCharacter(item.charAt(charOffset)) == 4 && isSurroundingQuote(item.charAt(charOffset), openQuote, closeQuote)) {
                    newItem.append(item.charAt(charOffset));
                }
            }
            newItem.append(closeQuote);
            item = newItem.toString();
        }
        return item;
    }

    private static boolean isSurroundingQuote(char ch2, char openQuote, char closeQuote) {
        return ch2 == openQuote || isClosingingQuote(ch2, openQuote, closeQuote);
    }

    private static boolean isClosingingQuote(char ch2, char openQuote, char closeQuote) {
        return ch2 == closeQuote || (openQuote == 12317 && ch2 == 12318) || ch2 == 12319;
    }

    static boolean moveOneProperty(XMPMetaImpl stdXMP, XMPMetaImpl extXMP, String schemaURI, String propName) throws XMPException {
        XMPNode propNode = null;
        XMPNode stdSchema = XMPNodeUtils.findSchemaNode(stdXMP.getRoot(), schemaURI, false);
        if (stdSchema != null) {
            propNode = XMPNodeUtils.findChildNode(stdSchema, propName, false);
        }
        if (propNode == null) {
            return false;
        }
        XMPNode extSchema = XMPNodeUtils.findSchemaNode(extXMP.getRoot(), schemaURI, true);
        propNode.setParent(extSchema);
        extSchema.setImplicit(false);
        extSchema.addChild(propNode);
        stdSchema.removeChild(propNode);
        if (!stdSchema.hasChildren()) {
            XMPNode xmpTree = stdSchema.getParent();
            xmpTree.removeChild(stdSchema);
            return true;
        }
        return true;
    }

    static int estimateSizeForJPEG(XMPNode xmpNode) {
        int estSize;
        int estSize2 = 0;
        int nameSize = xmpNode.getName().length();
        boolean includeName = !xmpNode.getOptions().isArray();
        if (xmpNode.getOptions().isSimple()) {
            if (includeName) {
                estSize2 = 0 + nameSize + 3;
            }
            estSize = estSize2 + xmpNode.getValue().length();
        } else if (xmpNode.getOptions().isArray()) {
            if (includeName) {
                estSize2 = 0 + (2 * nameSize) + 5;
            }
            int arraySize = xmpNode.getChildrenLength();
            estSize = estSize2 + 19 + (arraySize * 17);
            for (int i = 1; i <= arraySize; i++) {
                estSize += estimateSizeForJPEG(xmpNode.getChild(i));
            }
        } else {
            if (includeName) {
                estSize2 = 0 + (2 * nameSize) + 5;
            }
            estSize = estSize2 + 25;
            int fieldCount = xmpNode.getChildrenLength();
            for (int i2 = 1; i2 <= fieldCount; i2++) {
                estSize += estimateSizeForJPEG(xmpNode.getChild(i2));
            }
        }
        return estSize;
    }

    private static void putObjectsInMultiMap(Map<Integer, List<List<String>>> multiMap, Integer key, List<String> stringPair) {
        if (multiMap == null) {
            return;
        }
        List<List<String>> tempList = multiMap.get(key);
        if (tempList == null) {
            tempList = new ArrayList();
            multiMap.put(key, tempList);
        }
        tempList.add(stringPair);
    }

    private static List<String> getBiggestEntryInMultiMap(Map<Integer, List<List<String>>> multiMap) {
        if (multiMap == null || multiMap.isEmpty()) {
            return null;
        }
        List<List<String>> myList = multiMap.get(((TreeMap) multiMap).lastKey());
        List<String> myList1 = myList.get(0);
        myList.remove(0);
        if (myList.isEmpty()) {
            multiMap.remove(((TreeMap) multiMap).lastKey());
        }
        return myList1;
    }

    static void createEstimatedSizeMap(XMPMetaImpl stdXMP, Map<Integer, List<List<String>>> propSizes) {
        for (int s = stdXMP.getRoot().getChildrenLength(); s > 0; s--) {
            XMPNode stdSchema = stdXMP.getRoot().getChild(s);
            for (int p = stdSchema.getChildrenLength(); p > 0; p--) {
                XMPNode stdProp = stdSchema.getChild(p);
                if (!stdSchema.getName().equals(XMPConst.NS_XMP_NOTE) || !stdProp.getName().equals("xmpNote:HasExtendedXMP")) {
                    int propSize = estimateSizeForJPEG(stdProp);
                    List<String> namePair = new ArrayList<>();
                    namePair.add(stdSchema.getName());
                    namePair.add(stdProp.getName());
                    putObjectsInMultiMap(propSizes, Integer.valueOf(propSize), namePair);
                }
            }
        }
    }

    static int moveLargestProperty(XMPMetaImpl stdXMP, XMPMetaImpl extXMP, Map<Integer, List<List<String>>> propSizes) throws XMPException {
        if (!$assertionsDisabled && propSizes.isEmpty()) {
            throw new AssertionError();
        }
        int propSize = ((Integer) ((TreeMap) propSizes).lastKey()).intValue();
        List<String> tempList = getBiggestEntryInMultiMap(propSizes);
        String schemaURI = tempList.get(0);
        String propName = tempList.get(1);
        boolean moved = moveOneProperty(stdXMP, extXMP, schemaURI, propName);
        if ($assertionsDisabled || moved) {
            return propSize;
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x01d0, code lost:
    
        r16 = com.adobe.internal.xmp.XMPMetaFactory.serializeToString(r0, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void packageForJPEG(com.adobe.internal.xmp.XMPMeta r8, java.lang.StringBuilder r9, java.lang.StringBuilder r10, java.lang.StringBuilder r11) throws java.security.NoSuchAlgorithmException, com.adobe.internal.xmp.XMPException {
        /*
            Method dump skipped, instructions count: 753
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.internal.xmp.impl.XMPUtilsImpl.packageForJPEG(com.adobe.internal.xmp.XMPMeta, java.lang.StringBuilder, java.lang.StringBuilder, java.lang.StringBuilder):void");
    }

    public static void mergeFromJPEG(XMPMeta fullXMP, XMPMeta extendedXMP) throws XMPException {
        TemplateOptions flags = new TemplateOptions(48);
        applyTemplate((XMPMetaImpl) fullXMP, (XMPMetaImpl) extendedXMP, flags);
        fullXMP.deleteProperty(XMPConst.NS_XMP_NOTE, "HasExtendedXMP");
    }

    public static void applyTemplate(XMPMeta OrigXMP, XMPMeta tempXMP, TemplateOptions actions) throws XMPException {
        XMPMetaImpl workingXMP = (XMPMetaImpl) OrigXMP;
        XMPMetaImpl templateXMP = (XMPMetaImpl) tempXMP;
        boolean doClear = (actions.getOptions() & 2) != 0;
        boolean doAdd = (actions.getOptions() & 64) != 0;
        boolean doReplace = (actions.getOptions() & 16) != 0;
        boolean deleteEmpty = (actions.getOptions() & 128) != 0;
        boolean doReplace2 = doReplace | deleteEmpty;
        boolean deleteEmpty2 = deleteEmpty & (!doClear);
        boolean doAll = (actions.getOptions() & 32) != 0;
        if (doClear) {
            for (int schemaOrdinal = workingXMP.getRoot().getChildrenLength(); schemaOrdinal > 0; schemaOrdinal--) {
                XMPNode workingSchema = workingXMP.getRoot().getChild(schemaOrdinal);
                XMPNode templateSchema = XMPNodeUtils.findSchemaNode(templateXMP.getRoot(), workingSchema.getName(), false);
                if (templateSchema == null) {
                    if (doAll) {
                        workingSchema.removeChildren();
                    } else {
                        for (int propOrdinal = workingSchema.getChildrenLength(); propOrdinal > 0; propOrdinal--) {
                            if (!Utils.isInternalProperty(workingSchema.getName(), workingSchema.getChild(propOrdinal).getName())) {
                                workingSchema.removeChild(propOrdinal);
                            }
                        }
                    }
                } else {
                    for (int propOrdinal2 = workingSchema.getChildrenLength(); propOrdinal2 > 0; propOrdinal2--) {
                        XMPNode workingProp = workingSchema.getChild(propOrdinal2);
                        if ((doAll || !Utils.isInternalProperty(workingSchema.getName(), workingProp.getName())) && XMPNodeUtils.findChildNode(templateSchema, workingProp.getName(), false) == null) {
                            workingSchema.removeChild(propOrdinal2);
                        }
                    }
                }
                if (!workingSchema.hasChildren()) {
                    workingXMP.getRoot().removeChild(schemaOrdinal);
                }
            }
        }
        if (doAdd | doReplace2) {
            int schemaLim = templateXMP.getRoot().getChildrenLength();
            for (int schemaNum = 0; schemaNum < schemaLim; schemaNum++) {
                XMPNode templateSchema2 = templateXMP.getRoot().getChild(schemaNum + 1);
                XMPNode workingSchema2 = XMPNodeUtils.findSchemaNode(workingXMP.getRoot(), templateSchema2.getName(), false);
                if (workingSchema2 == null) {
                    workingSchema2 = new XMPNode(templateSchema2.getName(), templateSchema2.getValue(), new PropertyOptions(Integer.MIN_VALUE));
                    workingXMP.getRoot().addChild(workingSchema2);
                    workingSchema2.setParent(workingXMP.getRoot());
                }
                int propLim = templateSchema2.getChildrenLength();
                for (int propNum = 1; propNum <= propLim; propNum++) {
                    XMPNode templateProp = templateSchema2.getChild(propNum);
                    if (doAll || !Utils.isInternalProperty(templateSchema2.getName(), templateProp.getName())) {
                        appendSubtree(workingXMP, templateProp, workingSchema2, doAdd, doReplace2, deleteEmpty2);
                    }
                }
                if (!workingSchema2.hasChildren()) {
                    workingXMP.getRoot().removeChild(workingSchema2);
                }
            }
        }
    }
}
