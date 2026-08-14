package com.xiaomi.push.service;

/* JADX INFO: renamed from: com.xiaomi.push.service.ba */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC24467ba {

    /* JADX INFO: renamed from: A */
    public static String f77984A = "ext_pkg_name";

    /* JADX INFO: renamed from: B */
    public static String f77985B = "ext_notify_id";

    /* JADX INFO: renamed from: C */
    public static String f77986C = "ext_clicked_button";

    /* JADX INFO: renamed from: D */
    public static String f77987D = "ext_notify_type";

    /* JADX INFO: renamed from: E */
    public static String f77988E = "ext_session";

    /* JADX INFO: renamed from: F */
    public static String f77989F = "sig";

    /* JADX INFO: renamed from: G */
    public static String f77990G = "ext_notify_title";

    /* JADX INFO: renamed from: H */
    public static String f77991H = "ext_notify_description";

    /* JADX INFO: renamed from: I */
    public static String f77992I = "ext_messenger";

    /* JADX INFO: renamed from: J */
    public static String f77993J = "title";

    /* JADX INFO: renamed from: K */
    public static String f77994K = "description";

    /* JADX INFO: renamed from: L */
    public static String f77995L = "notifyId";

    /* JADX INFO: renamed from: a */
    public static String f77996a = "1";

    /* JADX INFO: renamed from: b */
    public static String f77997b = "2";

    /* JADX INFO: renamed from: c */
    public static String f77998c = "3";

    /* JADX INFO: renamed from: d */
    public static String f77999d = "com.xiaomi.push.OPEN_CHANNEL";

    /* JADX INFO: renamed from: e */
    public static String f78000e = "com.xiaomi.push.SEND_MESSAGE";

    /* JADX INFO: renamed from: f */
    public static String f78001f = "com.xiaomi.push.SEND_IQ";

    /* JADX INFO: renamed from: g */
    public static String f78002g = "com.xiaomi.push.BATCH_SEND_MESSAGE";

    /* JADX INFO: renamed from: h */
    public static String f78003h = "com.xiaomi.push.SEND_PRES";

    /* JADX INFO: renamed from: i */
    public static String f78004i = "com.xiaomi.push.CLOSE_CHANNEL";

    /* JADX INFO: renamed from: j */
    public static String f78005j = "com.xiaomi.push.FORCE_RECONN";

    /* JADX INFO: renamed from: k */
    public static String f78006k = "com.xiaomi.push.RESET_CONN";

    /* JADX INFO: renamed from: l */
    public static String f78007l = "com.xiaomi.push.UPDATE_CHANNEL_INFO";

    /* JADX INFO: renamed from: o */
    public static String f78008o = "com.xiaomi.push.PING_TIMER";

    /* JADX INFO: renamed from: p */
    public static String f78009p = "ext_user_id";

    /* JADX INFO: renamed from: q */
    public static String f78010q = "ext_user_server";

    /* JADX INFO: renamed from: r */
    public static String f78011r = "ext_user_res";

    /* JADX INFO: renamed from: s */
    public static String f78012s = "ext_chid";

    /* JADX INFO: renamed from: u */
    public static String f78013u = "ext_token";

    /* JADX INFO: renamed from: v */
    public static String f78014v = "ext_auth_method";

    /* JADX INFO: renamed from: w */
    public static String f78015w = "ext_security";

    /* JADX INFO: renamed from: x */
    public static String f78016x = "ext_kick";

    /* JADX INFO: renamed from: y */
    public static String f78017y = "ext_client_attr";

    /* JADX INFO: renamed from: z */
    public static String f78018z = "ext_cloud_attr";

    /* JADX INFO: renamed from: a */
    public static String m86156a(int i) {
        switch (i) {
            case 0:
                return "ERROR_OK";
            case 1:
                return "ERROR_SERVICE_NOT_INSTALLED";
            case 2:
                return "ERROR_NETWORK_NOT_AVAILABLE";
            case 3:
                return "ERROR_NETWORK_FAILED";
            case 4:
                return "ERROR_ACCESS_DENIED";
            case 5:
                return "ERROR_AUTH_FAILED";
            case 6:
                return "ERROR_MULTI_LOGIN";
            case 7:
                return "ERROR_SERVER_ERROR";
            case 8:
                return "ERROR_RECEIVE_TIMEOUT";
            case 9:
                return "ERROR_READ_ERROR";
            case 10:
                return "ERROR_SEND_ERROR";
            case 11:
                return "ERROR_RESET";
            case 12:
                return "ERROR_NO_CLIENT";
            case 13:
                return "ERROR_SERVER_STREAM";
            case 14:
                return "ERROR_THREAD_BLOCK";
            case 15:
                return "ERROR_SERVICE_DESTROY";
            case 16:
                return "ERROR_SESSION_CHANGED";
            case 17:
                return "ERROR_READ_TIMEOUT";
            case 18:
                return "ERROR_CONNECTIING_TIMEOUT";
            case 19:
                return "ERROR_USER_BLOCKED";
            case 20:
                return "ERROR_REDIRECT";
            case 21:
                return "ERROR_BIND_TIMEOUT";
            case 22:
                return "ERROR_PING_TIMEOUT";
            default:
                return String.valueOf(i);
        }
    }
}
