package com.p1574uc.webview.base;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.uc.webview.base.f */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23693f {

    /* JADX INFO: renamed from: a */
    private static volatile ClassLoader f74081a = C23693f.class.getClassLoader();

    /* JADX INFO: renamed from: a */
    public static Method m81564a(Class<?> cls, String str, Class<?>... clsArr) {
        Method declaredMethod = null;
        if (cls == null) {
            return null;
        }
        if (clsArr != null) {
            try {
                try {
                    declaredMethod = cls.getMethod(str, clsArr);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } catch (Throwable unused) {
                declaredMethod = cls.getDeclaredMethod(str, clsArr);
            }
        } else {
            Method[] methods = cls.getMethods();
            int length = methods.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                Method method = methods[i2];
                if (method.getName().equals(str)) {
                    declaredMethod = method;
                    break;
                }
                i2++;
            }
            if (declaredMethod == null) {
                Method[] declaredMethods = cls.getDeclaredMethods();
                int length2 = declaredMethods.length;
                while (true) {
                    if (i >= length2) {
                        break;
                    }
                    Method method2 = declaredMethods[i];
                    if (method2.getName().equals(str)) {
                        declaredMethod = method2;
                        break;
                    }
                    i++;
                }
            }
        }
        if (declaredMethod != null) {
            declaredMethod.setAccessible(true);
        }
        return declaredMethod;
    }

    /* JADX INFO: renamed from: a */
    public static <T> boolean m81566a(Class<T> cls, Class<? extends T> cls2, String str, Class<?>... clsArr) {
        Method methodM81564a = m81564a(cls2, str, clsArr);
        return (methodM81564a == null || methodM81564a.getDeclaringClass().equals(cls)) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static Object m81559a(Object obj, String str) {
        try {
            return m81567b(obj, str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m81560a(Object obj, String str, Class[] clsArr, Object[] objArr) {
        try {
            return m81568b(obj, str, clsArr, objArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Object m81569b(String str, String str2) throws Exception {
        return m81570b(str, str2, (Class[]) null, (Object[]) null);
    }

    /* JADX INFO: renamed from: b */
    public static Object m81567b(Object obj, String str) throws Exception {
        return m81568b(obj, str, (Class[]) null, new Object[0]);
    }

    /* JADX INFO: renamed from: b */
    public static Object m81568b(Object obj, String str, Class[] clsArr, Object[] objArr) throws Exception {
        if (obj == null) {
            return null;
        }
        return m81558a(obj, obj.getClass(), str, clsArr, objArr);
    }

    /* JADX INFO: renamed from: a */
    public static Object m81556a(Class<?> cls, String str, Class[] clsArr, Object[] objArr) throws Exception {
        return m81558a(null, cls, str, clsArr, objArr);
    }

    /* JADX INFO: renamed from: a */
    public static Object m81558a(Object obj, Class<?> cls, String str, Class[] clsArr, Object[] objArr) throws Exception {
        Method method;
        try {
            method = cls.getDeclaredMethod(str, clsArr);
        } catch (Throwable unused) {
            method = cls.getMethod(str, clsArr);
        }
        return m81561a(obj, method, objArr);
    }

    /* JADX INFO: renamed from: a */
    public static Object m81561a(Object obj, Method method, Object[] objArr) throws Exception {
        method.setAccessible(true);
        try {
            return method.invoke(obj, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof Exception) {
                throw ((Exception) targetException);
            }
            if (targetException instanceof Error) {
                throw ((Error) targetException);
            }
            throw new RuntimeException(targetException);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m81557a(ClassLoader classLoader, String str, String str2) throws Exception {
        return Class.forName(str, true, classLoader).getField(str2).get(null);
    }

    /* JADX INFO: renamed from: a */
    public static void m81565a(ClassLoader classLoader) {
        f74081a = classLoader;
    }

    /* JADX INFO: renamed from: a */
    public static Object m81562a(String str, String str2) {
        try {
            return m81570b(str, str2, (Class[]) null, (Object[]) null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m81563a(String str, String str2, Class[] clsArr, Object[] objArr) {
        try {
            return m81556a(Class.forName(str, true, f74081a), str2, clsArr, objArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Object m81570b(String str, String str2, Class[] clsArr, Object[] objArr) throws Exception {
        return m81556a(Class.forName(str, true, f74081a), str2, clsArr, objArr);
    }
}
