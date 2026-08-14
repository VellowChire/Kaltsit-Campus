package com.taobao.monitor.performance.common;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
public class ParseUtil {
    public static String getSafeString(Object obj, String str) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj != null ? obj.toString() : str;
    }

    public static long parseLong(Object obj, long j) {
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        try {
            String safeString = getSafeString(obj, null);
            if (!TextUtils.isEmpty(safeString)) {
                return Long.parseLong(safeString);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        return j;
    }

    public static float parseFloat(Object obj, float f) {
        if (obj instanceof Float) {
            return ((Float) obj).floatValue();
        }
        try {
            String safeString = getSafeString(obj, null);
            if (!TextUtils.isEmpty(safeString)) {
                return Float.parseFloat(safeString);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        return f;
    }

    public static boolean parseBoolean(Object obj, boolean z) {
        if (obj == null) {
            return z;
        }
        try {
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            if ((obj instanceof String) && !TextUtils.isEmpty((String) obj)) {
                return Boolean.parseBoolean((String) obj);
            }
            String string = obj.toString();
            return TextUtils.isEmpty(string) ? z : Boolean.parseBoolean(string);
        } catch (Exception e) {
            e.printStackTrace();
            return z;
        }
    }
}
