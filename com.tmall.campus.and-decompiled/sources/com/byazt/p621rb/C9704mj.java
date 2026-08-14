package com.byazt.p621rb;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.rb.mj */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1921, 120})
public final class C9704mj {

    /* JADX INFO: renamed from: a */
    public static long f43592a;

    /* JADX INFO: renamed from: vf */
    public static C9707w f43593vf;

    private C9704mj() {
    }

    /* JADX INFO: renamed from: vf */
    public static C9707w m46538vf() {
        synchronized (C9704mj.class) {
            try {
                C9707w c9707w = f43593vf;
                if (c9707w != null) {
                    f43593vf = c9707w.f43603w;
                    c9707w.f43603w = null;
                    f43592a -= 8192;
                    return c9707w;
                }
                return new C9707w();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m46539vf(C9707w c9707w) {
        if (c9707w.f43603w != null || c9707w.f43600mj != null) {
            throw new IllegalArgumentException();
        }
        if (c9707w.f43598dt) {
            return;
        }
        synchronized (C9704mj.class) {
            try {
                long j = f43592a;
                if (j + 8192 > 65536) {
                    return;
                }
                f43592a = j + 8192;
                c9707w.f43603w = f43593vf;
                c9707w.f43601t = 0;
                c9707w.f43597a = 0;
                f43593vf = c9707w;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
