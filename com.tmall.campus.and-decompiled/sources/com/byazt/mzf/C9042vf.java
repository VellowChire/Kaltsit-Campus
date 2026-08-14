package com.byazt.mzf;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.byazt.p675tg.InterfaceC10114vf;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.byazt.mzf.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1495, 16})
public class C9042vf {
    /* JADX INFO: renamed from: vf */
    public static boolean m42524vf(Context context) {
        try {
            String lowerCase = Build.MANUFACTURER.toLowerCase();
            if (!lowerCase.contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI) && !lowerCase.contains("honor")) {
                if (lowerCase.contains("vivo")) {
                    return m42520dt(context);
                }
                if (lowerCase.contains("oppo")) {
                    return m42521i(context);
                }
                if (!lowerCase.contains("xiaomi") && !lowerCase.contains("redmi")) {
                    if (lowerCase.contains("samsung")) {
                        return false;
                    }
                    return m42525w(context);
                }
                return m42522t(context);
            }
            return m42519a(context);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m42523vf() {
        String lowerCase = Build.MANUFACTURER.toLowerCase();
        return lowerCase.contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI) || lowerCase.contains("honor") || lowerCase.contains("vivo") || lowerCase.contains("xiaomi") || lowerCase.contains("redmi") || lowerCase.contains("oppo");
    }

    /* JADX INFO: renamed from: a */
    private static boolean m42519a(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "navigationbar_is_min", 0) != 0;
    }

    /* JADX INFO: renamed from: t */
    private static boolean m42522t(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "force_fsg_nav_bar", 0) != 0;
    }

    /* JADX INFO: renamed from: dt */
    private static boolean m42520dt(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "navigation_gesture_on", 0) != 0;
    }

    /* JADX INFO: renamed from: i */
    private static boolean m42521i(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "hide_navigationbar_enable", 0) != 0;
    }

    /* JADX INFO: renamed from: w */
    private static boolean m42525w(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "navigationbar_is_min", 0) != 0;
    }
}
