package com.qumeng.advlib.common;

import android.annotation.SuppressLint;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.qumeng.advlib.common.d */
/* JADX INFO: loaded from: classes6.dex */
public class C17417d {

    /* JADX INFO: renamed from: a */
    private final Object f64886a;

    /* JADX INFO: renamed from: b */
    private final boolean f64887b = true;

    /* JADX INFO: renamed from: com.qumeng.advlib.common.d$a */
    public class a implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f64888a;

        public a(boolean z) {
            this.f64888a = z;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            try {
                return C17417d.m76309a(C17417d.this.f64886a).m76331a(name, objArr).m76338c();
            } catch (ReflectException e) {
                if (this.f64888a) {
                    Map map = (Map) C17417d.this.f64886a;
                    int length = objArr == null ? 0 : objArr.length;
                    if (length == 0 && name.startsWith("get")) {
                        return map.get(C17417d.m76328h(name.substring(3)));
                    }
                    if (length == 0 && name.startsWith("is")) {
                        return map.get(C17417d.m76328h(name.substring(2)));
                    }
                    if (length == 1 && name.startsWith("set")) {
                        map.put(C17417d.m76328h(name.substring(3)), objArr[0]);
                        return null;
                    }
                }
                throw e;
            }
        }
    }

    /* JADX INFO: renamed from: com.qumeng.advlib.common.d$b */
    public class b {
        private b() {
        }
    }

    private C17417d(Class<?> cls) {
        this.f64886a = cls;
    }

    /* JADX INFO: renamed from: b */
    public static C17417d m76320b(String str, ClassLoader classLoader) throws ReflectException {
        return m76319b(m76312a(str, classLoader));
    }

    /* JADX INFO: renamed from: c */
    public static Class<?> m76324c(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        return cls.isPrimitive() ? Boolean.TYPE == cls ? Boolean.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : Byte.TYPE == cls ? Byte.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Character.TYPE == cls ? Character.class : Void.TYPE == cls ? Void.class : cls : cls;
    }

    /* JADX INFO: renamed from: d */
    private Field m76325d(String str) throws ReflectException {
        Class<?> clsM76340e = m76340e();
        try {
            return clsM76340e.getField(str);
        } catch (NoSuchFieldException e) {
            do {
                try {
                    return (Field) m76315a(clsM76340e.getDeclaredField(str));
                } catch (NoSuchFieldException unused) {
                    clsM76340e = clsM76340e.getSuperclass();
                }
            } while (clsM76340e != null);
            throw new ReflectException(e);
        }
    }

    /* JADX INFO: renamed from: e */
    private static Class<?> m76326e(String str) throws ReflectException {
        try {
            return Class.forName(str);
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* JADX INFO: renamed from: g */
    public static C17417d m76327g(String str) throws ReflectException {
        return m76319b(m76326e(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"DefaultLocale"})
    /* JADX INFO: renamed from: h */
    public static String m76328h(String str) {
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            return str.toLowerCase();
        }
        return str.substring(0, 1).toLowerCase() + str.substring(1);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C17417d) {
            return this.f64886a.equals(((C17417d) obj).m76338c());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public <T> T m76341f(String str) throws ReflectException {
        return (T) m76337c(str).m76338c();
    }

    public int hashCode() {
        return this.f64886a.hashCode();
    }

    public String toString() {
        return this.f64886a.toString();
    }

    /* JADX INFO: renamed from: b */
    public static C17417d m76319b(Class<?> cls) {
        return new C17417d(cls);
    }

    /* JADX INFO: renamed from: a */
    public static C17417d m76309a(Object obj) {
        return new C17417d(obj);
    }

    /* JADX INFO: renamed from: b */
    private static Object m76321b(Object obj) {
        return obj instanceof C17417d ? ((C17417d) obj).m76338c() : obj;
    }

    private C17417d(Object obj) {
        this.f64886a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static <T extends AccessibleObject> T m76315a(T t) {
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

    /* JADX INFO: renamed from: e */
    public Class<?> m76340e() {
        if (this.f64887b) {
            return (Class) this.f64886a;
        }
        return this.f64886a.getClass();
    }

    /* JADX INFO: renamed from: b */
    private static Class<?>[] m76323b(Object... objArr) {
        if (objArr == null) {
            return new Class[0];
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            clsArr[i] = obj == null ? b.class : obj.getClass();
        }
        return clsArr;
    }

    /* JADX INFO: renamed from: b */
    public Map<String, C17417d> m76336b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Class<?> clsM76340e = m76340e();
        do {
            for (Field field : clsM76340e.getDeclaredFields()) {
                if ((!this.f64887b) ^ Modifier.isStatic(field.getModifiers())) {
                    String name = field.getName();
                    if (!linkedHashMap.containsKey(name)) {
                        linkedHashMap.put(name, m76337c(name));
                    }
                }
            }
            clsM76340e = clsM76340e.getSuperclass();
        } while (clsM76340e != null);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    private static C17417d m76310a(Constructor<?> constructor, Object... objArr) throws ReflectException {
        try {
            return m76309a(((Constructor) m76315a(constructor)).newInstance(objArr));
        } catch (Throwable th) {
            throw new ReflectException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    private static C17417d m76311a(Method method, Object obj, Object... objArr) throws ReflectException {
        try {
            m76315a(method);
            if (method.getReturnType() == Void.TYPE) {
                method.invoke(obj, objArr);
                return m76309a(obj);
            }
            return m76309a(method.invoke(obj, objArr));
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* JADX INFO: renamed from: d */
    public Object m76339d() {
        return this.f64886a;
    }

    /* JADX INFO: renamed from: c */
    public <T> T m76338c() {
        return (T) this.f64886a;
    }

    /* JADX INFO: renamed from: c */
    public C17417d m76337c(String str) throws ReflectException {
        try {
            return m76309a(m76325d(str).get(this.f64886a));
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public C17417d m76335b(String str) throws ReflectException {
        return m76331a(str, new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    private static Class<?> m76312a(String str, ClassLoader classLoader) throws ReflectException {
        try {
            return Class.forName(str, true, classLoader);
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* JADX INFO: renamed from: b */
    private Method m76322b(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class<?> clsM76340e = m76340e();
        for (Method method : clsM76340e.getMethods()) {
            if (m76317a(method, str, clsArr)) {
                return method;
            }
        }
        do {
            for (Method method2 : clsM76340e.getDeclaredMethods()) {
                if (m76317a(method2, str, clsArr)) {
                    return method2;
                }
            }
            clsM76340e = clsM76340e.getSuperclass();
        } while (clsM76340e != null);
        throw new NoSuchMethodException("No similar method " + str + " with params " + Arrays.toString(clsArr) + " could be found on type " + m76340e() + ".");
    }

    /* JADX INFO: renamed from: a */
    public C17417d m76332a(Field field, Object obj) throws ReflectException {
        try {
            field.setAccessible(true);
            field.set(this.f64886a, m76321b(obj));
            return this;
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public C17417d m76330a(String str, Object obj) throws ReflectException {
        try {
            Field fieldM76325d = m76325d(str);
            fieldM76325d.setAccessible(true);
            fieldM76325d.set(this.f64886a, m76321b(obj));
            return this;
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public C17417d m76331a(String str, Object... objArr) throws ReflectException {
        Class<?>[] clsArrM76323b = m76323b(objArr);
        try {
            try {
                return m76311a(m76316a(str, clsArrM76323b), this.f64886a, objArr);
            } catch (NoSuchMethodException e) {
                throw new ReflectException(e);
            }
        } catch (NoSuchMethodException unused) {
            return m76311a(m76322b(str, clsArrM76323b), this.f64886a, objArr);
        }
    }

    /* JADX INFO: renamed from: a */
    private Method m76316a(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class<?> clsM76340e = m76340e();
        try {
            return clsM76340e.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            do {
                try {
                    return clsM76340e.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException unused2) {
                    clsM76340e = clsM76340e.getSuperclass();
                }
            } while (clsM76340e != null);
            throw new NoSuchMethodException();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m76317a(Method method, String str, Class<?>[] clsArr) {
        return method.getName().equals(str) && m76318a(method.getParameterTypes(), clsArr);
    }

    /* JADX INFO: renamed from: a */
    public C17417d m76329a() throws ReflectException {
        return m76333a(new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public C17417d m76333a(Object... objArr) throws ReflectException {
        Class<?>[] clsArrM76323b = m76323b(objArr);
        try {
            return m76310a(m76340e().getDeclaredConstructor(clsArrM76323b), objArr);
        } catch (NoSuchMethodException e) {
            for (Constructor<?> constructor : m76340e().getDeclaredConstructors()) {
                if (m76318a(constructor.getParameterTypes(), clsArrM76323b)) {
                    return m76310a(constructor, objArr);
                }
            }
            throw new ReflectException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public <P> P m76334a(Class<P> cls) {
        return (P) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(this.f64886a instanceof Map));
    }

    /* JADX INFO: renamed from: a */
    private boolean m76318a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr2.length; i++) {
            Class<?> cls = clsArr2[i];
            if (cls != b.class && (m76324c(cls) == null || !m76324c(clsArr[i]).isAssignableFrom(m76324c(clsArr2[i])))) {
                return false;
            }
        }
        return true;
    }
}
