package com.byazt.p360f;

import android.content.Context;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.f.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 85, 71})
public class C7733dt {

    /* JADX INFO: renamed from: a */
    public static String f32987a;

    /* JADX INFO: renamed from: dt */
    public static String f32988dt;

    /* JADX INFO: renamed from: i */
    public static Boolean f32989i;

    /* JADX INFO: renamed from: t */
    public static String f32990t;

    /* JADX INFO: renamed from: vf */
    public static String f32991vf;

    /* JADX INFO: renamed from: vf */
    public static boolean m33776vf(Context context) {
        return context != null && m33770t(context) == 0 && m33768i();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33764a(Context context) {
        return context != null && m33766dt(context) == 0 && m33777w();
    }

    /* JADX INFO: renamed from: vf */
    public static String m33773vf() {
        if (f32991vf == null) {
            f32991vf = m33774vf("getApiVersion");
        }
        return f32991vf;
    }

    /* JADX INFO: renamed from: a */
    public static String m33763a() {
        if (f32987a == null) {
            f32987a = m33774vf("getVersion");
        }
        return f32987a;
    }

    /* JADX INFO: renamed from: t */
    public static String m33771t() {
        if (f32990t == null) {
            f32990t = m33774vf("getReleaseType");
        }
        return f32990t;
    }

    /* JADX INFO: renamed from: dt */
    public static String m33767dt() {
        if (f32988dt == null) {
            f32988dt = m33774vf("getBuildVersion");
        }
        return f32988dt;
    }

    /* JADX INFO: renamed from: t */
    public static int m33770t(Context context) {
        if (context == null) {
            return 1;
        }
        if (m33765a(m33763a(), m33773vf())) {
            return Settings.Secure.getInt(context.getContentResolver(), "pure_mode_state", 1) == 0 ? 0 : 1;
        }
        return Settings.Secure.getInt(context.getContentResolver(), "pure_mode_state", 0);
    }

    /* JADX INFO: renamed from: dt */
    public static int m33766dt(Context context) {
        return (context == null || Settings.Secure.getInt(context.getContentResolver(), "pure_enhanced_mode_state", 1) != 0) ? 1 : 0;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m33768i() {
        if (f32989i == null) {
            f32989i = Boolean.FALSE;
            try {
                f32989i = Boolean.valueOf("156".equals(m33775vf("ro.config.hw_optb", "0")) && "true".equals(m33775vf("hw_mc.pure_mode.enable", "false")));
            } catch (Exception unused) {
            }
        }
        return f32989i.booleanValue();
    }

    /* JADX INFO: renamed from: w */
    public static boolean m33777w() {
        return m33768i() && m33765a(m33763a(), m33773vf()) && m33772vf(Process.myUid()) == 0;
    }

    /* JADX INFO: renamed from: mj */
    public static String m33769mj() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return (String) cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m33775vf(String str, String str2) {
        try {
            Class<?> cls = Class.forName("com.huawei.android.os.SystemPropertiesEx");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "unknown");
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static int m33772vf(int i) {
        try {
            Class<?> cls = Class.forName("com.huawei.android.os.UserHandleEx");
            return ((Integer) cls.getMethod("getUserId", Integer.TYPE).invoke(cls, Integer.valueOf(i))).intValue();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return 1;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m33774vf(String str) {
        try {
            Class<?> cls = Class.forName("ohos.system.version.SystemVersion");
            return cls.getMethod(str, new Class[0]).invoke(cls, new Object[0]).toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m33765a(String str, String str2) {
        return !TextUtils.isEmpty(str2) && str.startsWith("3");
    }
}
