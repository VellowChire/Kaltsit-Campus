package com.alipay.apmobilesecuritysdk.p043e;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.sdk.p048m.p052b0.C3651a;
import com.alipay.sdk.p048m.p052b0.C3655e;
import com.alipay.sdk.p048m.p091y.C3797b;
import com.alipay.sdk.p048m.p092z.C3799a;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.UUID;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.e.h */
/* JADX INFO: loaded from: classes2.dex */
public class C3585h {

    /* JADX INFO: renamed from: a */
    public static String f4803a = "";

    /* JADX INFO: renamed from: a */
    public static long m2279a(Context context) {
        String strM2464a = C3651a.m2464a(context, "vkeyid_settings", "update_time_interval");
        if (!C3799a.m3149b(strM2464a)) {
            return 86400000L;
        }
        try {
            return Long.parseLong(strM2464a);
        } catch (Exception unused) {
            return 86400000L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m2280a(Context context, String str) {
        m2282a(context, "update_time_interval", str);
    }

    /* JADX INFO: renamed from: a */
    public static void m2281a(Context context, String str, long j) {
        C3651a.m2465a(context, "vkeyid_settings", "vkey_valid" + str, String.valueOf(j));
    }

    /* JADX INFO: renamed from: a */
    public static void m2282a(Context context, String str, String str2) {
        C3651a.m2465a(context, "vkeyid_settings", str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m2283a(Context context, boolean z) {
        m2282a(context, "log_switch", z ? "1" : "0");
    }

    /* JADX INFO: renamed from: b */
    public static String m2284b(Context context) {
        return C3651a.m2464a(context, "vkeyid_settings", "last_apdid_env");
    }

    /* JADX INFO: renamed from: b */
    public static void m2285b(Context context, String str) {
        m2282a(context, "last_machine_boot_time", str);
    }

    /* JADX INFO: renamed from: c */
    public static void m2286c(Context context, String str) {
        m2282a(context, "last_apdid_env", str);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2287c(Context context) {
        String strM2464a = C3651a.m2464a(context, "vkeyid_settings", "log_switch");
        return strM2464a != null && "1".equals(strM2464a);
    }

    /* JADX INFO: renamed from: d */
    public static String m2288d(Context context) {
        return C3651a.m2464a(context, "vkeyid_settings", "dynamic_key");
    }

    /* JADX INFO: renamed from: d */
    public static void m2289d(Context context, String str) {
        m2282a(context, "agent_switch", str);
    }

    /* JADX INFO: renamed from: e */
    public static String m2290e(Context context) {
        return C3651a.m2464a(context, "vkeyid_settings", "apse_degrade");
    }

    /* JADX INFO: renamed from: e */
    public static void m2291e(Context context, String str) {
        m2282a(context, "dynamic_key", str);
    }

    /* JADX INFO: renamed from: f */
    public static String m2292f(Context context) {
        String str;
        SharedPreferences.Editor editorEdit;
        synchronized (C3585h.class) {
            try {
                if (C3799a.m3146a(f4803a)) {
                    String strM2470a = C3655e.m2470a(context, "alipay_vkey_random", AtomString.ATOM_EXT_random, "");
                    f4803a = strM2470a;
                    if (C3799a.m3146a(strM2470a)) {
                        String strM3137a = C3797b.m3137a(UUID.randomUUID().toString());
                        f4803a = strM3137a;
                        if (strM3137a != null && (editorEdit = context.getSharedPreferences("alipay_vkey_random", 0).edit()) != null) {
                            editorEdit.putString(AtomString.ATOM_EXT_random, strM3137a);
                            editorEdit.commit();
                        }
                    }
                }
                str = f4803a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: f */
    public static void m2293f(Context context, String str) {
        m2282a(context, "webrtc_url", str);
    }

    /* JADX INFO: renamed from: g */
    public static void m2294g(Context context, String str) {
        m2282a(context, "apse_degrade", str);
    }

    /* JADX INFO: renamed from: h */
    public static long m2295h(Context context, String str) {
        try {
            String strM2464a = C3651a.m2464a(context, "vkeyid_settings", "vkey_valid" + str);
            if (C3799a.m3146a(strM2464a)) {
                return 0L;
            }
            return Long.parseLong(strM2464a);
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
