package com.anythink.china.p101e;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.anythink.china.p098b.C4426c;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.C5198l;
import java.math.BigDecimal;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.anythink.china.e.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4435a {

    /* JADX INFO: renamed from: a */
    private static final String f10287a = "a";

    /* JADX INFO: renamed from: b */
    private static String f10288b = "";

    /* JADX INFO: renamed from: c */
    private static String f10289c = "";

    /* JADX INFO: renamed from: d */
    private static String f10290d = "";

    /* JADX INFO: renamed from: e */
    private static String f10291e = "";

    /* JADX INFO: renamed from: f */
    private static String f10292f = "";

    /* JADX INFO: renamed from: g */
    private static String f10293g = "";

    /* JADX INFO: renamed from: h */
    private static String f10294h = null;

    /* JADX INFO: renamed from: i */
    private static boolean f10295i = false;

    /* JADX INFO: renamed from: j */
    private static boolean f10296j = false;

    /* JADX INFO: renamed from: k */
    private static boolean f10297k = false;

    /* JADX INFO: renamed from: l */
    private static boolean f10298l = false;

    /* JADX INFO: renamed from: m */
    private static String f10299m = "";

    /* JADX INFO: renamed from: n */
    private static String f10300n = "";

    /* JADX INFO: renamed from: a */
    public static void m7278a(Context context) {
        f10288b = m7282c(context);
        f10289c = m7284d(context);
        f10290d = C5198l.m14564s();
        String[] strArrM7294a = C4436b.m7294a(C5198l.m14574x(context));
        if (strArrM7294a != null && strArrM7294a.length == 2) {
            f10291e = strArrM7294a[0];
            f10292f = strArrM7294a[1];
        }
        f10293g = C4436b.m7292a();
    }

    /* JADX INFO: renamed from: b */
    public static String m7279b(Context context) {
        m7284d(context);
        if (!TextUtils.isEmpty(f10289c)) {
            return f10289c;
        }
        return "";
    }

    /* JADX INFO: renamed from: c */
    public static synchronized String m7282c(Context context) {
        String strM7304a;
        if (C4569s.m8182b().m8303c("mac")) {
            return "";
        }
        if (!TextUtils.isEmpty(f10288b)) {
            return f10288b;
        }
        if (!ATSDKGlobalSetting.enableGetDeviceInfoInBg) {
            C4569s.m8182b();
            if (!C4569s.m8223z()) {
                return "";
            }
        }
        if (!f10296j && TextUtils.isEmpty(f10288b)) {
            if (C4569s.m8182b().m8303c("mac")) {
                strM7304a = "";
            } else {
                strM7304a = C4438d.m7304a();
            }
            f10288b = strM7304a;
            f10296j = true;
        }
        return f10288b;
    }

    /* JADX INFO: renamed from: d */
    public static synchronized String m7284d(Context context) {
        if (C4569s.m8182b().m8303c("imei")) {
            return "";
        }
        if (!TextUtils.isEmpty(f10289c)) {
            return f10289c;
        }
        if (!ATSDKGlobalSetting.enableGetDeviceInfoInBg) {
            C4569s.m8182b();
            if (!C4569s.m8223z()) {
                return "";
            }
        }
        if (!f10295i && TextUtils.isEmpty(f10289c) && C4426c.m7182a(context, "android.permission.READ_PHONE_STATE")) {
            f10289c = C4437c.m7299a(context);
            f10295i = true;
        }
        return f10289c;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized String m7277a() {
        if (C4569s.m8182b().m8303c("wifi_name")) {
            return "";
        }
        if (!TextUtils.isEmpty(f10299m)) {
            return f10299m;
        }
        if (!ATSDKGlobalSetting.enableGetDeviceInfoInBg) {
            C4569s.m8182b();
            C4569s.m8182b().m8317g();
            if (!C4569s.m8223z()) {
                return "";
            }
        }
        if (!f10297k && TextUtils.isEmpty(f10299m)) {
            f10299m = C4436b.m7296b(C4569s.m8182b().m8317g());
            f10297k = true;
        }
        return f10299m;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m7280b() {
        f10299m = null;
    }

    /* JADX INFO: renamed from: c */
    public static String m7281c() {
        if (C4569s.m8182b().m8303c("imsi")) {
            return "";
        }
        if (!TextUtils.isEmpty(f10300n)) {
            return f10300n;
        }
        if (!ATSDKGlobalSetting.enableGetDeviceInfoInBg) {
            C4569s.m8182b();
            C4569s.m8182b().m8317g();
            if (!C4569s.m8223z()) {
                return "";
            }
        }
        if (!f10298l && TextUtils.isEmpty(f10300n) && C4426c.m7182a(C4569s.m8182b().m8317g(), "android.permission.READ_PHONE_STATE")) {
            synchronized (C4436b.class) {
                try {
                    if (!f10298l) {
                        f10300n = C4436b.m7293a(C4569s.m8182b().m8317g());
                        f10298l = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10300n;
    }

    /* JADX INFO: renamed from: d */
    public static String m7283d() {
        return f10290d;
    }

    /* JADX INFO: renamed from: e */
    public static String m7285e() {
        return C5198l.m14563r(C4569s.m8182b().m8317g());
    }

    /* JADX INFO: renamed from: f */
    public static String m7287f() {
        return f10291e;
    }

    /* JADX INFO: renamed from: g */
    public static String m7288g() {
        return f10292f;
    }

    /* JADX INFO: renamed from: h */
    public static String m7289h() {
        return f10293g;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized String m7286e(Context context) {
        String str = f10294h;
        if (str != null) {
            return str;
        }
        try {
            f10294h = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception unused) {
        }
        if (f10294h == null) {
            f10294h = "";
        }
        return f10294h;
    }

    /* JADX INFO: renamed from: i */
    public static String m7290i() {
        try {
            return new BigDecimal((System.currentTimeMillis() - SystemClock.elapsedRealtime()) / 1000.0d).setScale(6, 4).toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m7291j() {
        String strM14519b = C5198l.m14519b();
        String str = Build.MANUFACTURER;
        String lowerCase = str != null ? str.toLowerCase() : "";
        if (strM14519b.contains("xiaomi") || strM14519b.contains("redmi") || lowerCase.contains("xiaomi") || lowerCase.contains("redmi")) {
            return C4559i.u.f11516c;
        }
        if (strM14519b.contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI) || lowerCase.contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI)) {
            return C4559i.u.f11514a;
        }
        if (strM14519b.contains("oppo") || lowerCase.contains("oppo")) {
            if (Build.VERSION.SDK_INT >= 29) {
                return C4559i.u.f11517d;
            }
            return C4559i.u.f11518e;
        }
        if (strM14519b.contains("vivo") || lowerCase.contains("vivo")) {
            return C4559i.u.f11519f;
        }
        return (strM14519b.contains("honor") || lowerCase.contains("honor") || strM14519b.contains("hihonor") || lowerCase.contains("hihonor")) ? C4559i.u.f11520g : "";
    }
}
