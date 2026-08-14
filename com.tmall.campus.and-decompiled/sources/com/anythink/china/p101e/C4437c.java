package com.anythink.china.p101e;

import android.annotation.TargetApi;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.china.e.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4437c {
    /* JADX INFO: renamed from: b */
    private static String m7301b(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null) {
            return null;
        }
        try {
            return telephonyManager.getDeviceId();
        } catch (Throwable unused) {
            return null;
        }
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: c */
    private static Map m7302c(Context context) {
        String[] strArrSplit;
        HashMap map = new HashMap();
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            String str = (String) method.invoke(null, "ril.gsm.imei", "");
            map.put("meid", (String) method.invoke(null, "ril.cdma.meid", ""));
            if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA)) != null && strArrSplit.length > 0) {
                map.put("imei1", strArrSplit[0]);
                if (strArrSplit.length > 1) {
                    map.put("imei2", strArrSplit[1]);
                } else {
                    map.put("imei2", telephonyManager.getDeviceId(1));
                }
            } else {
                map.put("imei1", telephonyManager.getDeviceId(0));
                map.put("imei2", telephonyManager.getDeviceId(1));
            }
        } catch (Throwable unused) {
        }
        return map;
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: d */
    private static Map m7303d(Context context) {
        HashMap map = new HashMap();
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            String imei = telephonyManager.getImei(0);
            String imei2 = telephonyManager.getImei(1);
            if (TextUtils.isEmpty(imei) && TextUtils.isEmpty(imei2)) {
                map.put("imei1", telephonyManager.getMeid());
            } else {
                map.put("imei1", imei);
                map.put("imei2", imei2);
            }
        } catch (Throwable unused) {
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static String m7299a(Context context) {
        if (C4569s.m8182b().m8303c("imei")) {
            return "";
        }
        try {
            return m7300a(m7303d(context));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m7300a(Map map) {
        if (map == null) {
            return "";
        }
        return (String) map.get("imei1");
    }
}
