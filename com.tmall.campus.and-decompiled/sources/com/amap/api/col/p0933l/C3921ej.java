package com.amap.api.col.p0933l;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.amap.api.col.3l.ej */
/* JADX INFO: compiled from: MethodCallHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3921ej {

    /* JADX INFO: renamed from: b */
    public boolean f6449b = false;

    /* JADX INFO: renamed from: a */
    public ArrayList<a> f6448a = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public final synchronized void m4121a() {
        Method declaredMethod;
        if (this.f6449b) {
            return;
        }
        this.f6449b = true;
        for (int i = 0; i < this.f6448a.size(); i++) {
            a aVar = this.f6448a.get(i);
            try {
                try {
                    try {
                        if (aVar.f6451b != null) {
                            Class<?> cls = aVar.f6451b.getClass();
                            try {
                                declaredMethod = cls.getDeclaredMethod(aVar.f6450a, aVar.f6452c);
                            } catch (NoSuchMethodException unused) {
                                if (aVar.f6452c.length > 0) {
                                    Class<?>[] clsArr = new Class[aVar.f6452c.length];
                                    for (int i2 = 0; i2 < aVar.f6452c.length; i2++) {
                                        if (aVar.f6452c[i2].getInterfaces().length > 0) {
                                            clsArr[i2] = aVar.f6452c[i2].getInterfaces()[0];
                                        }
                                    }
                                    declaredMethod = cls.getDeclaredMethod(aVar.f6450a, clsArr);
                                } else {
                                    declaredMethod = null;
                                }
                            }
                            if (declaredMethod != null) {
                                declaredMethod.setAccessible(true);
                                declaredMethod.invoke(aVar.f6451b, aVar.f6453d);
                            }
                        }
                    } catch (NoSuchMethodException e) {
                        e.printStackTrace();
                    }
                } catch (IllegalAccessException e2) {
                    e2.printStackTrace();
                } catch (SecurityException e3) {
                    e3.printStackTrace();
                }
            } catch (IllegalArgumentException e4) {
                e4.printStackTrace();
            } catch (InvocationTargetException e5) {
                e5.printStackTrace();
            }
        }
        this.f6448a.clear();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m4122a(Object obj, Object... objArr) {
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace != null && stackTrace.length >= 3) {
                this.f6448a.add(new a(obj, stackTrace[3].getMethodName(), objArr));
            }
        } catch (Throwable unused) {
        }
        this.f6449b = false;
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.ej$a */
    /* JADX INFO: compiled from: MethodCallHelper.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f6450a;

        /* JADX INFO: renamed from: b */
        public Object f6451b;

        /* JADX INFO: renamed from: c */
        public Class<?>[] f6452c;

        /* JADX INFO: renamed from: d */
        public Object[] f6453d;

        public a(Object obj, String str, Object... objArr) {
            this.f6451b = obj;
            this.f6450a = str;
            if (objArr == null || objArr.length <= 0) {
                return;
            }
            this.f6452c = new Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                this.f6452c[i] = objArr[i].getClass();
            }
            this.f6453d = new Object[objArr.length];
            for (int i2 = 0; i2 < objArr.length; i2++) {
                this.f6453d[i2] = objArr[i2];
            }
        }
    }
}
