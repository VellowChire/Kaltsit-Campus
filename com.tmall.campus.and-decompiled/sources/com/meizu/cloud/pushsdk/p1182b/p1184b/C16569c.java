package com.meizu.cloud.pushsdk.p1182b.p1184b;

import com.meizu.cloud.pushinternal.DebugLogger;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.b.c */
/* JADX INFO: loaded from: classes5.dex */
public class C16569c {

    /* JADX INFO: renamed from: a */
    public static final HashMap<String, Method> f61561a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    public final C16567a f61562b;

    /* JADX INFO: renamed from: c */
    public final String f61563c;

    /* JADX INFO: renamed from: d */
    public Class<?>[] f61564d;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.b.c$a */
    public class a {
    }

    public C16569c(C16567a c16567a, String str, Class<?>... clsArr) {
        this.f61562b = c16567a;
        this.f61563c = str;
        this.f61564d = clsArr;
    }

    /* JADX INFO: renamed from: a */
    public <T> C16570d<T> m72415a(Object obj, Object... objArr) {
        C16570d<T> c16570d = new C16570d<>();
        try {
            String strM72421b = m72421b();
            Method methodM72418a = f61561a.get(strM72421b);
            if (methodM72418a == null) {
                if (this.f61564d.length == objArr.length) {
                    methodM72418a = this.f61562b.m72413a().getMethod(this.f61563c, this.f61564d);
                } else {
                    if (objArr.length > 0) {
                        this.f61564d = new Class[objArr.length];
                        for (int i = 0; i < objArr.length; i++) {
                            this.f61564d[i] = objArr[i].getClass();
                        }
                    }
                    methodM72418a = m72418a();
                }
                f61561a.put(strM72421b, methodM72418a);
            }
            methodM72418a.setAccessible(true);
            c16570d.f61566b = (T) methodM72418a.invoke(obj, objArr);
            c16570d.f61565a = true;
        } catch (Exception e) {
            DebugLogger.m72306e("ReflectMethod", "invoke", e);
        }
        return c16570d;
    }

    /* JADX INFO: renamed from: a */
    public <T> C16570d<T> m72416a(Object... objArr) {
        try {
            return m72415a(this.f61562b.m72413a(), objArr);
        } catch (ClassNotFoundException unused) {
            return new C16570d<>();
        }
    }

    /* JADX INFO: renamed from: a */
    public final Class<?> m72417a(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        return cls.isPrimitive() ? Boolean.TYPE == cls ? Boolean.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : Byte.TYPE == cls ? Byte.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Character.TYPE == cls ? Character.class : Void.TYPE == cls ? Void.class : cls : cls;
    }

    /* JADX INFO: renamed from: a */
    public final Method m72418a() throws NoSuchMethodException, ClassNotFoundException {
        Class<?> clsM72413a = this.f61562b.m72413a();
        for (Method method : clsM72413a.getMethods()) {
            if (m72419a(method, this.f61563c, this.f61564d)) {
                return method;
            }
        }
        for (Method method2 : clsM72413a.getDeclaredMethods()) {
            if (m72419a(method2, this.f61563c, this.f61564d)) {
                return method2;
            }
        }
        throw new NoSuchMethodException("No similar method " + this.f61563c + " with params " + Arrays.toString(this.f61564d) + " could be found on type " + clsM72413a);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m72419a(Method method, String str, Class<?>[] clsArr) {
        return method.getName().equals(str) && m72420a(method.getParameterTypes(), clsArr);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m72420a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr2.length; i++) {
            if (clsArr2[i] != a.class && !m72417a(clsArr[i]).isAssignableFrom(m72417a(clsArr2[i]))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final String m72421b() throws ClassNotFoundException {
        StringBuilder sb = new StringBuilder(this.f61562b.m72413a().getName());
        sb.append(this.f61563c);
        for (Class<?> cls : this.f61564d) {
            sb.append(cls.getName());
        }
        return sb.toString();
    }
}
