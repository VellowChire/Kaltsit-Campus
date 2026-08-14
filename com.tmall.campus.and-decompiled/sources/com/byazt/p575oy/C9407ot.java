package com.byazt.p575oy;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.oy.ot */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 5})
public class C9407ot {

    /* JADX INFO: renamed from: vf */
    public static final Map<Class, Map> f41867vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static final Map<Class, Map<String, WeakReference<?>>> f41866a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public static <T> void m44700vf(String str, T t, Class cls) {
        if (t == null) {
            return;
        }
        Map<Class, Map> map = f41867vf;
        Map map2 = map.get(cls);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(cls, map2);
        }
        map2.put(str, t);
    }

    /* JADX INFO: renamed from: vf */
    public static <T> void m44699vf(String str) {
        try {
            Iterator<Class> it = f41867vf.keySet().iterator();
            while (it.hasNext()) {
                Map map = f41867vf.get(it.next());
                if (map != null) {
                    map.remove(str);
                }
            }
            Iterator<Class> it2 = f41866a.keySet().iterator();
            while (it2.hasNext()) {
                Map<String, WeakReference<?>> map2 = f41866a.get(it2.next());
                if (map2 != null) {
                    map2.remove(str);
                }
            }
        } catch (Throwable th) {
            C8826qa.m41122a("xgc_dof", "removeAll error", th);
            C10944h.m53426vf().m53487vf("in_map_error", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static <T> T m44698vf(String str, Class<T> cls) {
        Map map;
        if (cls == null || str == null || (map = f41867vf.get(cls)) == null) {
            return null;
        }
        return (T) map.get(str);
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m44695a(String str, Class<T> cls) {
        Map map;
        if (cls == null || str == null || (map = f41867vf.get(cls)) == null) {
            return null;
        }
        return (T) map.remove(str);
    }

    /* JADX INFO: renamed from: a */
    public static <T> void m44696a(String str, T t, Class cls) {
        if (t == null || cls == null || str == null) {
            return;
        }
        Map<Class, Map<String, WeakReference<?>>> map = f41866a;
        Map<String, WeakReference<?>> map2 = map.get(cls);
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(cls, map2);
        }
        map2.put(str, new WeakReference<>(t));
    }

    /* JADX INFO: renamed from: t */
    public static <T> T m44697t(String str, Class<T> cls) {
        Map<String, WeakReference<?>> map;
        WeakReference<?> weakReference;
        if (cls == null || str == null || (map = f41866a.get(cls)) == null || (weakReference = map.get(str)) == null) {
            return null;
        }
        Object obj = weakReference.get();
        if (obj == null) {
            map.remove(str);
            return null;
        }
        return cls.cast(obj);
    }
}
