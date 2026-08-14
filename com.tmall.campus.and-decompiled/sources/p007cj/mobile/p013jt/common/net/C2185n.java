package p007cj.mobile.p013jt.common.net;

import android.content.Context;
import p007cj.mobile.p013jt.common.utils.C2317h;

/* JADX INFO: renamed from: cj.mobile.jt.common.net.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2185n {

    /* JADX INFO: renamed from: a */
    public static C2178j f3084a;

    /* JADX INFO: renamed from: a */
    public static synchronized C2178j m1365a(Context context) {
        try {
            C2178j c2178j = f3084a;
            if (c2178j == null) {
                f3084a = new C2178j(C2317h.m1491a(context));
            } else if (c2178j.f3071a == null) {
                if (!c2178j.f3073c.isShutdown()) {
                    c2178j.f3073c.shutdownNow();
                }
                f3084a = new C2178j(C2317h.m1491a(context));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3084a;
    }
}
