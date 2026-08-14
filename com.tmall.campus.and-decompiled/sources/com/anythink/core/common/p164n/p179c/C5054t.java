package com.anythink.core.common.p164n.p179c;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.t */
/* JADX INFO: loaded from: classes2.dex */
final class C5054t {

    /* JADX INFO: renamed from: a */
    static final long f16655a = 65536;

    /* JADX INFO: renamed from: b */
    static C5053s f16656b;

    /* JADX INFO: renamed from: c */
    static long f16657c;

    private C5054t() {
    }

    /* JADX INFO: renamed from: a */
    public static C5053s m13254a() {
        synchronized (C5054t.class) {
            C5053s c5053s = f16656b;
            if (c5053s != null) {
                f16656b = c5053s.f16653h;
                c5053s.f16653h = null;
                f16657c -= 8192;
                return c5053s;
            }
            return new C5053s();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m13255a(C5053s c5053s) {
        if (c5053s.f16653h != null || c5053s.f16654i != null) {
            throw new IllegalArgumentException();
        }
        if (c5053s.f16651f) {
            return;
        }
        synchronized (C5054t.class) {
            try {
                long j = f16657c;
                if (j + 8192 > 65536) {
                    return;
                }
                f16657c = j + 8192;
                c5053s.f16653h = f16656b;
                c5053s.f16650e = 0;
                c5053s.f16649d = 0;
                f16656b = c5053s;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
