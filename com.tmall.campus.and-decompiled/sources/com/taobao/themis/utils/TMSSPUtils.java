package com.taobao.themis.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes7.dex */
public class TMSSPUtils {
    public static String readString(Context context, String str, String str2) {
        SharedPreferences sharedPreferences;
        return (context == null || context.getApplicationContext() == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences("themis", 0)) == null) ? str2 : sharedPreferences.getString(str, str2);
    }
}
