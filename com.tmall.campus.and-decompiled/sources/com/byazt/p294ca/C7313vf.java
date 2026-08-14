package com.byazt.p294ca;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.FieldUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.ca.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1760, 16})
public class C7313vf {

    /* JADX INFO: renamed from: vf */
    public static Map<String, Field> f30802vf = new HashMap();

    /* JADX INFO: renamed from: a */
    public static Map<String, Method> f30799a = new HashMap();

    /* JADX INFO: renamed from: t */
    public static Map<String, Constructor> f30801t = new HashMap();

    /* JADX INFO: renamed from: dt */
    public static Map<String, Class> f30800dt = new HashMap();

    static {
        try {
            FieldUtils.writeField(C7312a.class, "classLoader", (Object) null);
            ZeusLogger.m55334w(ZeusLogger.TAG_INIT, "HackHelper HackHelperImpl use BootClassLoader");
        } catch (Exception e) {
            ZeusLogger.errReport(ZeusLogger.TAG_INIT, "HackHelperinit failed", e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Field m30674vf(Class<?> cls, String str) {
        Field field;
        String strM30671a = m30671a(cls, str);
        synchronized (f30802vf) {
            field = f30802vf.get(strM30671a);
        }
        if (field != null) {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return field;
        }
        try {
            Field fieldM30669vf = C7312a.m30669vf(cls, str);
            if (fieldM30669vf != null) {
                synchronized (f30802vf) {
                    f30802vf.put(strM30671a, fieldM30669vf);
                }
            }
            return fieldM30669vf;
        } catch (Throwable th) {
            ZeusLogger.m55335w(ZeusLogger.TAG, "HackHelper" + String.format("getField %s#%s failed !!!", cls.getName(), str), th);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Method m30675vf(Class<?> cls, String str, Class<?>... clsArr) {
        Method method;
        String strM30672a = m30672a(cls, str, clsArr);
        synchronized (f30799a) {
            method = f30799a.get(strM30672a);
        }
        if (method != null) {
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            return method;
        }
        try {
            Method methodM30670vf = C7312a.m30670vf(cls, str, clsArr);
            if (methodM30670vf != null) {
                synchronized (f30799a) {
                    f30799a.put(strM30672a, methodM30670vf);
                }
            }
            return methodM30670vf;
        } catch (Throwable th) {
            ZeusLogger.m55335w(ZeusLogger.TAG, "HackHelper" + String.format("getMethod %s#%s failed !!!", cls.getName(), str), th);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Constructor m30673vf(Class<?> cls, Class<?>... clsArr) {
        Constructor constructor;
        String strM30672a = m30672a(cls, "clinit", clsArr);
        synchronized (f30801t) {
            constructor = f30801t.get(strM30672a);
        }
        if (constructor != null) {
            if (!constructor.isAccessible()) {
                constructor.setAccessible(true);
            }
            return constructor;
        }
        try {
            Constructor constructorM30668vf = C7312a.m30668vf(cls, clsArr);
            if (constructorM30668vf != null) {
                synchronized (f30801t) {
                    f30801t.put(strM30672a, constructorM30668vf);
                }
            }
            return constructorM30668vf;
        } catch (Throwable th) {
            ZeusLogger.m55335w(ZeusLogger.TAG, "HackHelper" + String.format("getConstructor %s failed !!!", cls.getName()), th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m30671a(Class<?> cls, String str) {
        return cls.getName() + "#" + str;
    }

    /* JADX INFO: renamed from: a */
    private static String m30672a(Class<?> cls, String str, Class<?>... clsArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(cls.getName());
        sb.append("#");
        sb.append(str);
        if (clsArr != null && clsArr.length > 0) {
            for (Class<?> cls2 : clsArr) {
                sb.append(cls2.getName());
                sb.append("#");
            }
        } else {
            sb.append(Void.class.getName());
        }
        return sb.toString();
    }
}
