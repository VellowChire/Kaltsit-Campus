package com.taobao.aranger.utils;

import android.util.Log;
import androidx.annotation.Keep;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class ReflectUtils {
    private static final String TAG = "ReflectUtils";
    private static Method sGetDeclaredMethod;

    static {
        try {
            sGetDeclaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
        } catch (NoSuchMethodException e) {
            Log.e(TAG, "reflect utils init error", e);
        }
    }

    public static Method getHideMethod(Class<?> cls, String str, Class<?>... clsArr) throws IllegalAccessException, NullPointerException, InvocationTargetException {
        Method method = sGetDeclaredMethod;
        if (method == null) {
            throw new NullPointerException("sGetDeclaredMethod is null");
        }
        return (Method) method.invoke(cls, str, clsArr);
    }
}
