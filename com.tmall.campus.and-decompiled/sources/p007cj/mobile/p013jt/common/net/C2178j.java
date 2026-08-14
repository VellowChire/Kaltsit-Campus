package p007cj.mobile.p013jt.common.net;

import android.content.Context;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p007cj.mobile.p013jt.common.net.monitor.C2184c;
import p007cj.mobile.p013jt.common.task.AbstractC2280e;
import p007cj.mobile.p013jt.common.task.C2279d;
import p007cj.mobile.p013jt.common.task.InterfaceC2281f;

/* JADX INFO: renamed from: cj.mobile.jt.common.net.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2178j {

    /* JADX INFO: renamed from: a */
    public final Context f3071a;

    /* JADX INFO: renamed from: b */
    public final C2184c f3072b;

    /* JADX INFO: renamed from: c */
    public final ExecutorService f3073c = Executors.newFixedThreadPool(Math.max(5, 2), new ThreadFactoryC2176h());

    public C2178j(Context context) {
        this.f3071a = context;
        this.f3072b = C2184c.m1361a(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m1355a(AbstractC2280e abstractC2280e) {
        if (this.f3073c.isShutdown()) {
            return;
        }
        InterfaceC2172d interfaceC2172d = abstractC2280e.f3075b;
        if (interfaceC2172d != null) {
            C2279d c2279d = (C2279d) interfaceC2172d;
            c2279d.f3181a.getClass();
            InterfaceC2281f interfaceC2281f = c2279d.f3181a.f3183e;
            if (interfaceC2281f != null) {
                interfaceC2281f.mo1443a();
            }
            c2279d.f3181a.getClass();
        }
        this.f3073c.execute(new RunnableC2177i(this, abstractC2280e, interfaceC2172d));
    }
}
