package com.ali.user.mobile.utils;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class BundleUtil {
    public static final String TAG = "login.BundleUitl";

    public static Bundle serialBundle(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        String[] strArrSplit = str.split("&");
        Bundle bundle = new Bundle();
        for (String str2 : strArrSplit) {
            int iIndexOf = str2.indexOf("=");
            if (iIndexOf > 0 && iIndexOf < str2.length() - 1) {
                bundle.putString(str2.substring(0, iIndexOf), str2.substring(iIndexOf + 1));
            }
        }
        return bundle;
    }

    public static JSONObject bundleToJSON(String str) {
        JSONObject jSONObject = new JSONObject();
        if (str != null && str.length() > 0) {
            for (String str2 : str.split("&")) {
                int iIndexOf = str2.indexOf("=");
                if (iIndexOf > 0 && iIndexOf < str2.length() - 1) {
                    try {
                        jSONObject.put(str2.substring(0, iIndexOf), (Object) str2.substring(iIndexOf + 1));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return jSONObject;
    }

    public static boolean isAppInstalled(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            context.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}
