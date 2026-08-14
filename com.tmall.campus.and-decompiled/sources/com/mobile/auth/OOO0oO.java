package com.mobile.auth;

import com.mobile.auth.gatewayauth.ExceptionProcessor;

/* JADX INFO: loaded from: classes5.dex */
public final class OOO0oO {
    public static String O000000o = "123.125.99.31";
    public static int O00000Oo = 0;
    public static OO0O0OO O00000o = null;
    public static String O00000o0 = "0";
    private static String O00000oO = "";
    private static String O00000oo = "";
    private static String O0000O0o = "";
    private static int O0000OOo = 5;
    private static String O0000Oo = "";
    private static int O0000Oo0 = -1;
    private static String O0000OoO = "";
    private static String O0000Ooo = "";

    public static String O000000o() {
        try {
            return "https://" + oOo00.O00000o() + "/unicomAuth/android/v3.0/qc?";
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static void O000000o(int i) {
        try {
            O00000Oo = i;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static void O000000o(String str) {
        try {
            O00000o0 = str;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static boolean O000000o(String str, String str2) {
        try {
            OOO0OO0.O00000o0("\nhostname : " + str + "\nsubjectName : " + str2);
            if (str.endsWith(".10010.com") && O00000Oo(str2, "CN=10010.com")) {
                return true;
            }
            if (str.equals("auth.wosms.cn") && O00000Oo(str2, "CN=auth.wosms.cn")) {
                return true;
            }
            if (str.equals("msv6.wosms.cn") && O00000Oo(str2, "CN=msv6.wosms.cn")) {
                return true;
            }
            if (str.equals("ali.wosms.cn") && O00000Oo(str2, "CN=ali.wosms.cn")) {
                return true;
            }
            if (str.equals("test.wosms.cn") && O00000Oo(str2, "CN=test.wosms.cn")) {
                return true;
            }
            if (str.equals("m.zzx.cnklog.com") && O00000Oo(str2, "CN=m.zzx.cnklog.com")) {
                return true;
            }
            if (str.equals("id6.me") && O00000Oo(str2, "CN=*.id6.me")) {
                return true;
            }
            if (str.equals("cert.cmpassport.com")) {
                if (O00000Oo(str2, "CN=*.cmpassport.com")) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    public static String O00000Oo() {
        try {
            return O00000o0;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static void O00000Oo(int i) {
        try {
            O0000OOo = i;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static void O00000Oo(String str) {
        try {
            O00000oO = str;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    private static boolean O00000Oo(String str, String str2) {
        try {
            if (str.startsWith(str2)) {
                return true;
            }
            return str.endsWith(str2);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    public static String O00000o() {
        try {
            return O00000oo;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static void O00000o(String str) {
        try {
            OOO0OO0.O00000o0("APN:".concat(String.valueOf(str)));
            O0000O0o = str;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static String O00000o0() {
        try {
            return O00000oO;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static void O00000o0(int i) {
        try {
            O0000Oo0 = i;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static void O00000o0(String str) {
        try {
            O00000oo = str;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static String O00000oO() {
        try {
            String strO000000o = OO0Oo00.O000000o();
            O00000oo = strO000000o;
            return strO000000o;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static String O00000oO(String str) {
        try {
            if (!"cmnet".equals(str) && !"cmwap".equals(str)) {
                if (!"3gwap".equals(str) && !"uniwap".equals(str) && !"3gnet".equals(str) && !"uninet".equals(str)) {
                    if (!"ctnet".equals(str)) {
                        if (!"ctwap".equals(str)) {
                            return "0";
                        }
                    }
                    return "2";
                }
                return "3";
            }
            return "1";
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static String O00000oo() {
        try {
            return O0000O0o;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static void O00000oo(String str) {
        try {
            O0000Oo = str;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static int O0000O0o() {
        try {
            return O0000OOo;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return -1;
        }
    }

    public static int O0000OOo() {
        try {
            return O0000Oo0;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return -1;
        }
    }
}
