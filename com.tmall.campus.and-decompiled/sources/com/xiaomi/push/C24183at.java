package com.xiaomi.push;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: renamed from: com.xiaomi.push.at */
/* JADX INFO: loaded from: classes8.dex */
public class C24183at implements InterfaceC24182as, InvocationHandler {

    /* JADX INFO: renamed from: a */
    public static final String[][] f76082a = {new String[]{"com.bun.supplier.IIdentifierListener", "com.bun.supplier.IdSupplier"}, new String[]{"com.bun.miitmdid.core.IIdentifierListener", "com.bun.miitmdid.supplier.IdSupplier"}};

    /* JADX INFO: renamed from: a */
    public Context f76085a;

    /* JADX INFO: renamed from: a */
    public Class f76087a = null;

    /* JADX INFO: renamed from: b */
    public Class f76090b = null;

    /* JADX INFO: renamed from: a */
    public Method f76089a = null;

    /* JADX INFO: renamed from: b */
    public Method f76091b = null;

    /* JADX INFO: renamed from: c */
    public Method f76092c = null;

    /* JADX INFO: renamed from: d */
    public Method f76093d = null;

    /* JADX INFO: renamed from: e */
    public Method f76094e = null;

    /* JADX INFO: renamed from: f */
    public Method f76095f = null;

    /* JADX INFO: renamed from: g */
    public Method f76096g = null;

    /* JADX INFO: renamed from: a */
    public final Object f76088a = new Object();

    /* JADX INFO: renamed from: a */
    public volatile int f76083a = 0;

    /* JADX INFO: renamed from: a */
    public volatile long f76084a = 0;

    /* JADX INFO: renamed from: a */
    public volatile a f76086a = null;

    /* JADX INFO: renamed from: com.xiaomi.push.at$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public Boolean f76098a;

        /* JADX INFO: renamed from: a */
        public String f76099a;

        /* JADX INFO: renamed from: b */
        public String f76100b;

        /* JADX INFO: renamed from: c */
        public String f76101c;

        /* JADX INFO: renamed from: d */
        public String f76102d;

        public a() {
            this.f76098a = null;
            this.f76099a = null;
            this.f76100b = null;
            this.f76101c = null;
            this.f76102d = null;
        }

