package org.springframework.expression.spel;

import com.drew.metadata.exif.makernotes.LeicaType5MakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusCameraSettingsMakernoteDirectory;
import com.drew.metadata.photoshop.PhotoshopDirectory;
import java.text.MessageFormat;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-expression-5.3.23.jar:org/springframework/expression/spel/SpelMessage.class */
public enum SpelMessage {
    TYPE_CONVERSION_ERROR(Kind.ERROR, PhotoshopDirectory.TAG_MAC_PRINT_INFO, "Type conversion problem, cannot convert from {0} to {1}"),
    CONSTRUCTOR_NOT_FOUND(Kind.ERROR, PhotoshopDirectory.TAG_XML, "Constructor call: No suitable constructor found on type {0} for arguments {1}"),
    CONSTRUCTOR_INVOCATION_PROBLEM(Kind.ERROR, PhotoshopDirectory.TAG_INDEXED_COLOR_TABLE, "A problem occurred whilst attempting to construct an object of type ''{0}'' using arguments ''{1}''"),
    METHOD_NOT_FOUND(Kind.ERROR, 1004, "Method call: Method {0} cannot be found on type {1}"),
    TYPE_NOT_FOUND(Kind.ERROR, 1005, "Type cannot be found ''{0}''"),
    FUNCTION_NOT_DEFINED(Kind.ERROR, PhotoshopDirectory.TAG_ALPHA_CHANNELS, "Function ''{0}'' could not be found"),
    PROPERTY_OR_FIELD_NOT_READABLE_ON_NULL(Kind.ERROR, PhotoshopDirectory.TAG_DISPLAY_INFO_OBSOLETE, "Property or field ''{0}'' cannot be found on null"),
    PROPERTY_OR_FIELD_NOT_READABLE(Kind.ERROR, PhotoshopDirectory.TAG_CAPTION, "Property or field ''{0}'' cannot be found on object of type ''{1}'' - maybe not public or not valid?"),
    PROPERTY_OR_FIELD_NOT_WRITABLE_ON_NULL(Kind.ERROR, PhotoshopDirectory.TAG_BORDER_INFORMATION, "Property or field ''{0}'' cannot be set on null"),
    PROPERTY_OR_FIELD_NOT_WRITABLE(Kind.ERROR, 1010, "Property or field ''{0}'' cannot be set on object of type ''{1}'' - maybe not public or not writable?"),
    METHOD_CALL_ON_NULL_OBJECT_NOT_ALLOWED(Kind.ERROR, PhotoshopDirectory.TAG_PRINT_FLAGS, "Method call: Attempted to call method {0} on null context object"),
    CANNOT_INDEX_INTO_NULL_VALUE(Kind.ERROR, PhotoshopDirectory.TAG_GRAYSCALE_AND_MULTICHANNEL_HALFTONING_INFORMATION, "Cannot index into a null value"),
    NOT_COMPARABLE(Kind.ERROR, PhotoshopDirectory.TAG_COLOR_HALFTONING_INFORMATION, "Cannot compare instances of {0} and {1}"),
    INCORRECT_NUMBER_OF_ARGUMENTS_TO_FUNCTION(Kind.ERROR, PhotoshopDirectory.TAG_DUOTONE_HALFTONING_INFORMATION, "Incorrect number of arguments for function, {0} supplied but function takes {1}"),
    INVALID_TYPE_FOR_SELECTION(Kind.ERROR, PhotoshopDirectory.TAG_GRAYSCALE_AND_MULTICHANNEL_TRANSFER_FUNCTION, "Cannot perform selection on input data of type ''{0}''"),
    RESULT_OF_SELECTION_CRITERIA_IS_NOT_BOOLEAN(Kind.ERROR, PhotoshopDirectory.TAG_COLOR_TRANSFER_FUNCTIONS, "Result of selection criteria is not boolean"),
    BETWEEN_RIGHT_OPERAND_MUST_BE_TWO_ELEMENT_LIST(Kind.ERROR, PhotoshopDirectory.TAG_DUOTONE_TRANSFER_FUNCTIONS, "Right operand for the 'between' operator has to be a two-element list"),
    INVALID_PATTERN(Kind.ERROR, PhotoshopDirectory.TAG_DUOTONE_IMAGE_INFORMATION, "Pattern is not valid ''{0}''"),
    PROJECTION_NOT_SUPPORTED_ON_TYPE(Kind.ERROR, PhotoshopDirectory.TAG_EFFECTIVE_BLACK_AND_WHITE_VALUES, "Projection is not supported on the type ''{0}''"),
    ARGLIST_SHOULD_NOT_BE_EVALUATED(Kind.ERROR, 1020, "The argument list of a lambda expression should never have getValue() called upon it"),
    EXCEPTION_DURING_PROPERTY_READ(Kind.ERROR, PhotoshopDirectory.TAG_EPS_OPTIONS, "A problem occurred whilst attempting to access the property ''{0}'': ''{1}''"),
    FUNCTION_REFERENCE_CANNOT_BE_INVOKED(Kind.ERROR, PhotoshopDirectory.TAG_QUICK_MASK_INFORMATION, "The function ''{0}'' mapped to an object of type ''{1}'' which cannot be invoked"),
    EXCEPTION_DURING_FUNCTION_CALL(Kind.ERROR, 1023, "A problem occurred whilst attempting to invoke the function ''{0}'': ''{1}''"),
    ARRAY_INDEX_OUT_OF_BOUNDS(Kind.ERROR, 1024, "The array has ''{0}'' elements, index ''{1}'' is invalid"),
    COLLECTION_INDEX_OUT_OF_BOUNDS(Kind.ERROR, OlympusCameraSettingsMakernoteDirectory.TagFlashExposureComp, "The collection has ''{0}'' elements, index ''{1}'' is invalid"),
    STRING_INDEX_OUT_OF_BOUNDS(Kind.ERROR, PhotoshopDirectory.TAG_LAYERS_GROUP_INFORMATION, "The string has ''{0}'' characters, index ''{1}'' is invalid"),
    INDEXING_NOT_SUPPORTED_FOR_TYPE(Kind.ERROR, 1027, "Indexing into type ''{0}'' is not supported"),
    INSTANCEOF_OPERATOR_NEEDS_CLASS_OPERAND(Kind.ERROR, 1028, "The operator 'instanceof' needs the right operand to be a class, not a ''{0}''"),
    EXCEPTION_DURING_METHOD_INVOCATION(Kind.ERROR, 1029, "A problem occurred when trying to execute method ''{0}'' on object of type ''{1}'': ''{2}''"),
    OPERATOR_NOT_SUPPORTED_BETWEEN_TYPES(Kind.ERROR, 1030, "The operator ''{0}'' is not supported between objects of type ''{1}'' and ''{2}''"),
    PROBLEM_LOCATING_METHOD(Kind.ERROR, LeicaType5MakernoteDirectory.TagOriginalFileName, "Problem locating method {0} on type {1}"),
    SETVALUE_NOT_SUPPORTED(Kind.ERROR, 1032, "setValue(ExpressionState, Object) not supported for ''{0}''"),
    MULTIPLE_POSSIBLE_METHODS(Kind.ERROR, 1033, "Method call of ''{0}'' is ambiguous, supported type conversions allow multiple variants to match"),
    EXCEPTION_DURING_PROPERTY_WRITE(Kind.ERROR, PhotoshopDirectory.TAG_COPYRIGHT, "A problem occurred whilst attempting to set the property ''{0}'': {1}"),
    NOT_AN_INTEGER(Kind.ERROR, PhotoshopDirectory.TAG_URL, "The value ''{0}'' cannot be parsed as an int"),
    NOT_A_LONG(Kind.ERROR, PhotoshopDirectory.TAG_THUMBNAIL, "The value ''{0}'' cannot be parsed as a long"),
    INVALID_FIRST_OPERAND_FOR_MATCHES_OPERATOR(Kind.ERROR, 1037, "First operand to matches operator must be a string. ''{0}'' is not"),
    INVALID_SECOND_OPERAND_FOR_MATCHES_OPERATOR(Kind.ERROR, 1038, "Second operand to matches operator must be a string. ''{0}'' is not"),
    FUNCTION_MUST_BE_STATIC(Kind.ERROR, PhotoshopDirectory.TAG_ICC_PROFILE_BYTES, "Only static methods can be called via function references. The method ''{0}'' referred to by name ''{1}'' is not static."),
    NOT_A_REAL(Kind.ERROR, 1040, "The value ''{0}'' cannot be parsed as a double"),
    MORE_INPUT(Kind.ERROR, PhotoshopDirectory.TAG_ICC_UNTAGGED_PROFILE, "After parsing a valid expression, there is still more data in the expression: ''{0}''"),
    RIGHT_OPERAND_PROBLEM(Kind.ERROR, 1042, "Problem parsing right operand"),
    NOT_EXPECTED_TOKEN(Kind.ERROR, 1043, "Unexpected token. Expected ''{0}'' but was ''{1}''"),
    OOD(Kind.ERROR, PhotoshopDirectory.TAG_SEED_NUMBER, "Unexpectedly ran out of input"),
    NON_TERMINATING_DOUBLE_QUOTED_STRING(Kind.ERROR, PhotoshopDirectory.TAG_UNICODE_ALPHA_NAMES, "Cannot find terminating \" for string"),
    NON_TERMINATING_QUOTED_STRING(Kind.ERROR, PhotoshopDirectory.TAG_INDEXED_COLOR_TABLE_COUNT, "Cannot find terminating '' for string"),
    MISSING_LEADING_ZERO_FOR_NUMBER(Kind.ERROR, PhotoshopDirectory.TAG_TRANSPARENCY_INDEX, "A real number must be prefixed by zero, it cannot start with just ''.''"),
    REAL_CANNOT_BE_LONG(Kind.ERROR, 1048, "Real number cannot be suffixed with a long (L or l) suffix"),
    UNEXPECTED_DATA_AFTER_DOT(Kind.ERROR, PhotoshopDirectory.TAG_GLOBAL_ALTITUDE, "Unexpected data after ''.'': ''{0}''"),
    MISSING_CONSTRUCTOR_ARGS(Kind.ERROR, PhotoshopDirectory.TAG_SLICES, "The arguments '(...)' for the constructor call are missing"),
    RUN_OUT_OF_ARGUMENTS(Kind.ERROR, PhotoshopDirectory.TAG_WORKFLOW_URL, "Unexpectedly ran out of arguments"),
    UNABLE_TO_GROW_COLLECTION(Kind.ERROR, PhotoshopDirectory.TAG_JUMP_TO_XPEP, "Unable to grow collection"),
    UNABLE_TO_GROW_COLLECTION_UNKNOWN_ELEMENT_TYPE(Kind.ERROR, PhotoshopDirectory.TAG_ALPHA_IDENTIFIERS, "Unable to grow collection: unable to determine list element type"),
    UNABLE_TO_CREATE_LIST_FOR_INDEXING(Kind.ERROR, PhotoshopDirectory.TAG_URL_LIST, "Unable to dynamically create a List to replace a null value"),
    UNABLE_TO_CREATE_MAP_FOR_INDEXING(Kind.ERROR, 1055, "Unable to dynamically create a Map to replace a null value"),
    UNABLE_TO_DYNAMICALLY_CREATE_OBJECT(Kind.ERROR, 1056, "Unable to dynamically create instance of ''{0}'' to replace a null value"),
    NO_BEAN_RESOLVER_REGISTERED(Kind.ERROR, PhotoshopDirectory.TAG_VERSION, "No bean resolver registered in the context to resolve access to bean ''{0}''"),
    EXCEPTION_DURING_BEAN_RESOLUTION(Kind.ERROR, PhotoshopDirectory.TAG_EXIF_DATA_1, "A problem occurred when trying to resolve bean ''{0}'':''{1}''"),
    INVALID_BEAN_REFERENCE(Kind.ERROR, PhotoshopDirectory.TAG_EXIF_DATA_3, "@ or & can only be followed by an identifier or a quoted name"),
    TYPE_NAME_EXPECTED_FOR_ARRAY_CONSTRUCTION(Kind.ERROR, PhotoshopDirectory.TAG_XMP_DATA, "Expected the type of the new array to be specified as a String but found ''{0}''"),
    INCORRECT_ELEMENT_TYPE_FOR_ARRAY(Kind.ERROR, PhotoshopDirectory.TAG_CAPTION_DIGEST, "The array of type ''{0}'' cannot have an element of type ''{1}'' inserted"),
    MULTIDIM_ARRAY_INITIALIZER_NOT_SUPPORTED(Kind.ERROR, PhotoshopDirectory.TAG_PRINT_SCALE, "Using an initializer to build a multi-dimensional array is not currently supported"),
    MISSING_ARRAY_DIMENSION(Kind.ERROR, 1063, "A required array dimension has not been specified"),
    INITIALIZER_LENGTH_INCORRECT(Kind.ERROR, PhotoshopDirectory.TAG_PIXEL_ASPECT_RATIO, "Array initializer size does not match array dimensions"),
    UNEXPECTED_ESCAPE_CHAR(Kind.ERROR, PhotoshopDirectory.TAG_LAYER_COMPS, "Unexpected escape character"),
    OPERAND_NOT_INCREMENTABLE(Kind.ERROR, PhotoshopDirectory.TAG_ALTERNATE_DUOTONE_COLORS, "The expression component ''{0}'' does not support increment"),
    OPERAND_NOT_DECREMENTABLE(Kind.ERROR, PhotoshopDirectory.TAG_ALTERNATE_SPOT_COLORS, "The expression component ''{0}'' does not support decrement"),
    NOT_ASSIGNABLE(Kind.ERROR, 1068, "The expression component ''{0}'' is not assignable"),
    MISSING_CHARACTER(Kind.ERROR, PhotoshopDirectory.TAG_LAYER_SELECTION_IDS, "Missing expected character ''{0}''"),
    LEFT_OPERAND_PROBLEM(Kind.ERROR, PhotoshopDirectory.TAG_HDR_TONING_INFO, "Problem parsing left operand"),
    MISSING_SELECTION_EXPRESSION(Kind.ERROR, PhotoshopDirectory.TAG_PRINT_INFO, "A required selection expression has not been specified"),
    EXCEPTION_RUNNING_COMPILED_EXPRESSION(Kind.ERROR, PhotoshopDirectory.TAG_LAYER_GROUPS_ENABLED_ID, "An exception occurred whilst evaluating a compiled expression"),
    FLAWED_PATTERN(Kind.ERROR, PhotoshopDirectory.TAG_COLOR_SAMPLERS, "Failed to efficiently evaluate pattern ''{0}'': consider redesigning it"),
    EXCEPTION_COMPILING_EXPRESSION(Kind.ERROR, PhotoshopDirectory.TAG_MEASUREMENT_SCALE, "An exception occurred while compiling an expression"),
    MAX_ARRAY_ELEMENTS_THRESHOLD_EXCEEDED(Kind.ERROR, PhotoshopDirectory.TAG_TIMELINE_INFORMATION, "Array declares too many elements, exceeding the threshold of ''{0}''");

    private final Kind kind;
    private final int code;
    private final String message;

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-expression-5.3.23.jar:org/springframework/expression/spel/SpelMessage$Kind.class */
    public enum Kind {
        INFO,
        WARNING,
        ERROR
    }

    SpelMessage(Kind kind, int code, String message) {
        this.kind = kind;
        this.code = code;
        this.message = message;
    }

    public String formatMessage(Object... inserts) {
        StringBuilder formattedMessage = new StringBuilder();
        formattedMessage.append("EL").append(this.code);
        switch (this.kind) {
            case ERROR:
                formattedMessage.append('E');
                break;
        }
        formattedMessage.append(": ");
        formattedMessage.append(MessageFormat.format(this.message, inserts));
        return formattedMessage.toString();
    }
}
