package com.octopus.p1218ad.p1221c;

import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import org.android.agoo.common.AgooConstants;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.octopus.ad.c.b */
/* JADX INFO: compiled from: DeviceUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17102b {
    /* JADX INFO: renamed from: a */
    public static boolean m74139a() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return !TextUtils.isEmpty((String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.build.flyme.version", ""));
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m74140b() {
        return Build.MANUFACTURER.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m74141c() {
        String str = Build.BRAND;
        if (!str.equalsIgnoreCase(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI) && !str.equalsIgnoreCase("honor") && !str.equalsIgnoreCase("华为")) {
            String strM74138a = m74138a(C3657a.f4932a);
            String strM74138a2 = m74138a(C3657a.f4933b);
            if (TextUtils.isEmpty(strM74138a) && TextUtils.isEmpty(strM74138a2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m74142d() {
        return !TextUtils.isEmpty(m74138a("ro.coolos.version"));
    }

    /* JADX INFO: renamed from: a */
    private static String m74138a(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, str);
        } catch (Throwable unused) {
            return "";
        }
    }
}
