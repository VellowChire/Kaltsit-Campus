package com.byazt.p766xg;

import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.byazt.xg.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 317, 73})
public final class C10718i {

    /* JADX INFO: renamed from: a */
    public static Method f49065a;

    /* JADX INFO: renamed from: t */
    public static Method f49066t;

    /* JADX INFO: renamed from: vf */
    public static Method f49067vf;

    static {
        try {
            f49067vf = Class.class.getDeclaredMethod("forName", String.class);
            f49065a = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            f49066t = Class.class.getDeclaredMethod("getDeclaredField", String.class);
        } catch (NoSuchMethodException | NullPointerException unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Object m52618vf(Object obj, String str, String str2, Object obj2) {
        try {
            Field fieldM52619vf = m52619vf(str, str2);
            if (fieldM52619vf == null) {
                return obj2;
            }
            fieldM52619vf.setAccessible(true);
            return fieldM52619vf.get(obj);
        } catch (IllegalAccessException unused) {
            return obj2;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Field m52619vf(String str, String str2) {
        if (!m52620vf()) {
            return null;
        }
        try {
            Field field = (Field) f49066t.invoke((Class) f49067vf.invoke(null, str), str2);
            try {
                field.setAccessible(true);
            } catch (Throwable unused) {
            }
            return field;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m52620vf() {
        return (f49067vf == null || f49065a == null || f49066t == null) ? false : true;
    }
}
