package com.baidu.mobads.sdk.internal;

import android.content.Context;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.au */
/* JADX INFO: loaded from: classes2.dex */
public class C5714au {

    /* JADX INFO: renamed from: c */
    private static volatile Map<String, C5714au> f21114c = new HashMap();

    /* JADX INFO: renamed from: a */
    private Class<?> f21115a;

    /* JADX INFO: renamed from: b */
    private Method[] f21116b;

    /* JADX INFO: renamed from: a */
    public static C5714au m18038a(Context context, String str) {
        if (!f21114c.containsKey(str) || f21114c.get(str).f21115a == null) {
            synchronized (C5714au.class) {
                try {
                    if (!f21114c.containsKey(str) || f21114c.get(str).f21115a == null) {
                        f21114c.put(str, new C5714au(context, str));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f21114c.get(str);
    }

    private C5714au(Context context, String str) {
        this.f21116b = null;
        try {
            Class<?> cls = Class.forName(str, true, C5742bu.m18281a(context));
            this.f21115a = cls;
            this.f21116b = cls.getMethods();
        } catch (Throwable th) {
            C5743bv.m18291a().m18296a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public Object m18040a(Class<?>[] clsArr, Object... objArr) {
        Constructor<?> constructor;
        if (objArr != null) {
            try {
                if (objArr.length == 0) {
                    constructor = this.f21115a.getConstructor(new Class[0]);
                } else {
                    constructor = this.f21115a.getConstructor(clsArr);
                }
            } catch (Throwable th) {
                C5743bv.m18291a().m18296a(th);
                return null;
            }
        } else {
            constructor = this.f21115a.getConstructor(new Class[0]);
        }
        return constructor.newInstance(objArr);
    }

    /* JADX INFO: renamed from: a */
    public void m18041a(Object obj, String str, Object... objArr) {
        try {
            Method methodM18039a = m18039a(str);
            if (methodM18039a != null) {
                if (objArr == null || objArr.length == 0) {
                    methodM18039a.invoke(obj, new Object[0]);
                } else {
                    methodM18039a.invoke(obj, objArr);
                }
            }
        } catch (Throwable th) {
            C5743bv.m18291a().m18296a(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public Object m18042b(Object obj, String str, Object... objArr) {
        try {
            Method methodM18039a = m18039a(str);
            if (methodM18039a == null) {
                return null;
            }
            if (objArr != null && objArr.length != 0) {
                return methodM18039a.invoke(obj, objArr);
            }
            return methodM18039a.invoke(obj, new Object[0]);
        } catch (Throwable th) {
            C5743bv.m18291a().m18296a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public String m18043c(Object obj, String str, Object... objArr) {
        Object objInvoke;
        try {
            Method methodM18039a = m18039a(str);
            if (methodM18039a == null) {
                return null;
            }
            if (objArr == null || objArr.length == 0) {
                objInvoke = methodM18039a.invoke(obj, new Object[0]);
            } else {
                objInvoke = methodM18039a.invoke(obj, objArr);
            }
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
            return null;
        } catch (Throwable th) {
            C5743bv.m18291a().m18296a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private Method m18039a(String str) {
        Method[] methodArr = this.f21116b;
        if (methodArr == null) {
            return null;
        }
        for (Method method : methodArr) {
            if (method.getName().equals(str)) {
                method.setAccessible(true);
                return method;
            }
        }
        return null;
    }
}
