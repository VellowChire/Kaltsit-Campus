package com.taobao.android.dinamicx.expression;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes6.dex */
public class DXNumberUtil {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean parseBoolean(Object obj) {
        boolean z = false;
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            return parseStringBoolean((String) obj);
        }
        if (obj instanceof JSONArray) {
            if (((JSONArray) obj).size() > 0) {
                z = true;
            }
        } else if (obj instanceof JSONObject) {
            if (((JSONObject) obj).size() > 0) {
            }
        } else {
            if (!(obj instanceof Number)) {
                return true;
            }
            if (((Number) obj).intValue() != 0) {
            }
        }
        return z;
    }

    private static boolean parseStringBoolean(String str) {
        return (str == null || str.equals("false") || str.equalsIgnoreCase("0") || str.isEmpty()) ? false : true;
    }

    public static int parseInt(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static boolean compareNumber(Number number, Number number2) {
        return number.doubleValue() == number2.doubleValue();
    }

    public static boolean hasDigit(String str) {
        return (TextUtils.isEmpty(str) || str.indexOf(".") == -1) ? false : true;
    }

    public static boolean isFloatPointNum(Object obj) {
        return (obj instanceof Double) || (obj instanceof Float) || (obj instanceof BigDecimal);
    }

    public static double parseDouble(String str) {
        try {
            return Double.parseDouble(str);
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    public static long parseLong(String str) {
        try {
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static Number parseObjToNumber(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (hasDigit(str)) {
                return Double.valueOf(parseDouble(str));
            }
            return Long.valueOf(parseLong(str));
        }
        if (isFloatPointNum(obj)) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if ((obj instanceof Integer) || (obj instanceof Long)) {
            return Long.valueOf(((Number) obj).longValue());
        }
        return null;
    }
}
