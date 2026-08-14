package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.u */
/* JADX INFO: loaded from: classes7.dex */
public class C23330u {
    /* JADX INFO: renamed from: a */
    public static int m80225a(Context context, String str, String str2, int i) {
        return context.getSharedPreferences(str, 0).getInt(str2, i);
    }

    /* JADX INFO: renamed from: a */
    public static Boolean m80226a(Context context, String str, String str2) {
        return Boolean.valueOf(context.getSharedPreferences(str, 0).getBoolean(str2, false));
    }

    /* JADX INFO: renamed from: a */
    public static Boolean m80227a(Context context, String str, String str2, long j) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        editorEdit.putLong(str2, j);
        return Boolean.valueOf(editorEdit.commit());
    }

    /* JADX INFO: renamed from: a */
    public static Boolean m80228a(Context context, String str, String str2, Boolean bool) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        editorEdit.putBoolean(str2, bool.booleanValue());
        return Boolean.valueOf(editorEdit.commit());
    }

    /* JADX INFO: renamed from: a */
    public static String m80229a(Context context, String str, String str2, String str3) {
        return context.getSharedPreferences(str, 0).getString(str2, str3);
    }

    /* JADX INFO: renamed from: b */
    public static int m80230b(Context context, String str, String str2) {
        return context.getSharedPreferences(str, 0).getInt(str2, -1);
    }

    /* JADX INFO: renamed from: b */
    public static Boolean m80231b(Context context, String str, String str2, int i) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        editorEdit.putInt(str2, i);
        return Boolean.valueOf(editorEdit.commit());
    }

    /* JADX INFO: renamed from: b */
    public static Boolean m80232b(Context context, String str, String str2, String str3) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        editorEdit.putString(str2, str3);
        return Boolean.valueOf(editorEdit.commit());
    }

    /* JADX INFO: renamed from: c */
    public static long m80233c(Context context, String str, String str2) {
        return context.getSharedPreferences(str, 0).getLong(str2, 0L);
    }

    /* JADX INFO: renamed from: d */
    public static String m80234d(Context context, String str, String str2) {
        return context.getSharedPreferences(str, 0).getString(str2, "");
    }
}
