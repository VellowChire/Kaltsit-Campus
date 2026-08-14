package com.amap.api.col.p0933l;

import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.amap.api.col.3l.dt */
/* JADX INFO: compiled from: SpUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3904dt {
    /* JADX INFO: renamed from: a */
    public static void m3894a(Context context, String str, String str2, Object obj) {
        String simpleName = obj.getClass().getSimpleName();
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        if (AtomString.ATOM_String.equals(simpleName)) {
            editorEdit.putString(str2, (String) obj);
        } else if ("Integer".equals(simpleName)) {
            editorEdit.putInt(str2, ((Integer) obj).intValue());
        } else if (AtomString.ATOM_Boolean.equals(simpleName)) {
            editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
        } else if ("Float".equals(simpleName)) {
            editorEdit.putFloat(str2, ((Float) obj).floatValue());
        } else if ("Long".equals(simpleName)) {
            editorEdit.putLong(str2, ((Long) obj).longValue());
        }
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: b */
    public static Object m3895b(Context context, String str, String str2, Object obj) {
        String simpleName = obj.getClass().getSimpleName();
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        if (AtomString.ATOM_String.equals(simpleName)) {
            return sharedPreferences.getString(str2, (String) obj);
        }
        if ("Integer".equals(simpleName)) {
            return Integer.valueOf(sharedPreferences.getInt(str2, ((Integer) obj).intValue()));
        }
        if (AtomString.ATOM_Boolean.equals(simpleName)) {
            return Boolean.valueOf(sharedPreferences.getBoolean(str2, ((Boolean) obj).booleanValue()));
        }
        if ("Float".equals(simpleName)) {
            return Float.valueOf(sharedPreferences.getFloat(str2, ((Float) obj).floatValue()));
        }
        if ("Long".equals(simpleName)) {
            return Long.valueOf(sharedPreferences.getLong(str2, ((Long) obj).longValue()));
        }
        return null;
    }
}
