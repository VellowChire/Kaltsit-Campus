package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.av */
/* JADX INFO: loaded from: classes2.dex */
public class C5715av {

    /* JADX INFO: renamed from: a */
    static C5743bv f21117a = C5743bv.m18291a();

    /* JADX INFO: renamed from: b */
    private static final String f21118b = "com.baidu.mobads.sdk.internal.av";

    /* JADX INFO: renamed from: a */
    public static Class<?> m18045a(String str, ClassLoader classLoader) {
        if (classLoader != null) {
            try {
                return classLoader.loadClass(str);
            } catch (Exception e) {
                f21117a.m18294a(f21118b, Log.getStackTraceString(e));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static Class<?> m18044a(String str) {
        try {
            return Class.forName(str);
        } catch (Exception e) {
            f21117a.m18301b(f21118b, Log.getStackTraceString(e));
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m18053a(String str, ClassLoader classLoader, String str2, Class[] clsArr, Object[] objArr) {
        try {
            Class<?> clsM18045a = m18045a(str, classLoader);
            if (clsM18045a == null) {
                return null;
            }
            Method declaredMethod = clsM18045a.getDeclaredMethod(str2, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, objArr);
        } catch (Exception e) {
            f21117a.m18301b(f21118b, Log.getStackTraceString(e));
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18060a(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            return cls.getDeclaredMethod(str, clsArr) != null;
        } catch (NoSuchMethodException unused) {
            return false;
        } catch (Exception e) {
            f21117a.m18301b(f21118b, Log.getStackTraceString(e));
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m18050a(Object obj, String str) {
        Field fieldM18063b = m18063b(obj, str);
        if (fieldM18063b == null) {
            return null;
        }
        fieldM18063b.setAccessible(true);
        try {
            return fieldM18063b.get(obj);
        } catch (Exception e) {
            f21117a.m18301b(f21118b, Log.getStackTraceString(e));
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m18048a(Class cls, String str) {
        Field fieldM18062b = m18062b((Class<?>) cls, str);
        if (fieldM18062b == null) {
            return null;
        }
        fieldM18062b.setAccessible(true);
        try {
            return fieldM18062b.get(cls);
        } catch (Exception e) {
            f21117a.m18301b(f21118b, Log.getStackTraceString(e));
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Field m18063b(Object obj, String str) {
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            try {
                return superclass.getDeclaredField(str);
            } catch (Exception e) {
                f21117a.m18301b(f21118b, Log.getStackTraceString(e));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static Field m18062b(Class<?> cls, String str) {
        while (cls != Object.class) {
            try {
                return cls.getDeclaredField(str);
            } catch (Exception e) {
                f21117a.m18301b(f21118b, Log.getStackTraceString(e));
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static Method m18064b(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
            if (declaredMethod == null) {
                return null;
            }
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Exception e) {
            f21117a.m18301b(f21118b, Log.getStackTraceString(e));
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m18052a(Object obj, String str, Object... objArr) {
        try {
            return m18047a(obj.getClass(), obj, str, m18061a(objArr), objArr);
        } catch (Exception e) {
            f21117a.m18301b(f21118b, Log.getStackTraceString(e));
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Class<?>[] m18061a(Object... objArr) {
        try {
            int length = objArr.length;
            Class<?>[] clsArr = new Class[length];
            for (int i = 0; i < length; i++) {
                clsArr[i] = objArr[i].getClass();
            }
            return clsArr;
        } catch (Exception e) {
            f21117a.m18301b(f21118b, Log.getStackTraceString(e));
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m18051a(Object obj, String str, Class<?>[] clsArr, Object[] objArr) {
        try {
            return m18047a(obj.getClass(), obj, str, clsArr, objArr);
        } catch (Exception e) {
            f21117a.m18301b(f21118b, Log.getStackTraceString(e));
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m18047a(Class<?> cls, Object obj, String str, Class<?>[] clsArr, Object[] objArr) {
        try {
            if (m18060a(cls, str, clsArr)) {
                return m18064b(cls, str, clsArr).invoke(obj, objArr);
            }
            return null;
        } catch (Exception e) {
            f21117a.m18301b(f21118b, Log.getStackTraceString(e));
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m18055a(String str, ClassLoader classLoader, Class<?>[] clsArr, Object... objArr) {
        try {
            Class<?> clsM18045a = m18045a(str, classLoader);
            if (clsM18045a != null) {
                return clsM18045a.getDeclaredConstructor(clsArr).newInstance(objArr);
            }
            return null;
        } catch (Exception e) {
            f21117a.m18301b(f21118b, Log.getStackTraceString(e));
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m18059a(String str, Class<?>[] clsArr, Object... objArr) {
        try {
            Class<?> clsM18044a = m18044a(str);
            if (clsM18044a != null) {
                return clsM18044a.getDeclaredConstructor(clsArr).newInstance(objArr);
            }
            return null;
        } catch (Exception e) {
            f21117a.m18301b(f21118b, Log.getStackTraceString(e));
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m18054a(String str, ClassLoader classLoader, InvocationHandler invocationHandler) {
        Class<?> clsM18045a = m18045a(str, classLoader);
        if (clsM18045a != null) {
            return Proxy.newProxyInstance(clsM18045a.getClassLoader(), new Class[]{clsM18045a}, invocationHandler);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static Object m18058a(String str, InvocationHandler invocationHandler) {
        Class<?> clsM18044a = m18044a(str);
        if (clsM18044a != null) {
            return Proxy.newProxyInstance(clsM18044a.getClassLoader(), new Class[]{clsM18044a}, invocationHandler);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static Object m18056a(String str, Object obj, ClassLoader classLoader, String str2, Class<?>[] clsArr, Object... objArr) {
        Method declaredMethod;
        try {
            Class<?> clsM18045a = m18045a(str, classLoader);
            if (clsM18045a == null || (declaredMethod = clsM18045a.getDeclaredMethod(str2, clsArr)) == null) {
                return null;
            }
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(obj, objArr);
        } catch (Exception e) {
            f21117a.m18301b(f21118b, Log.getStackTraceString(e));
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m18057a(String str, Object obj, String str2, Class<?>[] clsArr, Object... objArr) {
        Method declaredMethod;
        try {
            Class<?> clsM18044a = m18044a(str);
            if (clsM18044a == null || (declaredMethod = clsM18044a.getDeclaredMethod(str2, clsArr)) == null) {
                return null;
            }
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(obj, objArr);
        } catch (Exception e) {
            f21117a.m18301b(f21118b, Log.getStackTraceString(e));
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m18049a(ClassLoader classLoader, String str, String str2) {
        try {
            return m18048a((Class) Class.forName(str, true, classLoader), str2);
        } catch (Exception e) {
            f21117a.m18301b(f21118b, Log.getStackTraceString(e));
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ClassLoader m18046a(Context context) {
        return C5708ao.m17999a(C5750cb.m18336a(context), context.getFilesDir().getAbsolutePath(), (String) null, C5715av.class.getClassLoader());
    }
}
