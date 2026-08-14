package com.taobao.uikit.utils;

import android.app.Application;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes7.dex */
public class UIKITLog {
    public static boolean isDebuggable = isDebuggable();

    public static boolean isDebuggable() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            Field declaredField = cls.getDeclaredField("mInitialApplication");
            declaredField.setAccessible(true);
            return (((Application) declaredField.get(declaredMethod.invoke(null, new Object[0]))).getApplicationInfo().flags & 2) != 0;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m78618d(String str, String str2, Object... objArr) {
        if (isDebuggable) {
            Log.d(str, formatString(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m78620i(String str, String str2, Object... objArr) {
        if (isDebuggable) {
            Log.i(str, formatString(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78621w(String str, String str2, Object... objArr) {
        if (isDebuggable) {
            Log.w(str, formatString(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78619e(String str, String str2, Object... objArr) {
        Log.e(str, formatString(str2, objArr));
    }

    public static String formatString(String str, Object... objArr) {
        return String.format(null, str, objArr);
    }
}
