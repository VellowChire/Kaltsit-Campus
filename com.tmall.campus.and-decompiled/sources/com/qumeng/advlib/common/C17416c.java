package com.qumeng.advlib.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.qumeng.advlib.common.c */
/* JADX INFO: loaded from: classes6.dex */
public class C17416c {

    /* JADX INFO: renamed from: a */
    private static final String f64884a = "com.qumeng.advlib.host_config";

    /* JADX INFO: renamed from: b */
    private static final String f64885b = "host_config";

    /* JADX INFO: renamed from: a */
    public static String m76305a(Context context, String str, String str2) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(f64884a, 0);
            if (sharedPreferences == null) {
                Log.e("update_tag", "sharedPreferences is null");
                return str;
            }
            String string = sharedPreferences.getString(f64885b, "");
            if (TextUtils.isEmpty(string)) {
                Log.e("update_tag", "config is null");
                return str;
            }
            String strM76308b = m76308b(string);
            Log.d("update_tag", "config:" + strM76308b);
            JSONObject jSONObject = new JSONObject(strM76308b);
            String strOptString = jSONObject.optString(str2);
            if (TextUtils.isEmpty(strOptString)) {
                String strOptString2 = jSONObject.optString("base_api");
                if (TextUtils.isEmpty(strOptString2)) {
                    return str;
                }
                String strM76307a = m76307a(str, strOptString2);
                Log.e("update_tag", "replaceDomain:" + strM76307a);
                return strM76307a;
            }
            String str3 = "https://" + strOptString;
            Log.e("update_tag", "replace url:" + str3);
            return str3;
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m76308b(String str) {
        String strM76306a = m76306a(str);
        return TextUtils.isEmpty(strM76306a) ? str : strM76306a;
    }

    /* JADX INFO: renamed from: a */
    private static String m76307a(String str, String str2) {
        if (str == null || str2 == null) {
            return str;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length < 2) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strArrSplit.length - 2; i++) {
            sb.append(strArrSplit[i]);
            if (i < strArrSplit.length - 3) {
                sb.append(".");
            }
        }
        String string = sb.toString();
        if (string.isEmpty()) {
            return str2;
        }
        return string + "." + str2;
    }

    /* JADX INFO: renamed from: a */
    public static String m76306a(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : new String(Base64.decode(str, 2));
        } catch (Throwable unused) {
            return "";
        }
    }
}
