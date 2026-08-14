package org.spongy.crypto.tls;

import com.alibaba.wireless.security.SecExceptionCode;

/* JADX INFO: loaded from: classes8.dex */
public class AlertDescription {
    public static String getName(short s) {
        if (s == 0) {
            return "close_notify";
        }
        if (s == 10) {
            return "unexpected_message";
        }
        if (s == 30) {
            return "decompression_failure";
        }
        if (s == 60) {
            return "export_restriction";
        }
        if (s == 80) {
            return "internal_error";
        }
        if (s == 86) {
            return "inappropriate_fallback";
        }
        if (s == 90) {
            return "user_canceled";
        }
        if (s == 100) {
            return "no_renegotiation";
        }
        if (s == 70) {
            return "protocol_version";
        }
        if (s != 71) {
            switch (s) {
                case 20:
                    return "bad_record_mac";
                case 21:
                    return "decryption_failed";
                case 22:
                    return "record_overflow";
                default:
                    switch (s) {
                        case 40:
                            return "handshake_failure";
                        case 41:
                            return "no_certificate";
                        case 42:
                            return "bad_certificate";
                        case 43:
                            return "unsupported_certificate";
                        case 44:
                            return "certificate_revoked";
                        case 45:
                            return "certificate_expired";
                        case 46:
                            return "certificate_unknown";
                        case 47:
                            return "illegal_parameter";
                        case 48:
                            return "unknown_ca";
                        case 49:
                            return "access_denied";
                        case 50:
                            return "decode_error";
                        case 51:
                            return "decrypt_error";
                        default:
                            switch (s) {
                                case 110:
                                    return "unsupported_extension";
                                case 111:
                                    return "certificate_unobtainable";
                                case 112:
                                    return "unrecognized_name";
                                case 113:
                                    return "bad_certificate_status_response";
                                case 114:
                                    return "bad_certificate_hash_value";
                                case SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED /* 115 */:
                                    return "unknown_psk_identity";
                                default:
                                    return "UNKNOWN";
                            }
                    }
            }
        }
        return "insufficient_security";
    }

    public static String getText(short s) {
        return getName(s) + "(" + ((int) s) + ")";
    }
}
