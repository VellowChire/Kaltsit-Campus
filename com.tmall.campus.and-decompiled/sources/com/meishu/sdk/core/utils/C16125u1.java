package com.meishu.sdk.core.utils;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.u1 */
/* JADX INFO: compiled from: VivoDeviceUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16125u1 {
    /* JADX INFO: renamed from: a */
    public static String m71988a() {
        try {
            if (C16135y0.f60366n == null && m71992d()) {
                String strM71991c = m71991c();
                C16135y0.f60366n = strM71991c;
                if (TextUtils.isEmpty(strM71991c)) {
                    C16135y0.f60366n = C16080f1.m71888a("romVersionVivo", null);
                } else {
                    C16080f1.m71889b("romVersionVivo", C16135y0.f60366n);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return C16135y0.f60366n;
    }

    /* JADX INFO: renamed from: b */
    public static String m71990b() {
        String str;
        try {
            String strM71989a = m71989a("ro.vivo.internet.name", "unknown");
            if (!TextUtils.isEmpty(strM71989a) && !"unknown".equals(strM71989a)) {
                if (strM71989a.toLowerCase().contains("vivo")) {
                    return strM71989a;
                }
                return "vivo " + strM71989a;
            }
            String strM71989a2 = m71989a("ro.vivo.market.name", "unknown");
            if ("unknown".equals(strM71989a2) || TextUtils.isEmpty(strM71989a2)) {
                str = Build.MODEL;
            } else {
                if (strM71989a2.toLowerCase().contains("vivo")) {
                    return strM71989a2;
                }
                str = "vivo " + strM71989a2;
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m71991c() throws Throwable {
        BufferedReader bufferedReader;
        String line;
        String str = "";
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.vivo.os.name").getInputStream()), 1024);
            try {
                line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                }
                line = "";
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
        sb.append(line);
        try {
            BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.vivo.os.version").getInputStream()), 1024);
            try {
                String line2 = bufferedReader3.readLine();
                bufferedReader3.close();
                try {
                    bufferedReader3.close();
                } catch (Exception unused6) {
                }
                str = line2;
            } catch (Exception unused7) {
                bufferedReader2 = bufferedReader3;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception unused8) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader2 = bufferedReader3;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception unused9) {
                    }
                }
                throw th;
            }
        } catch (Exception unused10) {
        } catch (Throwable th4) {
            th = th4;
        }
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m71992d() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase().contains("bbk") || str.toLowerCase().startsWith("vivo");
    }

    /* JADX INFO: renamed from: a */
    public static String m71989a(String str, String str2) {
        String str3;
        try {
            str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Throwable th) {
            th.printStackTrace();
            str3 = str2;
        }
        return (str3 == null || str3.length() == 0) ? str2 : str3;
    }
}
