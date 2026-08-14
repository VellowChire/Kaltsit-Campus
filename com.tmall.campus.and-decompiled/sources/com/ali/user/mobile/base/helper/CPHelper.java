package com.ali.user.mobile.base.helper;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class CPHelper {
    public static final String NO_CLIENT_LOGIN = "no_client_login";
    private static SharedPreferences sPrefs;

    private static SharedPreferences getPrefs(Context context) {
        if (sPrefs == null) {
            sPrefs = context.getSharedPreferences(NO_CLIENT_LOGIN, 0);
        }
        return sPrefs;
    }

    public static void save(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public static void delete(Context context, String str) {
        SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    public static String getAccountInfo(Context context) {
        return getPrefs(context).getString("account", "");
    }
}
