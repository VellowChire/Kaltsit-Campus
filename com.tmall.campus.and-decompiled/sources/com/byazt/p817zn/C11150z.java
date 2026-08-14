package com.byazt.p817zn;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.byazt.zn.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C11150z {

    /* JADX INFO: renamed from: a */
    public static String f51141a = null;

    /* JADX INFO: renamed from: dt */
    public static String f51142dt = null;

    /* JADX INFO: renamed from: i */
    public static String f51143i = null;

    /* JADX INFO: renamed from: mj */
    public static int f51144mj = 1;

    /* JADX INFO: renamed from: t */
    public static Boolean f51145t = null;

    /* JADX INFO: renamed from: vf */
    public static String f51146vf = null;

    /* JADX INFO: renamed from: w */
    public static Boolean f51147w = null;

    /* JADX INFO: renamed from: y */
    public static int f51148y = 1;

    /* JADX INFO: renamed from: vf */
    public static void m54717vf() {
        if (f51145t == null) {
            if (m54708dt() || m54715t()) {
                try {
                    Class<?> cls = Class.forName("com.huawei.system.BuildEx");
                    f51145t = Boolean.valueOf("harmony".equals(cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0])));
                } catch (Throwable unused) {
                    f51145t = Boolean.FALSE;
                }
                if (f51146vf == null) {
                    f51146vf = m54716vf("getApiVersion");
                }
                if (f51141a == null) {
                    f51141a = m54716vf("getVersion");
                }
                if (f51143i == null) {
                    f51143i = m54716vf("getReleaseType");
                }
                if (f51142dt == null) {
                    f51142dt = m54716vf("getBuildVersion");
                }
                if (f51147w == null) {
                    f51147w = Boolean.FALSE;
                    try {
                        f51147w = Boolean.valueOf("156".equals(m54706a("ro.config.hw_optb", "0")) && "true".equals(m54706a("hw_mc.pure_mode.enable", "false")));
                    } catch (Exception unused2) {
                    }
                }
                try {
                    f51144mj = Settings.Secure.getInt(C9390c.getContext().getContentResolver(), "pure_enhanced_mode_state", 1);
                } catch (Throwable unused3) {
                }
                try {
                    Class<?> cls2 = Class.forName("com.huawei.android.os.UserHandleEx");
                    f51148y = ((Integer) cls2.getMethod("getUserId", Integer.TYPE).invoke(cls2, Integer.valueOf(Process.myUid()))).intValue();
                    return;
                } catch (Throwable unused4) {
                    return;
                }
            }
            f51145t = Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54707a() {
        Boolean bool = f51145t;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: t */
    public static boolean m54715t() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toUpperCase().startsWith("HUAWEI")) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str2) && str2.toUpperCase().startsWith("HUAWEI");
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m54708dt() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toUpperCase().startsWith(RomHelper.MANUFACTURER_HONOR)) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str2) && str2.toUpperCase().startsWith(RomHelper.MANUFACTURER_HONOR);
    }

    /* JADX INFO: renamed from: i */
    public static String m54711i() {
        return f51146vf;
    }

    /* JADX INFO: renamed from: w */
    public static String m54721w() {
        return f51141a;
    }

    /* JADX INFO: renamed from: mj */
    public static String m54714mj() {
        return f51143i;
    }

    /* JADX INFO: renamed from: y */
    public static String m54722y() {
        return f51142dt;
    }

    /* JADX INFO: renamed from: vf */
    private static String m54716vf(String str) {
        try {
            Class<?> cls = Class.forName("ohos.system.version.SystemVersion");
            return cls.getMethod(str, new Class[0]).invoke(cls, new Object[0]).toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54719vf(Context context) {
        return context != null && m54705a(context) == 0 && m54713l();
    }

    /* JADX INFO: renamed from: vf */
    public static void m54718vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("pure_enhanced_mode", m54710g() ? 1 : 2);
            jSONObject.put("pure_enhanced_mode_enable", m54709fo() ? 1 : 2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m54710g() {
        return m54723z() == 0 && m54709fo();
    }

    /* JADX INFO: renamed from: fo */
    public static boolean m54709fo() {
        return m54713l() && m54720vf(m54721w(), m54711i()) && m54712ju() == 0;
    }

    /* JADX INFO: renamed from: z */
    public static int m54723z() {
        return f51144mj;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m54720vf(String str, String str2) {
        return (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || !str.startsWith("3")) ? false : true;
    }

    /* JADX INFO: renamed from: ju */
    private static int m54712ju() {
        return f51148y;
    }

    /* JADX INFO: renamed from: a */
    private static int m54705a(Context context) {
        if (context != null) {
            return Settings.Secure.getInt(context.getContentResolver(), "pure_mode_state", 0);
        }
        return 1;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m54713l() {
        Boolean bool = f51147w;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: a */
    private static String m54706a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("com.huawei.android.os.SystemPropertiesEx");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "unknown");
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return str2;
        } catch (Throwable unused) {
            return str2;
        }
    }
}
