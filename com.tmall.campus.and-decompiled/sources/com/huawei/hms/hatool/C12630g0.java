package com.huawei.hms.hatool;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.hatool.g0 */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ApplySharedPref"})
public class C12630g0 {
    /* JADX INFO: renamed from: a */
    public static long m56799a(Context context, String str, String str2, long j) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C12672y.m57060f("hmsSdk", "context is null or spName empty or spkey is empty");
            return j;
        }
        SharedPreferences sharedPreferencesM56803b = m56803b(context, str);
        return sharedPreferencesM56803b != null ? sharedPreferencesM56803b.getLong(str2, j) : j;
    }

    /* JADX INFO: renamed from: a */
    public static String m56800a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C12672y.m57060f("hmsSdk", "context is null or spName empty or spkey is empty");
            return str3;
        }
        SharedPreferences sharedPreferencesM56803b = m56803b(context, str);
        return sharedPreferencesM56803b != null ? sharedPreferencesM56803b.getString(str2, str3) : str3;
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, ?> m56801a(Context context, String str) {
        return m56803b(context, str).getAll();
    }

    /* JADX INFO: renamed from: a */
    public static void m56802a(Context context, String str, String... strArr) {
        String str2;
        if (context == null || TextUtils.isEmpty(str)) {
            str2 = "clearData(): parameter error.context,spname";
        } else {
            if (strArr != null) {
                SharedPreferences sharedPreferencesM56803b = m56803b(context, str);
                if (sharedPreferencesM56803b != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferencesM56803b.edit();
                    if (strArr.length == 0) {
                        editorEdit.clear();
                        editorEdit.commit();
                        return;
                    }
                    for (String str3 : strArr) {
                        if (sharedPreferencesM56803b.contains(str3)) {
                            editorEdit.remove(str3);
                            editorEdit.commit();
                        }
                    }
                    return;
                }
                return;
            }
            str2 = "clearData(): No data need to be deleted,keys is null";
        }
        C12672y.m57060f("hmsSdk", str2);
    }

    /* JADX INFO: renamed from: b */
    public static SharedPreferences m56803b(Context context, String str) {
        return context.getSharedPreferences(m56806c(context, str), 0);
    }

    /* JADX INFO: renamed from: b */
    public static void m56804b(Context context, String str, String str2, long j) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C12672y.m57060f("hmsSdk", "context is null or spName empty or spkey is empty");
            return;
        }
        SharedPreferences sharedPreferencesM56803b = m56803b(context, str);
        if (sharedPreferencesM56803b != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesM56803b.edit();
            editorEdit.putLong(str2, j);
            editorEdit.commit();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m56805b(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C12672y.m57059e("hmsSdk", "context is null or spName empty or spkey is empty");
            return;
        }
        SharedPreferences sharedPreferencesM56803b = m56803b(context, str);
        if (sharedPreferencesM56803b != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesM56803b.edit();
            editorEdit.putString(str2, str3);
            editorEdit.commit();
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m56806c(Context context, String str) {
        String packageName = context.getPackageName();
        String strM56727n = AbstractC12617c.m56727n("_hms_config_tag", "oper");
        if (TextUtils.isEmpty(strM56727n)) {
            return "hms_" + str + "_" + packageName;
        }
        return "hms_" + str + "_" + packageName + "_" + strM56727n;
    }
}
