package com.byazt.p690ty;

import com.byazt.p328dm.C7525a;
import com.byazt.p328dm.C7526dt;
import com.byazt.p328dm.C7527i;
import com.byazt.p328dm.C7528mj;
import com.byazt.p328dm.C7529t;
import com.byazt.p328dm.C7530vf;
import com.byazt.p328dm.C7531w;
import com.byazt.p328dm.C7532y;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.ty.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1556, 63})
public class C10177a {

    /* JADX INFO: renamed from: vf */
    public static final Map<Class, InterfaceC10178vf> f45996vf;

    static {
        HashMap map = new HashMap();
        f45996vf = map;
        C7531w c7531w = new C7531w();
        C7532y c7532y = new C7532y();
        C7528mj c7528mj = new C7528mj();
        C7525a c7525a = new C7525a();
        C7526dt c7526dt = new C7526dt();
        C7527i c7527i = new C7527i();
        C7530vf c7530vf = new C7530vf();
        C7529t c7529t = new C7529t();
        map.put(Integer.class, c7531w);
        map.put(Integer.TYPE, c7531w);
        map.put(Short.class, c7532y);
        map.put(Short.TYPE, c7532y);
        map.put(Long.class, c7528mj);
        map.put(Long.TYPE, c7528mj);
        map.put(Byte.class, c7525a);
        map.put(Byte.TYPE, c7525a);
        map.put(Double.class, c7526dt);
        map.put(Double.TYPE, c7526dt);
        map.put(Float.class, c7527i);
        map.put(Float.TYPE, c7527i);
        map.put(Boolean.class, c7530vf);
        map.put(Boolean.TYPE, c7530vf);
        map.put(Character.class, c7529t);
        map.put(Character.TYPE, c7529t);
    }

    /* JADX INFO: renamed from: vf */
    public static void m49669vf(Object obj, Field field, Object obj2) {
        Object objM49668vf;
        if (field == null || obj2 == null) {
            return;
        }
        Class<?> type = field.getType();
        try {
            objM49668vf = type.getConstructor(new Class[0]).newInstance(obj2);
        } catch (Throwable unused) {
            objM49668vf = m49668vf(type, obj2);
        }
        try {
            field.setAccessible(true);
            field.set(obj, objM49668vf);
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m49670vf(Object obj, Map<String, Object> map, Field field, String str) {
        Object obj2;
        if (field == null || (obj2 = map.get(str)) == null) {
            return;
        }
        field.setAccessible(true);
        try {
            field.set(obj, obj2);
        } catch (Throwable unused) {
            m49669vf(obj, field, obj2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Object m49668vf(Class cls, Object obj) {
        String strValueOf = String.valueOf(obj);
        if (String.class.equals(cls)) {
            return strValueOf;
        }
        InterfaceC10178vf interfaceC10178vf = f45996vf.get(cls);
        return interfaceC10178vf == null ? obj : interfaceC10178vf.mo32203vf(cls, strValueOf);
    }
}
