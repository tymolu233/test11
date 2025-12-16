package javax.websocket;

import com.drew.metadata.photoshop.PhotoshopDirectory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-websocket-9.0.68.jar:javax/websocket/CloseReason.class */
public class CloseReason {
    private final CloseCode closeCode;
    private final String reasonPhrase;

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-websocket-9.0.68.jar:javax/websocket/CloseReason$CloseCode.class */
    public interface CloseCode {
        int getCode();
    }

    public CloseReason(CloseCode closeCode, String reasonPhrase) {
        this.closeCode = closeCode;
        this.reasonPhrase = reasonPhrase;
    }

    public CloseCode getCloseCode() {
        return this.closeCode;
    }

    public String getReasonPhrase() {
        return this.reasonPhrase;
    }

    public String toString() {
        return "CloseReason: code [" + this.closeCode.getCode() + "], reason [" + this.reasonPhrase + "]";
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-websocket-9.0.68.jar:javax/websocket/CloseReason$CloseCodes.class */
    public enum CloseCodes implements CloseCode {
        NORMAL_CLOSURE(1000),
        GOING_AWAY(PhotoshopDirectory.TAG_MAC_PRINT_INFO),
        PROTOCOL_ERROR(PhotoshopDirectory.TAG_XML),
        CANNOT_ACCEPT(PhotoshopDirectory.TAG_INDEXED_COLOR_TABLE),
        RESERVED(1004),
        NO_STATUS_CODE(1005),
        CLOSED_ABNORMALLY(PhotoshopDirectory.TAG_ALPHA_CHANNELS),
        NOT_CONSISTENT(PhotoshopDirectory.TAG_DISPLAY_INFO_OBSOLETE),
        VIOLATED_POLICY(PhotoshopDirectory.TAG_CAPTION),
        TOO_BIG(PhotoshopDirectory.TAG_BORDER_INFORMATION),
        NO_EXTENSION(1010),
        UNEXPECTED_CONDITION(PhotoshopDirectory.TAG_PRINT_FLAGS),
        SERVICE_RESTART(PhotoshopDirectory.TAG_GRAYSCALE_AND_MULTICHANNEL_HALFTONING_INFORMATION),
        TRY_AGAIN_LATER(PhotoshopDirectory.TAG_COLOR_HALFTONING_INFORMATION),
        TLS_HANDSHAKE_FAILURE(PhotoshopDirectory.TAG_GRAYSCALE_AND_MULTICHANNEL_TRANSFER_FUNCTION);

        private int code;

        CloseCodes(int code) {
            this.code = code;
        }

        public static CloseCode getCloseCode(final int code) {
            if (code > 2999 && code < 5000) {
                return new CloseCode() { // from class: javax.websocket.CloseReason.CloseCodes.1
                    @Override // javax.websocket.CloseReason.CloseCode
                    public int getCode() {
                        return code;
                    }
                };
            }
            switch (code) {
                case 1000:
                    return NORMAL_CLOSURE;
                case PhotoshopDirectory.TAG_MAC_PRINT_INFO /* 1001 */:
                    return GOING_AWAY;
                case PhotoshopDirectory.TAG_XML /* 1002 */:
                    return PROTOCOL_ERROR;
                case PhotoshopDirectory.TAG_INDEXED_COLOR_TABLE /* 1003 */:
                    return CANNOT_ACCEPT;
                case 1004:
                    return RESERVED;
                case 1005:
                    return NO_STATUS_CODE;
                case PhotoshopDirectory.TAG_ALPHA_CHANNELS /* 1006 */:
                    return CLOSED_ABNORMALLY;
                case PhotoshopDirectory.TAG_DISPLAY_INFO_OBSOLETE /* 1007 */:
                    return NOT_CONSISTENT;
                case PhotoshopDirectory.TAG_CAPTION /* 1008 */:
                    return VIOLATED_POLICY;
                case PhotoshopDirectory.TAG_BORDER_INFORMATION /* 1009 */:
                    return TOO_BIG;
                case 1010:
                    return NO_EXTENSION;
                case PhotoshopDirectory.TAG_PRINT_FLAGS /* 1011 */:
                    return UNEXPECTED_CONDITION;
                case PhotoshopDirectory.TAG_GRAYSCALE_AND_MULTICHANNEL_HALFTONING_INFORMATION /* 1012 */:
                    return SERVICE_RESTART;
                case PhotoshopDirectory.TAG_COLOR_HALFTONING_INFORMATION /* 1013 */:
                    return TRY_AGAIN_LATER;
                case PhotoshopDirectory.TAG_DUOTONE_HALFTONING_INFORMATION /* 1014 */:
                default:
                    throw new IllegalArgumentException("Invalid close code: [" + code + "]");
                case PhotoshopDirectory.TAG_GRAYSCALE_AND_MULTICHANNEL_TRANSFER_FUNCTION /* 1015 */:
                    return TLS_HANDSHAKE_FAILURE;
            }
        }

        @Override // javax.websocket.CloseReason.CloseCode
        public int getCode() {
            return this.code;
        }
    }
}
