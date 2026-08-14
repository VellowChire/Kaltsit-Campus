package com.huawei.hms.hatool;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.huawei.hms.hatool.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C12635i {

    /* JADX INFO: renamed from: b */
    public static Map<String, C12647m> f53308b = new HashMap();

    /* JADX INFO: renamed from: c */
    public static C12635i f53309c;

    /* JADX INFO: renamed from: a */
    public C12644l f53310a = new C12644l();

    /* JADX INFO: renamed from: c */
    public static C12635i m56831c() {
        if (f53309c == null) {
            m56832d();
        }
        return f53309c;
    }

    /* JADX INFO: renamed from: d */
    public static synchronized void m56832d() {
        if (f53309c == null) {
            f53309c = new C12635i();
        }
    }

    /* JADX INFO: renamed from: a */
    public C12647m m56833a(String str) {
        return f53308b.get(str);
    }

    /* JADX INFO: renamed from: a */
    public Set<String> m56834a() {
        return f53308b.keySet();
    }

    /* JADX INFO: renamed from: a */
    public void m56835a(String str, C12647m c12647m) {
        f53308b.put(str, c12647m);
    }

    /* JADX INFO: renamed from: b */
    public C12644l m56836b() {
        return this.f53310a;
    }
}
