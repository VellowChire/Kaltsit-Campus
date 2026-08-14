package com.byazt.p290bv;

import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.bv.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 876, 16})
public class C7286vf {

    /* JADX INFO: renamed from: vf */
    public static Map<String, Field> f30613vf = new HashMap();

    /* JADX INFO: renamed from: a */
    private static String m30312a(Class<?> cls, String str) {
        return cls.toString() + "#" + str;
    }

    /* JADX INFO: renamed from: vf */
    public static Field m30315vf(Class<?> cls, String str) {
        Field field;
        String strM30312a = m30312a(cls, str);
        synchronized (f30613vf) {
            field = f30613vf.get(strM30312a);
        }
        if (field != null) {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return field;
        }
        while (cls != null) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                synchronized (f30613vf) {
                    continue;
                    f30613vf.put(strM30312a, declaredField);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static Object m30314vf(Field field, Object obj) throws IllegalAccessException {
        if (!field.isAccessible()) {
            field.setAccessible(true);
        }
        return field.get(obj);
    }

    /* JADX INFO: renamed from: vf */
    public static Object m30313vf(Object obj, String str) throws IllegalAccessException {
        Field fieldM30315vf = m30315vf(obj.getClass(), str);
        if (fieldM30315vf != null) {
            return m30314vf(fieldM30315vf, obj);
        }
        return null;
    }
}
