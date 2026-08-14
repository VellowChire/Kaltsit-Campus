package com.mobile.auth;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
class O00O00Oo {
    public static int O000000o(int i) {
        return O0OO0O.O000000o("sso_config_xf", "maxFailedLogTimes", i);
    }

    public static String O000000o(String str) {
        String strO000000o = O0OO0O.O000000o("sso_config_xf", "config_host", (String) null);
        return TextUtils.isEmpty(strO000000o) ? str : strO000000o;
    }

    public static boolean O000000o() {
        return System.currentTimeMillis() >= O0OO0O.O000000o("sso_config_xf", "client_valid", 0L);
    }

    public static boolean O000000o(boolean z) {
        return "1".equals(O0OO0O.O000000o("sso_config_xf", "CLOSE_IPV4_LIST", !z ? "0" : "1"));
    }

    public static int O00000Oo(int i) {
        return O0OO0O.O000000o("sso_config_xf", "pauseTime", i);
    }

    public static String O00000Oo(String str) {
        String strO000000o = O0OO0O.O000000o("sso_config_xf", "https_get_phone_scrip_host", (String) null);
        return TextUtils.isEmpty(strO000000o) ? str : strO000000o;
    }

    public static boolean O00000Oo(boolean z) {
        return "1".equals(O0OO0O.O000000o("sso_config_xf", "CLOSE_IPV6_LIST", !z ? "0" : "1"));
    }

    public static boolean O00000o(boolean z) {
        return O0OO0O.O000000o("sso_config_xf", "CLOSE_FRIEND_WAPKS", z ? "CU" : "").contains("CU");
    }

    public static String O00000o0(String str) {
        String strO000000o = O0OO0O.O000000o("sso_config_xf", "logHost", "");
        return TextUtils.isEmpty(strO000000o) ? str : strO000000o;
    }

    public static boolean O00000o0(boolean z) {
        String str = !z ? "0" : "1";
        return "1".equals(O0OO0O.O000000o("sso_config_xf", "CLOSE_M008_APPID_LIST", str)) || "1".equals(O0OO0O.O000000o("sso_config_xf", "CLOSE_M008_SDKVERSION_LIST", str));
    }

    public static boolean O00000oO(boolean z) {
        return O0OO0O.O000000o("sso_config_xf", "CLOSE_FRIEND_WAPKS", z ? "CT" : "").contains("CT");
    }

    public static boolean O00000oo(boolean z) {
        return "1".equals(O0OO0O.O000000o("sso_config_xf", "CLOSE_LOGS_VERSION", z ? "1" : "0"));
    }
}
