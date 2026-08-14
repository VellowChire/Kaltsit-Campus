package com.kwad.components.core.p1037t;

import android.content.Context;
import android.os.Build;
import com.kwad.sdk.utils.C15547ab;
import com.kwad.sdk.utils.C15578bd;

/* JADX INFO: renamed from: com.kwad.components.core.t.w */
/* JADX INFO: loaded from: classes5.dex */
public final class C13980w {
    private static final String[] alW = {"ONEPLUS A6000", "ONEPLUS A6003", "IN2010"};
    private static Boolean alX;

    /* JADX INFO: renamed from: aR */
    public static boolean m64755aR(Context context) {
        Boolean bool = alX;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (C15578bd.m71074UA()) {
            alX = Boolean.valueOf(m64756aS(context));
        } else if (C15578bd.m71075UB()) {
            alX = Boolean.valueOf(m64758wY() || m64759wZ());
        } else if (C15578bd.m71076Wa()) {
            alX = Boolean.valueOf(m64760xa());
        } else if (C15578bd.m71077Wb()) {
            alX = Boolean.valueOf(m64761xb());
        } else if (C15578bd.m71079Wd()) {
            alX = m64757wX();
        } else {
            alX = Boolean.valueOf(m64762xc());
        }
        return alX.booleanValue();
    }

    /* JADX INFO: renamed from: wX */
    private static Boolean m64757wX() {
        Boolean bool;
        boolean z = false;
        try {
            bool = (Boolean) C15547ab.m70795a("smartisanos.api.DisplayUtilsSmt", "isFeatureSupport", 1);
        } catch (Exception unused) {
            bool = null;
        }
        if (bool != null && bool.booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: aS */
    private static boolean m64756aS(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: wY */
    private static boolean m64758wY() {
        Boolean bool;
        try {
            bool = (Boolean) C15547ab.m70795a("android.util.FtFeature", "isFeatureSupport", 32);
        } catch (Exception unused) {
            bool = null;
        }
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: renamed from: wZ */
    private static boolean m64759wZ() {
        Boolean bool;
        try {
            bool = (Boolean) C15547ab.m70795a("android.util.FtFeature", "isFeatureSupport", "vivo.hardware.holescreen");
        } catch (Exception unused) {
            bool = null;
        }
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: renamed from: xa */
    private static boolean m64760xa() {
        Boolean bool;
        try {
            bool = (Boolean) C15547ab.m70795a("com.huawei.android.util.HwNotchSizeUtil", "hasNotchInScreen", new Object[0]);
        } catch (Exception unused) {
            bool = null;
        }
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: renamed from: xb */
    private static boolean m64761xb() {
        Integer num;
        try {
            num = (Integer) C15547ab.m70795a("android.os.SystemProperties", "getInt", "ro.miui.notch", 0);
        } catch (Exception unused) {
            num = null;
        }
        return num != null && num.intValue() == 1;
    }

    /* JADX INFO: renamed from: xc */
    private static boolean m64762xc() {
        for (String str : alW) {
            if (str.equalsIgnoreCase(Build.MODEL)) {
                return true;
            }
        }
        return false;
    }
}
