package com.p1274qq.p1275e.comm.util;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.qq.e.comm.util.a */
/* JADX INFO: loaded from: classes6.dex */
public class C17409a {

    /* JADX INFO: renamed from: a */
    public static final Map<String, Boolean> f64865a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static String m76287a(Class cls, String str, Class... clsArr) {
        if (cls == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(cls.getName());
        sb.append("#");
        sb.append(str);
        for (Class cls2 : clsArr) {
            sb.append("_");
            sb.append(cls2.getName());
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m76289b(Class cls, String str, Class... clsArr) {
        String strM76287a = m76287a(cls, str, clsArr);
        Map<String, Boolean> map = f64865a;
        Boolean bool = map.get(strM76287a);
        if (bool != null) {
            return Boolean.TRUE.equals(bool);
        }
        try {
            cls.getDeclaredMethod(str, clsArr);
            map.put(strM76287a, Boolean.TRUE);
            return true;
        } catch (NoSuchMethodException unused) {
            f64865a.put(strM76287a, Boolean.FALSE);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m76288a(Object obj) {
        if (obj == null) {
            return false;
        }
        return m76289b(obj.getClass(), "onRenderFail", new Class[0]);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m76290b(Object obj) {
        if (obj == null) {
            return false;
        }
        return m76289b(obj.getClass(), "onRenderSuccess", new Class[0]);
    }
}
