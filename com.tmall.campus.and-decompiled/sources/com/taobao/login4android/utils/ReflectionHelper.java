package com.taobao.login4android.utils;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class ReflectionHelper {
    public static <T> T invokeMethod(Class cls, Method method, Object... objArr) {
        if (method == null) {
            return null;
        }
        try {
            return (T) method.invoke(cls, objArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