        /* JADX INFO: renamed from: a */
        public boolean m84084a() {
            if (!TextUtils.isEmpty(this.f76099a) || !TextUtils.isEmpty(this.f76100b) || !TextUtils.isEmpty(this.f76101c) || !TextUtils.isEmpty(this.f76102d)) {
                this.f76098a = Boolean.TRUE;
            }
            return this.f76098a != null;
        }
    }

    public C24183at(Context context) {
        this.f76085a = context.getApplicationContext();
        m84082a(context);
        m84083b(context);
    }

    /* JADX INFO: renamed from: a */
    public static Class<?> m84075a(Context context, String str) {
        try {
            return C24526t.m86352a(context, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m84076a(Method method, Object obj, Object... objArr) {
        if (method == null) {
            return null;
        }
        try {
            T t = (T) method.invoke(obj, objArr);
            if (t != null) {
                return t;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Method m84077a(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls == null) {
            return null;
        }
        try {
            return cls.getMethod(str, clsArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m84078a() {
        synchronized (this.f76088a) {
            try {
                this.f76088a.notifyAll();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m84079a(String str) {
        if (this.f76086a != null) {
            return;
        }
        long j = this.f76084a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - Math.abs(j);
        int i = this.f76083a;
        if (jElapsedRealtime > C3774b.f5560a && i < 3) {
            synchronized (this.f76088a) {
                try {
                    if (this.f76084a == j && this.f76083a == i) {
                        m84081b("retry, current count is " + i);
                        this.f76083a = this.f76083a + 1;
                        m84083b(this.f76085a);
                        j = this.f76084a;
                        jElapsedRealtime = SystemClock.elapsedRealtime() - Math.abs(j);
                    }
                } finally {
                }
            }
        }
        if (this.f76086a != null || j < 0 || jElapsedRealtime > C3774b.f5560a || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        synchronized (this.f76088a) {
            if (this.f76086a == null) {
                try {
                    m84081b(str + " wait...");
                    this.f76088a.wait(C3774b.f5560a);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84080a(Object obj) {
        return (obj instanceof Boolean) || (obj instanceof Character) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Double);
    }

    /* JADX INFO: renamed from: b */
    public static void m84081b(String str) {
        AbstractC24090b.m83710a("mdid:" + str);
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: a */
    public String mo84065a() {
        m84079a("getUDID");
        if (this.f76086a == null) {
            return null;
        }
        return this.f76086a.f76099a;
    }

    /* JADX INFO: renamed from: a */
    public final void m84082a(Context context) {
        Class<?> clsM84075a = m84075a(context, "com.bun.miitmdid.core.MdidSdk");
        Class<?> cls = null;
        Class<?> cls2 = null;
        int i = 0;
        while (true) {
            String[][] strArr = f76082a;
            if (i >= strArr.length) {
                break;
            }
            String[] strArr2 = strArr[i];
            Class<?> clsM84075a2 = m84075a(context, strArr2[0]);
            Class<?> clsM84075a3 = m84075a(context, strArr2[1]);
            if (clsM84075a2 != null && clsM84075a3 != null) {
                m84081b("found class in index " + i);
                cls2 = clsM84075a3;
                cls = clsM84075a2;
                break;
            }
            i++;
            cls2 = clsM84075a3;
            cls = clsM84075a2;
        }
        this.f76087a = clsM84075a;
        this.f76089a = m84077a(clsM84075a, "InitSdk", (Class<?>[]) new Class[]{Context.class, cls});
        this.f76090b = cls;
        this.f76091b = m84077a(cls2, "getUDID", (Class<?>[]) new Class[0]);
        this.f76092c = m84077a(cls2, "getOAID", (Class<?>[]) new Class[0]);
        this.f76093d = m84077a(cls2, "getVAID", (Class<?>[]) new Class[0]);
        this.f76094e = m84077a(cls2, "getAAID", (Class<?>[]) new Class[0]);
        this.f76095f = m84077a(cls2, "isSupported", (Class<?>[]) new Class[0]);
        this.f76096g = m84077a(cls2, "shutDown", (Class<?>[]) new Class[0]);
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: a */
    public boolean mo84068a() {
        m84079a("isSupported");
        return this.f76086a != null && Boolean.TRUE.equals(this.f76086a.f76098a);
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: b */
    public String mo84069b() {
        m84079a("getOAID");
        if (this.f76086a == null) {
            return null;
        }
        return this.f76086a.f76100b;
    }

    /* JADX INFO: renamed from: b */
    public final void m84083b(Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = -jElapsedRealtime;
        Class cls = this.f76090b;
        if (cls != null) {
            try {
                ClassLoader classLoader = cls.getClassLoader();
                if (classLoader == null) {
                    classLoader = context.getClassLoader();
                }
                m84076a(this.f76089a, this.f76087a.newInstance(), context, Proxy.newProxyInstance(classLoader, new Class[]{this.f76090b}, this));
            } catch (Throwable th) {
                m84081b("call init sdk error:" + th);
                jElapsedRealtime = j;
            }
        } else {
            jElapsedRealtime = j;
        }
        this.f76084a = jElapsedRealtime;
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: c */
    public String mo84071c() {
        m84079a("getVAID");
        if (this.f76086a == null) {
            return null;
        }
        return this.f76086a.f76101c;
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: d */
    public String mo84072d() {
        m84079a("getAAID");
        if (this.f76086a == null) {
            return null;
        }
        return this.f76086a.f76102d;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        this.f76084a = SystemClock.elapsedRealtime();
        if (objArr != null) {
            a aVar = new a();
            int length = objArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Object obj2 = objArr[i];
                if (obj2 != null && !m84080a(obj2)) {
                    aVar.f76099a = (String) m84076a(this.f76091b, obj2, new Object[0]);
                    aVar.f76100b = (String) m84076a(this.f76092c, obj2, new Object[0]);
                    aVar.f76101c = (String) m84076a(this.f76093d, obj2, new Object[0]);
                    aVar.f76102d = (String) m84076a(this.f76094e, obj2, new Object[0]);
                    aVar.f76098a = (Boolean) m84076a(this.f76095f, obj2, new Object[0]);
                    m84076a(this.f76096g, obj2, new Object[0]);
                    if (aVar.m84084a()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("has get succ, check duplicate:");
                        sb.append(this.f76086a != null);
                        m84081b(sb.toString());
                        synchronized (C24183at.class) {
                            try {
                                if (this.f76086a == null) {
                                    this.f76086a = aVar;
                                }
                            } finally {
                            }
                        }
                    }
                }
                i++;
            }
        }
        m84078a();
        return null;
    }
}
