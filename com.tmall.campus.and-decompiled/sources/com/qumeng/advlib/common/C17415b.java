package com.qumeng.advlib.common;

import androidx.annotation.Nullable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.qumeng.advlib.common.b */
/* JADX INFO: loaded from: classes6.dex */
public class C17415b {

    /* JADX INFO: renamed from: a */
    private static volatile C17415b f64878a;

    /* JADX INFO: renamed from: b */
    private static Map<String, Class> f64879b = new HashMap();

    /* JADX INFO: renamed from: com.qumeng.advlib.common.b$a */
    public class a implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f64880a;

        public a(String str) {
            this.f64880a = str;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                Method declaredMethod = ((Class) C17415b.f64879b.get(this.f64880a)).getDeclaredMethod(method.getName(), method.getParameterTypes());
                if (Modifier.isPrivate(declaredMethod.getModifiers())) {
                    declaredMethod.setAccessible(true);
                }
                return declaredMethod.invoke(null, objArr);
            } catch (Error e) {
                e.printStackTrace();
                return null;
            } catch (RuntimeException e2) {
                e2.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.qumeng.advlib.common.b$b */
    public class b implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f64882a;

        public b(Object obj) {
            this.f64882a = obj;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                Method method2 = this.f64882a.getClass().getMethod(method.getName(), method.getParameterTypes());
                return method2.invoke(Modifier.isStatic(method2.getModifiers()) ? null : this.f64882a, objArr);
            } catch (Error e) {
                e.printStackTrace();
                return null;
            } catch (RuntimeException e2) {
                e2.printStackTrace();
                return null;
            }
        }
    }

    private C17415b() {
    }

    /* JADX INFO: renamed from: c */
    public static C17415b m76298c() {
        if (f64878a == null) {
            synchronized (C17415b.class) {
                try {
                    if (f64878a == null) {
                        f64878a = new C17415b();
                    }
                } finally {
                }
            }
        }
        return f64878a;
    }

    /* JADX INFO: renamed from: b */
    public <T> Class<T> m76302b(Class cls) {
        return f64879b.get(cls.getName());
    }

    /* JADX INFO: renamed from: a */
    public void m76301a(Class cls, Class cls2) {
        f64879b.put(cls.getName(), cls2);
    }

    /* JADX INFO: renamed from: b */
    public void m76304b() {
        f64879b.clear();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public <T> T m76299a(Class<T> cls) {
        return (T) m76295a(cls, cls.getName());
    }

    /* JADX INFO: renamed from: b */
    public <T> T m76303b(Class<T> cls, Object... objArr) {
        return (T) m76296a(true, cls, objArr);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private <T> T m76295a(Class<T> cls, String str) {
        if (f64879b.get(str) == null) {
            return null;
        }
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(str));
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public <T> T m76300a(Class<T> cls, Object... objArr) {
        return (T) m76296a(false, cls, objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0049 A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #0 {all -> 0x0041, blocks: (B:6:0x0012, B:8:0x0015, B:10:0x001e, B:18:0x003b, B:13:0x0029, B:14:0x002e, B:16:0x0031, B:19:0x003e, B:22:0x0043, B:24:0x0049), top: B:33:0x0012 }] */
    @Nullable
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private <T> T m76296a(boolean z, Class<T> cls, Object... objArr) {
        Object objNewInstance;
        Class cls2 = f64879b.get(cls.getName());
        T t = null;
        if (cls2 == null) {
            return null;
        }
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    loop0: for (Constructor<?> constructor : cls2.getConstructors()) {
                        if (objArr.length == constructor.getParameterTypes().length) {
                            Class<?>[] parameterTypes = constructor.getParameterTypes();
                            for (int i = 0; i < parameterTypes.length; i++) {
                                if (!parameterTypes[i].isInstance(objArr[i])) {
                                    break;
                                }
                            }
                            objNewInstance = constructor.newInstance(objArr);
                        }
                    }
                } else {
                    objNewInstance = cls2.newInstance();
                }
                t = (T) objNewInstance;
                break loop0;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return (t == null || z) ? t : (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new b(t));
    }
}
