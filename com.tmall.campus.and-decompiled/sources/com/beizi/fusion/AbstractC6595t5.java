package com.beizi.fusion;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.beizi.fusion.t5 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6595t5 {
    /* JADX INFO: renamed from: a */
    public static void m24570a(Context context, String str, String str2, boolean z) {
        SharedPreferences sharedPreferences;
        if (context == null || TextUtils.isEmpty(str2) || (sharedPreferences = context.getSharedPreferences(str, 0)) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean(str2, z);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: b */
    public static void m24574b(Context context, String str, String str2, String str3) {
        SharedPreferences sharedPreferences;
        if (context == null || TextUtils.isEmpty(str2) || (sharedPreferences = context.getSharedPreferences(str, 0)) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(str2, str3);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: c */
    public static Set m24576c(Context context, String str, String str2) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getStringSet(str2, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m24572a(Context context, String str, String str2, Set set) {
        SharedPreferences sharedPreferences;
        if (context == null || set == null || TextUtils.isEmpty(str2) || (sharedPreferences = context.getSharedPreferences(str, 0)) == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.remove(str2);
        editorEdit.putStringSet(str2, new HashSet(set));
        return editorEdit.commit();
    }

    /* JADX INFO: renamed from: b */
    public static void m24573b(Context context, String str, String str2, long j) {
        SharedPreferences sharedPreferences;
        if (context == null || TextUtils.isEmpty(str2) || (sharedPreferences = context.getSharedPreferences(str, 0)) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putLong(str2, j);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m24575b(Context context, String str, String str2) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean(str2, false);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static Map m24569a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getAll();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m24567a(Context context, String str, String str2, String str3) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        return sharedPreferences != null ? sharedPreferences.getString(str2, str3) : str3;
    }

    /* JADX INFO: renamed from: a */
    public static long m24565a(Context context, String str, String str2, long j) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        return sharedPreferences != null ? sharedPreferences.getLong(str2, j) : j;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m24571a(Context context, String str, String str2) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str2) || (sharedPreferences = context.getSharedPreferences(str, 0)) == null) {
            return false;
        }
        return sharedPreferences.contains(str2);
    }

    /* JADX INFO: renamed from: a */
    public static String m24566a() {
        return "scope_com";
    }

    /* JADX INFO: renamed from: a */
    public static String m24568a(String str) {
        return String.format("scope_basic_%s", str);
    }
}
