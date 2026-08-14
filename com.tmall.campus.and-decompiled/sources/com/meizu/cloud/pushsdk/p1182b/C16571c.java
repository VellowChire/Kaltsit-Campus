package com.meizu.cloud.pushsdk.p1182b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.p1182b.p1184b.C16567a;
import com.meizu.cloud.pushsdk.p1182b.p1184b.C16570d;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.c */
/* JADX INFO: loaded from: classes5.dex */
public class C16571c {

    /* JADX INFO: renamed from: a */
    public static String f61567a = "";

    /* JADX INFO: renamed from: a */
    public static String m72422a(Context context) {
        if (!TextUtils.isEmpty(f61567a)) {
            return f61567a;
        }
        f61567a = !m72423a() ? m72425c(context) : m72424b(context);
        return f61567a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m72423a() {
        String strM72445a = C16580i.m72445a("ro.target.product");
        if (TextUtils.isEmpty(strM72445a)) {
            DebugLogger.m72307i("DeviceUtils", "current product is phone");
            return true;
        }
        DebugLogger.m72307i("DeviceUtils", "current product is " + strM72445a);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"MissingPermission", "HardwareIds"})
    /* JADX INFO: renamed from: b */
    public static String m72424b(Context context) {
        String deviceId = null;
        try {
            C16570d c16570dM72416a = C16567a.m72410a("android.telephony.MzTelephonyManager").m72412a("getDeviceId", new Class[0]).m72416a(new Object[0]);
            if (c16570dM72416a.f61565a) {
                deviceId = (String) c16570dM72416a.f61566b;
            } else {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    deviceId = telephonyManager.getDeviceId();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return deviceId;
    }

    /* JADX INFO: renamed from: c */
    public static String m72425c(Context context) {
        StringBuilder sb = new StringBuilder();
        String str = Build.SERIAL;
        DebugLogger.m72307i("DeviceUtils", "device serial " + str);
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            String macAddress = MzSystemUtils.getMacAddress(context);
            DebugLogger.m72305e("DeviceUtils", "mac address " + macAddress);
            if (!TextUtils.isEmpty(macAddress)) {
                sb.append(macAddress.replace(SymbolExpUtil.SYMBOL_COLON, "").toUpperCase());
                return sb.toString();
            }
        }
        return null;
    }
}
