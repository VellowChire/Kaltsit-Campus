package com.alibaba.wireless.security.framework.utils;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* JADX INFO: renamed from: com.alibaba.wireless.security.framework.utils.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3504c {

    /* JADX INFO: renamed from: a */
    private final Object f4553a;

    /* JADX INFO: renamed from: b */
    private final boolean f4554b = false;

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.utils.c$a */
    public static class a {
        private a() {
        }
    }

    private C3504c(Object obj) {
        this.f4553a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static C3504c m2073a(Object obj) {
        return new C3504c(obj);
    }

    /* JADX INFO: renamed from: a */
    private static C3504c m2074a(Method method, Object obj, Object... objArr) throws C3505d {
        try {
            m2076a(method);
            if (method.getReturnType() != Void.TYPE) {
                return m2073a(method.invoke(obj, objArr));
            }
            method.invoke(obj, objArr);
            return m2073a(obj);
        } catch (Exception e) {
            throw new C3505d(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Class<?> m2075a(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        return cls.isPrimitive() ? Boolean.TYPE == cls ? Boolean.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : Byte.TYPE == cls ? Byte.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Character.TYPE == cls ? Character.class : Void.TYPE == cls ? Void.class : cls : cls;
    }

    /* JADX INFO: renamed from: a */
    public static <T extends AccessibleObject> T m2076a(T t) {
        if (t == null) {
            return null;
        }
        if (t instanceof Member) {
            Member member = (Member) t;
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                return t;
            }
        }
        if (!t.isAccessible()) {
            t.setAccessible(true);
        }
        return t;
    }

    /* JADX INFO: renamed from: a */
    private Method m2077a(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class<?> clsM2084b = m2084b();
        try {
            return clsM2084b.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            do {
                try {
                    return clsM2084b.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException unused2) {
                    clsM2084b = clsM2084b.getSuperclass();
                }
            } while (clsM2084b != null);
            throw new NoSuchMethodException();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m2078a(Method method, String str, Class<?>[] clsArr) {
        return method.getName().equals(str) && m2079a(method.getParameterTypes(), clsArr);
    }

    /* JADX INFO: renamed from: a */
    private boolean m2079a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr2.length; i++) {
            if (clsArr2[i] != a.class && !m2075a(clsArr[i]).isAssignableFrom(m2075a(clsArr2[i]))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static Class<?>[] m2080a(Object... objArr) {
        if (objArr == null) {
            return new Class[0];
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            clsArr[i] = obj == null ? a.class : obj.getClass();
        }
        return clsArr;
    }

    /* JADX INFO: renamed from: b */
    private Method m2081b(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class<?> clsM2084b = m2084b();
        for (Method method : clsM2084b.getMethods()) {
            if (m2078a(method, str, clsArr)) {
                return method;
            }
        }
        do {
            for (Method method2 : clsM2084b.getDeclaredMethods()) {
                if (m2078a(method2, str, clsArr)) {
                    return method2;
                }
            }
            clsM2084b = clsM2084b.getSuperclass();
        } while (clsM2084b != null);
        throw new NoSuchMethodException("No similar method " + str + " with params " + Arrays.toString(clsArr) + " could be found on type " + m2084b() + ".");
    }

    /* JADX INFO: renamed from: a */
    public C3504c m2082a(String str, Object... objArr) throws C3505d {
        Class<?>[] clsArrM2080a = m2080a(objArr);
        try {
            try {
                return m2074a(m2077a(str, clsArrM2080a), this.f4553a, objArr);
            } catch (NoSuchMethodException e) {
                throw new C3505d(e);
            }
        } catch (NoSuchMethodException unused) {
            return m2074a(m2081b(str, clsArrM2080a), this.f4553a, objArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public <T> T m2083a() {
        return (T) this.f4553a;
    }

    /* JADX INFO: renamed from: b */
    public Class<?> m2084b() {
        return this.f4554b ? (Class) this.f4553a : this.f4553a.getClass();
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3504c) {
            return this.f4553a.equals(((C3504c) obj).m2083a());
        }
        return false;
    }

    public int hashCode() {
        return this.f4553a.hashCode();
    }

    public String toString() {
        return this.f4553a.toString();
    }
}
