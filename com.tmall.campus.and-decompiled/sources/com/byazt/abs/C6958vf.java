package com.byazt.abs;

import com.byazt.p294ca.C7313vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.pangle.log.ZeusLogger;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.byazt.abs.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1433, 16})
public class C6958vf {

    /* JADX INFO: renamed from: a */
    public static Method f28124a;

    /* JADX INFO: renamed from: dt */
    public static Method f28125dt;

    /* JADX INFO: renamed from: t */
    public static Method f28126t;

    /* JADX INFO: renamed from: vf */
    public static Method f28127vf;

    static {
        try {
            f28127vf = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            f28124a = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            f28126t = Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
            f28125dt = Class.class.getDeclaredMethod("forName", String.class);
        } catch (Throwable th) {
            ZeusLogger.errReport(ZeusLogger.TAG_INIT, "DoubleReflectorinit failed", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Field m26512vf(Class<?> cls, String str) {
        Throwable th;
        Field field;
        Method method = f28127vf;
        Field field2 = null;
        if (method != null) {
            try {
                field = (Field) method.invoke(cls, str);
                if (field != null) {
                    try {
                        field.setAccessible(true);
                    } catch (Throwable th2) {
                        th = th2;
                        ZeusLogger.m55335w(ZeusLogger.TAG, "DoubleReflector" + String.format("getField %s#%s failed !!!", cls.getName(), str), th);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                field = null;
            }
            field2 = field;
        }
        return field2 != null ? field2 : C7313vf.m30674vf(cls, str);
    }

    /* JADX INFO: renamed from: vf */
    public static Method m26513vf(Class<?> cls, String str, Class<?>... clsArr) {
        Throwable th;
        Method method;
        Method method2 = f28124a;
        Method method3 = null;
        if (method2 != null) {
            try {
                method = (Method) method2.invoke(cls, str, clsArr);
                if (method != null) {
                    try {
                        method.setAccessible(true);
                    } catch (Throwable th2) {
                        th = th2;
                        ZeusLogger.m55335w(ZeusLogger.TAG, "DoubleReflector" + String.format("getMethod %s#%s failed !!!", cls.getName(), str), th);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                method = null;
            }
            method3 = method;
        }
        return method3 != null ? method3 : C7313vf.m30675vf(cls, str, clsArr);
    }

    /* JADX INFO: renamed from: vf */
    public static Constructor m26511vf(Class<?> cls, Class<?>... clsArr) {
        Constructor constructor;
        Method method = f28126t;
        if (method != null) {
            try {
                constructor = (Constructor) method.invoke(cls, clsArr);
            } catch (Throwable th) {
                StringBuilder sb = new StringBuilder("DoubleReflector");
                Object[] objArr = new Object[2];
                objArr[0] = cls.getName();
                objArr[1] = Integer.valueOf(clsArr != null ? clsArr.length : 0);
                sb.append(String.format("getConstructor %s<init>%s failed !!!", objArr));
                ZeusLogger.m55335w(ZeusLogger.TAG, sb.toString(), th);
                constructor = null;
            }
        } else {
            constructor = null;
        }
        return constructor != null ? constructor : C7313vf.m30673vf(cls, clsArr);
    }
}
