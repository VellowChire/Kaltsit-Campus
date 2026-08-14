package com.octopus.p1218ad.internal.p1260c;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.octopus.ad.internal.c.o */
/* JADX INFO: compiled from: SPUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17247o {
    /* JADX INFO: renamed from: a */
    public static void m75138a(Context context, String str, Object obj) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getSharedPreferences("octopus_sdk_config", 0)) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (obj instanceof Boolean) {
            editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            editorEdit.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Integer) {
            editorEdit.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Long) {
            editorEdit.putLong(str, ((Long) obj).longValue());
        } else if (obj instanceof String) {
            editorEdit.putString(str, (String) obj);
        } else if (obj instanceof Set) {
            editorEdit.remove(str);
            editorEdit.putStringSet(str, (Set) obj);
        }
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: b */
    public static Object m75142b(Context context, String str, Object obj) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("octopus_sdk_config", 0);
        if (sharedPreferences == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) obj).booleanValue()));
        }
        if (obj instanceof Float) {
            return Float.valueOf(sharedPreferences.getFloat(str, ((Float) obj).floatValue()));
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(sharedPreferences.getInt(str, ((Integer) obj).intValue()));
        }
        if (obj instanceof Long) {
            return Long.valueOf(sharedPreferences.getLong(str, ((Long) obj).longValue()));
        }
        if (obj instanceof String) {
            return sharedPreferences.getString(str, (String) obj);
        }
        if (obj instanceof Set) {
            return sharedPreferences.getStringSet(str, (Set) obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m75139a(Context context, String str, ArrayList<String> arrayList) {
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("octopus_sdk_config", 0).edit();
        editorEdit.putStringSet(str, new HashSet(Arrays.asList(strArr)));
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList<String> m75136a(Context context, String str) {
        Set<String> stringSet = context.getSharedPreferences("octopus_sdk_config", 0).getStringSet(str, null);
        return stringSet != null ? new ArrayList<>(stringSet) : new ArrayList<>();
    }

    /* JADX INFO: renamed from: b */
    public static String m75143b(Context context, String str) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getSharedPreferences("octopus_sdk_config", 0)) == null) {
            return null;
        }
        return sharedPreferences.getString(str, null);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m75145c(Context context, String str) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getSharedPreferences("octopus_sdk_config", 0)) == null) {
            return false;
        }
        return sharedPreferences.getBoolean(str, false);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m75140a(Context context, String str, boolean z) {
        SharedPreferences sharedPreferences;
        return (context == null || (sharedPreferences = context.getSharedPreferences("octopus_sdk_config", 0)) == null) ? z : sharedPreferences.getBoolean(str, z);
    }

    /* JADX INFO: renamed from: c */
    public static Object m75144c(Context context, String str, Object obj) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getSharedPreferences("octopus_group_config", 0)) == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) obj).booleanValue()));
        }
        if (obj instanceof Float) {
            return Float.valueOf(sharedPreferences.getFloat(str, ((Float) obj).floatValue()));
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(sharedPreferences.getInt(str, ((Integer) obj).intValue()));
        }
        if (obj instanceof Long) {
            return Long.valueOf(sharedPreferences.getLong(str, ((Long) obj).longValue()));
        }
        if (obj instanceof String) {
            return sharedPreferences.getString(str, (String) obj);
        }
        if (obj instanceof Set) {
            return sharedPreferences.getStringSet(str, (Set) obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static void m75146d(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("octopus_sdk_config", 0);
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove(str);
            editorEdit.apply();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m75137a(Context context, String str, int i) {
        context.getSharedPreferences("octopus_sdk_config", 0).edit().putInt(str, i).apply();
    }

    /* JADX INFO: renamed from: b */
    public static int m75141b(Context context, String str, int i) {
        return context.getSharedPreferences("octopus_sdk_config", 0).getInt(str, i);
    }
}
