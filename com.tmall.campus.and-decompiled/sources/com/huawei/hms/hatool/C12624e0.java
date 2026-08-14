package com.huawei.hms.hatool;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.hatool.e0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12624e0 {

    /* JADX INFO: renamed from: b */
    public static C12624e0 f53286b;

    /* JADX INFO: renamed from: a */
    public volatile Map<String, C12627f0> f53287a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static C12624e0 m56764a() {
        if (f53286b == null) {
            m56765b();
        }
        return f53286b;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m56765b() {
        if (f53286b == null) {
            f53286b = new C12624e0();
        }
    }

    /* JADX INFO: renamed from: a */
    public final C12627f0 m56766a(String str) {
        if (!this.f53287a.containsKey(str)) {
            this.f53287a.put(str, new C12627f0());
        }
        return this.f53287a.get(str);
    }

    /* JADX INFO: renamed from: a */
    public C12627f0 m56767a(String str, long j) {
        C12627f0 c12627f0M56766a = m56766a(str);
        c12627f0M56766a.m56785a(j);
        return c12627f0M56766a;
    }
}
