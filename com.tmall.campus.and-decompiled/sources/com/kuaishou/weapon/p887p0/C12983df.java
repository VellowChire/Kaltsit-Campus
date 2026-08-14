package com.kuaishou.weapon.p887p0;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.df */
/* JADX INFO: loaded from: classes5.dex */
public class C12983df {
    /* JADX INFO: renamed from: a */
    public static Object m58513a(String str, String str2) {
        return m58510a(Class.forName(str), (Object) null, str2);
    }

    /* JADX INFO: renamed from: a */
    public static Object m58510a(Class<?> cls, Object obj, String str) throws NoSuchFieldException {
        Field declaredField = cls.getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    /* JADX INFO: renamed from: a */
    public static Object m58512a(String str, Object obj, String str2, Object... objArr) {
        return m58511a(Class.forName(str), obj, str2, objArr);
    }

    /* JADX INFO: renamed from: a */
    private static Object m58511a(Class<?> cls, Object obj, String str, Object... objArr) throws NoSuchMethodException {
        Class<?>[] clsArr;
        if (objArr != null) {
            clsArr = new Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                clsArr[i] = objArr[i].getClass();
            }
        } else {
            clsArr = null;
        }
        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
        declaredMethod.setAccessible(true);
        return declaredMethod.invoke(obj, objArr);
    }

    /* JADX INFO: renamed from: a */
    public static Method m58514a(Class cls, String str, Object... objArr) {
        Class<?>[] clsArr;
        if (objArr != null) {
            try {
                clsArr = new Class[objArr.length];
                for (int i = 0; i < objArr.length; i++) {
                    clsArr[i] = objArr[i].getClass();
                }
            } catch (Exception unused) {
                return null;
            }
        } else {
            clsArr = null;
        }
        return cls.getDeclaredMethod(str, clsArr);
    }
}
