package p007cj.mobile.p013jt.common.video.cache;

import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.video.C2388j;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.cache.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2370c {

    /* JADX INFO: renamed from: d */
    public static C2370c f3368d;

    /* JADX INFO: renamed from: e */
    public static final Object f3369e = new Object();

    /* JADX INFO: renamed from: a */
    public C2375h f3370a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f3371b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f3372c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static C2370c m1570a() {
        if (f3368d == null) {
            synchronized (f3369e) {
                try {
                    if (f3368d == null) {
                        f3368d = new C2370c();
                    }
                } finally {
                }
            }
        }
        return f3368d;
    }

    /* JADX INFO: renamed from: a */
    public static void m1571a(C2370c c2370c, String str) {
        for (String str2 : c2370c.f3372c.keySet()) {
            if (!str2.equals(str)) {
                if (str2.startsWith(str + "_")) {
                }
            }
            C2388j c2388j = (C2388j) c2370c.f3372c.remove(str2);
            if (c2388j != null) {
                try {
                    File fileM1577a = c2370c.f3370a.m1577a(str);
                    if (fileM1577a != null) {
                        c2388j.m1587a(fileM1577a, 2);
                    } else {
                        c2388j.m1588a("Failed to get from disk cache after download");
                    }
                } catch (Exception e) {
                    C2168a.m1337a("VideoCacheManager", "Error in download success callback", e);
                    c2388j.m1588a("Callback error: " + e.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1572a(C2370c c2370c, String str, String str2) {
        for (String str3 : c2370c.f3372c.keySet()) {
            if (!str3.equals(str)) {
                if (str3.startsWith(str + "_")) {
                }
            }
            C2388j c2388j = (C2388j) c2370c.f3372c.remove(str3);
            if (c2388j != null) {
                c2388j.m1588a(str2);
            }
        }
    }
}
