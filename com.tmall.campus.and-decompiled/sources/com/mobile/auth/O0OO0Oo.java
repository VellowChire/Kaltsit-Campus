package com.mobile.auth;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import com.cmic.sso.sdk.C11513a;
import com.kuaishou.weapon.p887p0.C12995g;
import java.lang.reflect.Method;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: loaded from: classes5.dex */
public class O0OO0Oo {
    private static final boolean O00000o;
    private static final String O000000o = Build.BRAND;
    private static final String O00000Oo = Build.MODEL;
    private static final String O00000o0 = "android" + Build.VERSION.RELEASE;

    static {
        O00000o = Build.VERSION.SDK_INT <= 28;
    }

    public static int O000000o(Context context, boolean z, C11513a c11513a) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        try {
            connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
            int type = activeNetworkInfo.getType();
            if (type != 1) {
                if (type == 0) {
                    O0O0O.O00000Oo("TelephonyUtils", "流量");
                    return 1;
                }
                return 0;
            }
            O0O0O.O00000Oo("TelephonyUtils", "WIFI");
            boolean zO000000o = O0O0o00.O000000o(context, "android.permission.CHANGE_NETWORK_STATE");
            O0O0O.O000000o("TelephonyUtils", "CHANGE_NETWORK_STATE=" + zO000000o);
            if (!zO000000o || !z || !O000000o(connectivityManager, context, c11513a)) {
                return 2;
            }
            O0O0O.O00000Oo("TelephonyUtils", "流量数据 WIFI 同开");
            return 3;
        }
        return 0;
    }

    public static String O000000o() {
        return O000000o;
    }

    public static boolean O000000o(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        return telephonyManager == null || 1 != telephonyManager.getSimState();
    }

    private static boolean O000000o(ConnectivityManager connectivityManager, Context context, C11513a c11513a) {
        boolean zBooleanValue = false;
        try {
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
            declaredMethod.setAccessible(true);
            zBooleanValue = ((Boolean) declaredMethod.invoke(connectivityManager, new Object[0])).booleanValue();
            O0O0O.O00000Oo("TelephonyUtils", "data is on ---------" + zBooleanValue);
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null && O0O0o00.O000000o(context, C12995g.f54641b)) {
                c11513a.m55682a("networkTypeByAPI", telephonyManager.createForSubscriptionId(SubscriptionManager.getDefaultSubscriptionId()).isDataEnabled() ? "1" : "0");
            }
            return zBooleanValue;
        } catch (Exception unused) {
            O0O0O.O000000o("TelephonyUtils", "isMobileEnabled ----反射出错-----");
            return zBooleanValue;
        }
    }

    public static String O00000Oo() {
        return O00000Oo;
    }

    public static boolean O00000o() {
        return O00000o;
    }

    public static String O00000o0() {
        return O00000o0;
    }

    public static boolean O00000oO() {
        String str = O000000o;
        O0O0O.O000000o("brand", str);
        return "HUAWEI".equalsIgnoreCase(str);
    }

    public static boolean O00000oo() {
        String str = O000000o;
        O0O0O.O000000o("brand", str);
        return RomHelper.MANUFACTURER_HONOR.equalsIgnoreCase(str);
    }
}
