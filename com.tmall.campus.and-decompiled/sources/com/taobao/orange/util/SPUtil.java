package com.taobao.orange.util;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class SPUtil {
    public static void saveToSharePreference(Context context, @NonNull String str, Object obj) {
        if (context == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("orange", 0).edit();
            if (obj instanceof String) {
                editorEdit.putString(str, (String) obj);
            } else if (obj instanceof Integer) {
                editorEdit.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Boolean) {
                editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Float) {
                editorEdit.putFloat(str, ((Float) obj).floatValue());
            } else if (obj instanceof Long) {
                editorEdit.putLong(str, ((Long) obj).longValue());
            } else {
                editorEdit.putString(str, obj.toString());
            }
            editorEdit.apply();
        } catch (Throwable th) {
            OLog.m78562e("SPUtil", "save to share preference failed", th.toString());
        }
    }

    public static Object getFromSharePreference(Context context, @NonNull String str, Object obj) {
        SharedPreferences sharedPreferences;
        if (context == null) {
            return obj;
        }
        try {
            sharedPreferences = context.getSharedPreferences("orange", 0);
        } catch (Throwable th) {
            OLog.m78562e("SPUtil", "get from share preference failed", th.toString());
        }
        if (obj instanceof String) {
            return sharedPreferences.getString(str, (String) obj);
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(sharedPreferences.getInt(str, ((Integer) obj).intValue()));
        }
        if (obj instanceof Boolean) {
            return Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) obj).booleanValue()));
        }
        if (obj instanceof Float) {
            return Float.valueOf(sharedPreferences.getFloat(str, ((Float) obj).floatValue()));
        }
        if (obj instanceof Long) {
            return Long.valueOf(sharedPreferences.getLong(str, ((Long) obj).longValue()));
        }
        return obj;
    }

    public static void saveSetToSharePreference(Context context, @NonNull String str, Set<String> set) {
        if (context == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("orange", 0).edit();
            editorEdit.putStringSet(str, set);
            editorEdit.apply();
        } catch (Throwable th) {
            OLog.m78562e("SPUtil", "save set to share preference failed", th.toString());
        }
    }

    public static Set<String> getSetFromSharePreference(Context context, @NonNull String str, Set<String> set) {
        if (context == null) {
            return set;
        }
        try {
            return new HashSet(context.getSharedPreferences("orange", 0).getStringSet(str, set));
        } catch (Throwable th) {
            OLog.m78562e("SPUtil", "get set from share preference failed", th.toString());
            return set;
        }
    }
}
