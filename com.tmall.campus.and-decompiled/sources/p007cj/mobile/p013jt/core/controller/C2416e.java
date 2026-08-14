package p007cj.mobile.p013jt.core.controller;

import android.content.Context;
import android.os.Handler;
import p007cj.mobile.p013jt.common.net.C2178j;
import p007cj.mobile.p013jt.common.net.C2185n;
import p007cj.mobile.p013jt.common.task.C2276a;
import p007cj.mobile.p013jt.core.modle.C2502u;

/* JADX INFO: renamed from: cj.mobile.jt.core.controller.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2416e {

    /* JADX INFO: renamed from: a */
    public final C2178j f3532a;

    /* JADX INFO: renamed from: b */
    public final Handler f3533b;

    public C2416e(Context context, Handler handler) {
        this.f3533b = handler;
        this.f3532a = C2185n.m1365a(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m1628a(C2502u c2502u) {
        C2276a c2276a = new C2276a(new C2414c(this, c2502u), c2502u);
        synchronized (c2276a) {
            c2276a.f3074a = null;
            c2276a.f3076c = false;
        }
        c2502u.f3786d.clear();
        this.f3532a.m1355a(c2276a);
    }
}
