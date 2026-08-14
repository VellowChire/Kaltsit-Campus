package com.smartdigimkt.p1307d;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.smartdigimkt.p1440y2.C19229g;
import java.lang.reflect.Method;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.smartdigimkt.d.c */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17626c {
    /* JADX INFO: renamed from: a */
    public static String m76604a(Context context) {
        if (C19229g.m78213f().m78221a("imei")) {
            return "";
        }
        try {
            return (String) m76605b(context).get("imei1");
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static HashMap m76605b(Context context) {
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

    /* JADX INFO: renamed from: c */
    public static HashMap m76606c(Context context) {
        String[] strArrSplit;
        HashMap map = new HashMap();
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            String str = (String) method.invoke(null, "ril.gsm.imei", "");
            map.put("meid", (String) method.invoke(null, "ril.cdma.meid", ""));
            if (TextUtils.isEmpty(str) || (strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA)) == null || strArrSplit.length <= 0) {
                map.put("imei1", telephonyManager.getDeviceId(0));
                map.put("imei2", telephonyManager.getDeviceId(1));
            } else {
                map.put("imei1", strArrSplit[0]);
                if (strArrSplit.length > 1) {
                    map.put("imei2", strArrSplit[1]);
                } else {
                    map.put("imei2", telephonyManager.getDeviceId(1));
                }
            }
        } catch (Throwable unused) {
        }
        return map;
    }
}
