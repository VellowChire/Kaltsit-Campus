package com.taobao.themis.utils;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.util.TypeUtils;

/* JADX INFO: loaded from: classes7.dex */
public class TMSBundleUtils {
    public static String getString(Bundle bundle, String str) {
        return getString(bundle, str, "");
    }

    public static String getString(Bundle bundle, String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        if (bundle != null) {
            try {
                if (TextUtils.isEmpty(str) || !bundle.containsKey(str)) {
                    return str2;
                }
                String strCastToString = TypeUtils.castToString(bundle.get(str));
                if (strCastToString != null) {
                    return strCastToString;
                }
            } catch (Exception e) {
                Log.e("TMS:BundleUtils", "get json value exception", e);
            }
        }
        return str2;
    }

    public static boolean getBoolean(Bundle bundle, String str, boolean z) {
        Boolean boolCastToBoolean;
        if (bundle != null) {
            try {
                return (TextUtils.isEmpty(str) || !bundle.containsKey(str) || (boolCastToBoolean = TypeUtils.castToBoolean(bundle.get(str))) == null) ? z : boolCastToBoolean.booleanValue();
            } catch (Exception e) {
                Log.e("TMS:BundleUtils", "get json value exception", e);
            }
        }
        return z;
    }
}
