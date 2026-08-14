package com.amap.api.col.p094s;

/* JADX INFO: renamed from: com.amap.api.col.s.ah */
/* JADX INFO: compiled from: RequestCacheConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4124ah {

    /* JADX INFO: renamed from: a */
    public static volatile boolean f8104a = false;

    /* JADX INFO: renamed from: a */
    public static synchronized void m5723a() {
        if (!f8104a) {
            C4125ai.m5724a().m5730a("regeo", new C4127ak("/geocode/regeo"));
            C4125ai.m5724a().m5730a("placeAround", new C4127ak("/place/around"));
            C4125ai.m5724a().m5730a("placeText", new C4126aj("/place/text"));
            C4125ai.m5724a().m5730a("geo", new C4126aj("/geocode/geo"));
            f8104a = true;
        }
    }
}
