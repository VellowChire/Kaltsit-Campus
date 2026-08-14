package com.byazt.p356et;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.mobads.sdk.internal.C5750cb;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: renamed from: com.byazt.et.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 581, 63})
public class C7695a {
    /* JADX INFO: renamed from: vf */
    public static String m33339vf(int i) {
        if (i == 449) {
            return "Retry With";
        }
        if (i == 451) {
            return "Unavailable For Legal Reasons";
        }
        if (i == 600) {
            return "Unparseable Response Headers";
        }
        if (i == 509) {
            return "Bandwidth Limit Exceeded";
        }
        if (i != 510) {
            switch (i) {
                case 100:
                    return "Continue";
                case 101:
                    return "Switching Protocols";
                case 102:
                    return "Processing";
                default:
                    switch (i) {
                        case 200:
                            return C5750cb.f21390k;
                        case 201:
                            return "Created";
                        case 202:
                            return "Accepted";
                        case 203:
                            return "Non-Authoritative Information";
                        case 204:
                            return "No Content";
                        case 205:
                            return "Reset Content";
                        case 206:
                            return "Partial Content";
                        case 207:
                            return "Multi-Status";
                        default:
                            switch (i) {
                                case 300:
                                    return "Multiple Choices";
                                case 301:
                                    return "Moved Permanently";
                                case 302:
                                    return "Move Temporarily";
                                case 303:
                                    return "See Other";
                                case 304:
                                    return "Not Modified";
                                case 305:
                                    return "Use Proxy";
                                case 306:
                                    return "Switch Proxy";
                                case 307:
                                    return "Temporary Redirect";
                                default:
                                    switch (i) {
                                        case 400:
                                            return "Bad Request";
                                        case 401:
                                            return "Unauthorized";
                                        case 402:
                                            return "Payment Required";
                                        case 403:
                                            return "Forbidden";
                                        case 404:
                                            return "Not Found";
                                        case 405:
                                            return "Method Not Allowed";
                                        case 406:
                                            return "Not Acceptable";
                                        case 407:
                                            return "Proxy Authentication Required";
                                        case 408:
                                            return "Request Timeout";
                                        case TTAdConstant.IMAGE_LIST_CODE /* 409 */:
                                            return "Conflict";
                                        case TTAdConstant.IMAGE_LIST_SIZE_CODE /* 410 */:
                                            return "Gone";
                                        case TTAdConstant.IMAGE_CODE /* 411 */:
                                            return "Length Required";
                                        case TTAdConstant.IMAGE_URL_CODE /* 412 */:
                                            return "Precondition Failed";
                                        case TTAdConstant.VIDEO_INFO_CODE /* 413 */:
                                            return "Request Entity Too Large";
                                        case TTAdConstant.VIDEO_URL_CODE /* 414 */:
                                            return "Request-URI Too Long";
                                        case TTAdConstant.VIDEO_COVER_URL_CODE /* 415 */:
                                            return "Unsupported Media Type";
                                        case 416:
                                            return "Requested Range Not Satisfiable";
                                        case 417:
                                            return "Expectation Failed";
                                        case TTAdConstant.DEEPLINK_FALL_BACK_CODE /* 418 */:
                                            return "I'm a teapot";
                                        default:
                                            switch (i) {
                                                case 421:
                                                    return "Too Many Connections";
                                                case 422:
                                                    return "Unprocessable Entity";
                                                case 423:
                                                    return "Locked";
                                                case TypedValues.CycleType.TYPE_WAVE_OFFSET /* 424 */:
                                                    return "Failed Dependency";
                                                case TypedValues.CycleType.TYPE_WAVE_PHASE /* 425 */:
                                                    return "Unordered Collection";
                                                case 426:
                                                    return "Upgrade Required";
                                                default:
                                                    switch (i) {
                                                        case 500:
                                                            return "Internal Server Error";
                                                        case 501:
                                                            return "Not Implemented";
                                                        case 502:
                                                            return "Bad Gateway";
                                                        case 503:
                                                            return "Service Unavailable";
                                                        case 504:
                                                            return "Gateway Timeout";
                                                        case 505:
                                                            return "HTTP Version Not Supported";
                                                        case 506:
                                                            return "Variant Also Negotiates";
                                                        case TypedValues.PositionType.TYPE_PERCENT_Y /* 507 */:
                                                            return "Insufficient Storage";
                                                        default:
                                                            return "";
                                                    }
                                            }
                                    }
                            }
                    }
            }
        }
        return "Not Extended";
    }
}
