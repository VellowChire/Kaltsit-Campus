package com.smartdigimkt.p1434x2;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.smartdigimkt.x2.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C19197b {

    /* JADX INFO: renamed from: a */
    public final Method f70772a;

    public C19197b(Class cls, String str, Class[] clsArr) {
        Method declaredMethod = null;
        if (cls == null) {
            return;
        }
        while (cls != Object.class && cls != null) {
            try {
                try {
                    try {
                        declaredMethod = cls.getDeclaredMethod(str, clsArr);
                        break;
                    } catch (NoSuchMethodException | SecurityException unused) {
                        cls = cls.getSuperclass();
                    }
                } catch (Exception e) {
                    throw new C19196a(e);
                }
            } finally {
                this.f70772a = declaredMethod;
            }
        }
        if (declaredMethod != null) {
            declaredMethod.setAccessible(true);
        }
    }
}
