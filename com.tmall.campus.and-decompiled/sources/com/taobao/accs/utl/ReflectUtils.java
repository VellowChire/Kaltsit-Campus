package com.taobao.accs.utl;

import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class ReflectUtils {
    private static final String TAG = "ReflectUtils";
    private static Method sForNameMethod;
    private static Method sGetFieldMethod;

    static {
        try {
            sForNameMethod = Class.class.getDeclaredMethod("forName", String.class);
            sGetFieldMethod = Class.class.getDeclaredMethod("getDeclaredField", String.class);
        } catch (NoSuchMethodException e) {
            Log.e(TAG, "reflect utils init error", e);
        }
    }

    public static Class<?> getHideClass(String str) throws IllegalAccessException, InvocationTargetException {
        Method method = sForNameMethod;
        if (method == null) {
            throw new NullPointerException("sForNameMethod is null");
        }
        return (Class) method.invoke(null, str);
    }

    public static Field getHideField(Class<?> cls, String str) throws IllegalAccessException, InvocationTargetException {
        Method method = sGetFieldMethod;
        if (method == null) {
            throw new NullPointerException("sGetFieldMethod is null");
        }
        return (Field) method.invoke(cls, str);
    }
}
