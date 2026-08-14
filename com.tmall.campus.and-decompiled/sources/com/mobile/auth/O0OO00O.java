package com.mobile.auth;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.cmic.sso.sdk.C11513a;

/* JADX INFO: loaded from: classes5.dex */
public class O0OO00O {

    @SuppressLint({"StaticFieldLeak"})
    private static O0OO00O O00000Oo;
    private final Context O000000o;

    private O0OO00O(Context context) {
        this.O000000o = context;
    }

    public static O0OO00O O000000o() {
        return O00000Oo;
    }

    private String O000000o(String str) {
        str.hashCode();
        switch (str) {
            case "46000":
            case "46002":
            case "46004":
            case "46007":
                O0O0O.O000000o("SIMUtils", "中国移动");
                return "1";
            case "46001":
            case "46006":
            case "46009":
                O0O0O.O000000o("SIMUtils", "中国联通");
                return "2";
            case "46003":
            case "46005":
            case "46011":
                O0O0O.O000000o("SIMUtils", "中国电信");
                return "3";
            default:
                return "0";
        }
    }

    public static void O000000o(Context context) {
        O00000Oo = new O0OO00O(context);
    }

    public String O000000o(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            str = O000000o(z);
        }
        return O000000o(str);
    }

    public String O000000o(boolean z) {
        TelephonyManager telephonyManager;
        if (!z || (telephonyManager = (TelephonyManager) this.O000000o.getSystemService("phone")) == null) {
            return "";
        }
        String simOperator = telephonyManager.getSimOperator();
        O0O0O.O00000Oo("SIMUtils", "getSimOperator SysOperator= " + simOperator);
        return simOperator;
    }

    public void O000000o(C11513a c11513a) {
        TelephonyManager telephonyManager = (TelephonyManager) this.O000000o.getSystemService("phone");
        if (telephonyManager != null) {
            String networkOperator = telephonyManager.getNetworkOperator();
            O0O0O.O00000Oo("SIMUtils", "NetworkOperator= " + networkOperator);
            c11513a.m55682a("networkOperator", O000000o(networkOperator));
        }
    }

    public String O00000Oo() {
        try {
            int iO000000o = O00O0o00.O000000o().O00000Oo().O000000o();
            return iO000000o >= 0 ? Integer.toString(iO000000o) : "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
