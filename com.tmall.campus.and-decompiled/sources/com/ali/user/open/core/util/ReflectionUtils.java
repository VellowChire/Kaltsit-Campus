package com.ali.user.open.core.util;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.ali.user.open.core.trace.SDKLogger;
import com.baidu.mobads.sdk.api.IAdInterListener;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ReflectionUtils {
    private static final Map<String, Class<?>> PRIMITIVE_CLASSES;
    private static final String TAG;

    static {
        HashMap map = new HashMap();
        PRIMITIVE_CLASSES = map;
        TAG = ReflectionUtils.class.getSimpleName();
        map.put("short", Short.TYPE);
        map.put(IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL, Integer.TYPE);
        map.put("long", Long.TYPE);
        map.put("double", Double.TYPE);
        map.put(TypedValues.Custom.S_FLOAT, Float.TYPE);
        map.put("char", Character.TYPE);
        map.put("boolean", Boolean.TYPE);
    }

    public static Object invoke(String str, String str2, String[] strArr, Object obj, Object[] objArr) {
        Method method;
        try {
            Class<?> cls = Class.forName(str);
            if (strArr == null || strArr.length == 0) {
                method = cls.getMethod(str2, new Class[0]);
            } else {
                method = cls.getMethod(str2, toClasses(strArr));
            }
            return method.invoke(obj, objArr);
        } catch (Exception e) {
            SDKLogger.m1852e(TAG, "Fail to post the " + str + "." + str2 + ", the error is " + e.getMessage());
            return null;
        }
    }

    public static <T> T newInstance(Class<T> cls, Class<?>[] clsArr, Object[] objArr) {
        if (clsArr != null) {
            try {
                if (clsArr.length != 0) {
                    return cls.getConstructor(clsArr).newInstance(objArr);
                }
            } catch (Exception e) {
                SDKLogger.m1852e(TAG, "Fail to create the instance of type " + cls.getName() + ", the error is " + e.getMessage());
                return null;
            }
        }
        return cls.newInstance();
    }

    public static Object newInstance(String str, String[] strArr, Object[] objArr) {
        try {
            return newInstance(Class.forName(str), toClasses(strArr), objArr);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            SDKLogger.m1852e(TAG, "Fail to create the instance of type " + str + ", the error is " + e2.getMessage());
            return null;
        }
    }

    public static Class<?>[] toClasses(String[] strArr) throws Exception {
        if (strArr == null) {
            return null;
        }
        Class<?>[] clsArr = new Class[strArr.length];
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            if (str.length() < 8) {
                clsArr[i] = PRIMITIVE_CLASSES.get(str);
            }
            if (clsArr[i] == null) {
                clsArr[i] = Class.forName(str);
            }
        }
        return clsArr;
    }

    public static Class<?> loadClassQuietly(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
