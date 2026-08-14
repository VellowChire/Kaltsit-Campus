package com.meizu.cloud.pushsdk.p1186c.p1193g;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.g.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C16618k {

    /* JADX INFO: renamed from: a */
    public static C16617j f61859a;

    /* JADX INFO: renamed from: b */
    public static long f61860b;

    /* JADX INFO: renamed from: a */
    public static C16617j m72765a() {
        synchronized (C16618k.class) {
            try {
                C16617j c16617j = f61859a;
                if (c16617j == null) {
                    return new C16617j();
                }
                f61859a = c16617j.f61857f;
                c16617j.f61857f = null;
                f61860b -= 2048;
                return c16617j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72766a(C16617j c16617j) {
        if (c16617j.f61857f != null || c16617j.f61858g != null) {
            throw new IllegalArgumentException();
        }
        if (c16617j.f61855d) {
            return;
        }
        synchronized (C16618k.class) {
            try {
                long j = f61860b;
                if (j + 2048 > 65536) {
                    return;
                }
                f61860b = j + 2048;
                c16617j.f61857f = f61859a;
                c16617j.f61854c = 0;
                c16617j.f61853b = 0;
                f61859a = c16617j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
