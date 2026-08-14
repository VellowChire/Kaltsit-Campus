package com.byazt.p492kw;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.kw.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1074, 50})
public final class C8745qa {

    /* JADX INFO: renamed from: a */
    public static long f38800a;

    /* JADX INFO: renamed from: vf */
    public static C8742lg f38801vf;

    private C8745qa() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8742lg m40601vf() {
        synchronized (C8745qa.class) {
            try {
                C8742lg c8742lg = f38801vf;
                if (c8742lg != null) {
                    f38801vf = c8742lg.f38797w;
                    c8742lg.f38797w = null;
                    f38800a -= 8192;
                    return c8742lg;
                }
                return new C8742lg();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m40602vf(C8742lg c8742lg) {
        if (c8742lg.f38797w != null || c8742lg.f38794mj != null) {
            throw new IllegalArgumentException();
        }
        if (c8742lg.f38792dt) {
            return;
        }
        synchronized (C8745qa.class) {
            try {
                long j = f38800a;
                if (j + 8192 > 65536) {
                    return;
                }
                f38800a = j + 8192;
                c8742lg.f38797w = f38801vf;
                c8742lg.f38795t = 0;
                c8742lg.f38791a = 0;
                f38801vf = c8742lg;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
