package com.byazt.p462jk;

import android.text.TextUtils;
import com.byazt.eoy.InterfaceC7668vf;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p469jt.C8577vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p690ty.C10177a;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.jk.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 980, 16})
public class C8528vf extends AbstractC8527a {
    private C8528vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8528vf m39106vf() {
        if (AbstractC8527a.f37559vf != null) {
            return AbstractC8527a.f37559vf;
        }
        synchronized (C8528vf.class) {
            try {
                if (AbstractC8527a.f37559vf != null) {
                    return AbstractC8527a.f37559vf;
                }
                C8528vf c8528vf = new C8528vf();
                AbstractC8527a.f37559vf = c8528vf;
                return c8528vf;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC7668vf m39109vf(InterfaceC7668vf interfaceC7668vf) {
        try {
            Class<?> cls = interfaceC7668vf.getClass();
            if (cls.isAnnotationPresent(InterfaceC7306a.class)) {
                return "SINGLETON".equals(((InterfaceC7306a) cls.getAnnotation(InterfaceC7306a.class)).m30654vf()) ? interfaceC7668vf : (InterfaceC7668vf) cls.newInstance();
            }
            return (InterfaceC7668vf) cls.newInstance();
        } catch (Throwable unused) {
            return interfaceC7668vf;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m39110vf(Object obj, Map<String, Object> map) {
        if (obj == null) {
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls.isAnnotationPresent(InterfaceC7306a.class)) {
            m39107vf(obj, map, cls);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m39107vf(Object obj, Map<String, Object> map, Class<?> cls) {
        InterfaceC7307vf interfaceC7307vf;
        for (Field field : m39108vf(cls)) {
            if (field != null && field.isAnnotationPresent(InterfaceC7307vf.class) && (interfaceC7307vf = (InterfaceC7307vf) field.getAnnotation(InterfaceC7307vf.class)) != null) {
                field.setAccessible(true);
                String strM30656vf = interfaceC7307vf.m30656vf();
                if (TextUtils.isEmpty(strM30656vf)) {
                    strM30656vf = C8577vf.m39667vf(field.getName(), true);
                }
                if (!TextUtils.isEmpty(strM30656vf)) {
                    C10177a.m49670vf(obj, map, field, strM30656vf);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Field[] m39108vf(Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        while (cls != null && cls != Object.class) {
            arrayList.addAll(new ArrayList(Arrays.asList(cls.getDeclaredFields())));
            cls = cls.getSuperclass();
        }
        return (Field[]) arrayList.toArray(new Field[arrayList.size()]);
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m39105a(Class<?> cls) {
        if (!cls.isAnnotationPresent(InterfaceC7306a.class)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Field field : cls.getDeclaredFields()) {
            InterfaceC7307vf interfaceC7307vf = (InterfaceC7307vf) field.getAnnotation(InterfaceC7307vf.class);
            if (interfaceC7307vf != null && "NORMAL".equals(interfaceC7307vf.m30655a())) {
                arrayList.add(interfaceC7307vf.m30656vf());
            }
        }
        return arrayList;
    }
}
