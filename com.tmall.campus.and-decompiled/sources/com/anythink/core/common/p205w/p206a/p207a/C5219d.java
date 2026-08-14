package com.anythink.core.common.p205w.p206a.p207a;

import android.text.TextUtils;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5222b;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5223c;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5224d;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5225e;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.w.a.a.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5219d {

    /* JADX INFO: renamed from: a */
    private static final String f17904a = "d";

    /* JADX INFO: renamed from: b */
    private static volatile Map<String, Map<Class<? extends InterfaceC5222b>, InterfaceC5222b>> f17905b;

    /* JADX INFO: renamed from: b */
    private static Map<Class<? extends InterfaceC5222b>, InterfaceC5222b> m14796b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (f17905b == null) {
            synchronized (C5219d.class) {
                try {
                    if (f17905b == null) {
                        f17905b = new ConcurrentHashMap();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Map<Class<? extends InterfaceC5222b>, InterfaceC5222b> map = f17905b.get(str);
        if (map != null) {
            return map;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        C5216a c5216a = new C5216a();
        C5217b c5217b = new C5217b(str, c5216a);
        concurrentHashMap.put(InterfaceC5225e.class, new C5220e(str, c5216a, c5217b));
        concurrentHashMap.put(InterfaceC5223c.class, c5216a);
        concurrentHashMap.put(InterfaceC5224d.class, c5217b);
        f17905b.put(str, concurrentHashMap);
        return concurrentHashMap;
    }

    /* JADX INFO: renamed from: a */
    public static <M extends InterfaceC5222b> M m14794a(String str, Class<M> cls) {
        Map<Class<? extends InterfaceC5222b>, InterfaceC5222b> mapM14796b = m14796b(str);
        if (mapM14796b != null) {
            return (M) mapM14796b.get(cls);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m14795a(String str) {
        Map<Class<? extends InterfaceC5222b>, InterfaceC5222b> map;
        InterfaceC5222b interfaceC5222b;
        if (f17905b == null || TextUtils.isEmpty(str) || (map = f17905b.get(str)) == null || map.isEmpty()) {
            return;
        }
        for (Class<? extends InterfaceC5222b> cls : map.keySet()) {
            if (cls != null && (interfaceC5222b = map.get(cls)) != null) {
                interfaceC5222b.mo14783b();
            }
        }
    }
}
