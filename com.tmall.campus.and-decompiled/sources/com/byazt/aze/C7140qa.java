package com.byazt.aze;

import com.byazt.p403ha.C8099t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.aze.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 431, 50})
public final class C7140qa {
    /* JADX INFO: renamed from: vf */
    public static Thread m29196vf(Runnable runnable, String str) {
        C8099t c8099t;
        if (runnable == null) {
            return null;
        }
        if (str == null) {
            c8099t = new C8099t(runnable, "hreadExecutor");
        } else {
            c8099t = new C8099t(runnable, str);
        }
        c8099t.start();
        return c8099t;
    }

    /* JADX INFO: renamed from: vf */
    public static Thread m29195vf(Runnable runnable) {
        return m29196vf(runnable, null);
    }
}
