package com.xiaomi.push;

import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.bi */
/* JADX INFO: loaded from: classes8.dex */
public class C24199bi {

    /* JADX INFO: renamed from: a */
    public static final Map<Class<?>, Class<?>> f76156a;

    /* JADX INFO: renamed from: com.xiaomi.push.bi$a */
    public static class a<T> {

        /* JADX INFO: renamed from: a */
        public final Class<? extends T> f76157a;

        /* JADX INFO: renamed from: a */
        public final T f76158a;
    }

    static {
        HashMap map = new HashMap();
        f76156a = map;
        Class cls = Boolean.TYPE;
        map.put(Boolean.class, cls);
        Class cls2 = Byte.TYPE;
        map.put(Byte.class, cls2);
        Class cls3 = Character.TYPE;
        map.put(Character.class, cls3);
        Class cls4 = Short.TYPE;
        map.put(Short.class, cls4);
        Class cls5 = Integer.TYPE;
        map.put(Integer.class, cls5);
        Class cls6 = Float.TYPE;
        map.put(Float.class, cls6);
        Class cls7 = Long.TYPE;
        map.put(Long.class, cls7);
        Class cls8 = Double.TYPE;
        map.put(Double.class, cls8);
        map.put(cls, cls);
        map.put(cls2, cls2);
        map.put(cls3, cls3);
        map.put(cls4, cls4);
        map.put(cls5, cls5);
        map.put(cls6, cls6);
        map.put(cls7, cls7);
        map.put(cls8, cls8);
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m84161a(Class<? extends Object> cls, Object obj, String str) throws NoSuchFieldException {
        Field declaredField = null;
        while (declaredField == null) {
            try {
                declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
            }
            if (cls == null) {
                throw new NoSuchFieldException();
            }
        }
        declaredField.setAccessible(true);
        return (T) declaredField.get(obj);
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m84162a(Class<? extends Object> cls, String str) {
        try {
            return (T) m84161a(cls, (Object) null, str);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("Meet exception when call getStaticField '");
            sb.append(str);
            sb.append("' in ");
            sb.append(cls != null ? cls.getSimpleName() : "");
            sb.append(", ");
            sb.append(e);
            Log.w("JavaCalls", sb.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m84163a(Class<?> cls, String str, Object... objArr) {
        return (T) m84168a(cls, str, m84172a(objArr)).invoke(null, m84173a(objArr));
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m84164a(Object obj, String str) {
        try {
            return (T) m84161a((Class<? extends Object>) obj.getClass(), obj, str);
        } catch (Exception e) {
            Log.w("JavaCalls", "Meet exception when call getField '" + str + "' in " + obj + ", " + e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m84165a(Object obj, String str, Object... objArr) {
        try {
            return (T) m84174b(obj, str, objArr);
        } catch (Exception e) {
            Log.w("JavaCalls", "Meet exception when call Method '" + str + "' in " + obj + ", " + e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m84166a(String str, String str2) {
        try {
            return (T) m84161a((Class<? extends Object>) C24526t.m86352a(null, str), (Object) null, str2);
        } catch (Exception e) {
            Log.w("JavaCalls", "Meet exception when call getStaticField '" + str2 + "' in " + str + ", " + e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m84167a(String str, String str2, Object... objArr) {
        try {
            return (T) m84163a(C24526t.m86352a(null, str), str2, objArr);
        } catch (Exception e) {
            Log.w("JavaCalls", "Meet exception when call Method '" + str2 + "' in " + str + ", " + e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Method m84168a(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException {
        Method methodM84169a = m84169a(cls.getDeclaredMethods(), str, clsArr);
        if (methodM84169a != null) {
            methodM84169a.setAccessible(true);
            return methodM84169a;
        }
        if (cls.getSuperclass() != null) {
            return m84168a((Class<?>) cls.getSuperclass(), str, clsArr);
        }
        throw new NoSuchMethodException();
    }

    /* JADX INFO: renamed from: a */
    public static Method m84169a(Method[] methodArr, String str, Class<?>[] clsArr) {
        if (str == null) {
            throw new NullPointerException("Method name must not be null.");
        }
        for (Method method : methodArr) {
            if (method.getName().equals(str) && m84171a(method.getParameterTypes(), clsArr)) {
                return method;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m84170a(Object obj, String str, Object obj2) {
        try {
            m84175b(obj, str, obj2);
        } catch (Exception e) {
            Log.w("JavaCalls", "Meet exception when call setField '" + str + "' in " + obj + ", " + e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84171a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr == null) {
            return clsArr2 == null || clsArr2.length == 0;
        }
        if (clsArr2 == null) {
            return clsArr.length == 0;
        }
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr.length; i++) {
            Class<?> cls = clsArr2[i];
            if (cls != null && !clsArr[i].isAssignableFrom(cls)) {
                Map<Class<?>, Class<?>> map = f76156a;
                if (!map.containsKey(clsArr[i]) || !map.get(clsArr[i]).equals(map.get(clsArr2[i]))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static Class<?>[] m84172a(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null || !(obj instanceof a)) {
                clsArr[i] = obj == null ? null : obj.getClass();
            } else {
                clsArr[i] = ((a) obj).f76157a;
            }
        }
        return clsArr;
    }

    /* JADX INFO: renamed from: a */
    public static Object[] m84173a(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Object[] objArr2 = new Object[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null || !(obj instanceof a)) {
                objArr2[i] = obj;
            } else {
                objArr2[i] = ((a) obj).f76158a;
            }
        }
        return objArr2;
    }

    /* JADX INFO: renamed from: b */
    public static <T> T m84174b(Object obj, String str, Object... objArr) {
        return (T) m84168a(obj.getClass(), str, m84172a(objArr)).invoke(obj, m84173a(objArr));
    }

    /* JADX INFO: renamed from: b */
    public static void m84175b(Object obj, String str, Object obj2) throws IllegalAccessException, NoSuchFieldException {
        Class<?> superclass = obj.getClass();
        Field declaredField = null;
        while (declaredField == null) {
            try {
                declaredField = superclass.getDeclaredField(str);
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
            }
            if (superclass == null) {
                throw new NoSuchFieldException();
            }
        }
        declaredField.setAccessible(true);
        declaredField.set(obj, obj2);
    }
}
