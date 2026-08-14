package com.alibaba.analytics.core.logbuilder;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alipay.sdk.p048m.p053c.C3657a;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class Reserve5Helper {
    public static boolean bReserve = false;
    public static String mReserve = "";

    public static String getReserve(Context context) {
        if (bReserve || context == null) {
            return mReserve + SymbolExpUtil.SYMBOL_COMMA + "oaid=" + Variables.getInstance().getOaid();
        }
        synchronized (Reserve5Helper.class) {
            try {
                if (bReserve) {
                    return mReserve;
                }
                if (isHarmonyOs()) {
                    mReserve = "hmos=1,hmv=" + getHarmonyVersion();
                } else {
                    mReserve = "hmos=0";
                }
                bReserve = true;
                return mReserve + SymbolExpUtil.SYMBOL_COMMA + "oaid=" + Variables.getInstance().getOaid();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean isHarmonyOs() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return "harmony".equalsIgnoreCase(cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]).toString());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String getHarmonyVersion() {
        return getProp(C3657a.f4933b, "");
    }

    public static String getProp(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str3 = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
            return TextUtils.isEmpty(str3) ? str2 : str3;
        } catch (Throwable unused) {
            return str2;
        }
    }
}
