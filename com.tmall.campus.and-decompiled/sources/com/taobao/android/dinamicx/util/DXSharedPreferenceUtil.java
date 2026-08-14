package com.taobao.android.dinamicx.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.android.dinamicx.DinamicXEngine;

/* JADX INFO: loaded from: classes6.dex */
public class DXSharedPreferenceUtil {
    public static final String DX_GLOBAL_SP = "dx_global_sp";

    public static String getString(Context context, String str, String str2) {
        SharedPreferences sp = getSp(context);
        return sp == null ? str2 : sp.getString(str, str2);
    }

    public static void putString(Context context, String str, String str2) {
        SharedPreferences sp = getSp(context);
        if (sp == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sp.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public static void putConfig(String str, String str2, String str3) {
        SharedPreferences sharedPreferences;
        Context applicationContext = DinamicXEngine.getApplicationContext();
        if (applicationContext == null || (sharedPreferences = applicationContext.getSharedPreferences(str, 0)) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(str2, str3);
        editorEdit.apply();
    }

    public static String getConfig(String str, String str2, String str3) {
        SharedPreferences sharedPreferences;
        Context applicationContext = DinamicXEngine.getApplicationContext();
        return (applicationContext == null || (sharedPreferences = applicationContext.getSharedPreferences(str, 0)) == null) ? str3 : sharedPreferences.getString(str2, str3);
    }

    public static SharedPreferences getSp(Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(DX_GLOBAL_SP, 0);
    }

    public static String getString(String str, String str2) {
        return getString(DinamicXEngine.getApplicationContext(), str, str2);
    }
}
