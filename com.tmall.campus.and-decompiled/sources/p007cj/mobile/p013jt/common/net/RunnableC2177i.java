package p007cj.mobile.p013jt.common.net;

import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.net.monitor.C2184c;
import p007cj.mobile.p013jt.common.task.AbstractC2280e;
import p007cj.mobile.p013jt.common.task.C2279d;

/* JADX INFO: renamed from: cj.mobile.jt.common.net.i */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2177i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2179k f3068a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC2172d f3069b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2178j f3070c;

    public RunnableC2177i(C2178j c2178j, AbstractC2280e abstractC2280e, InterfaceC2172d interfaceC2172d) {
        this.f3070c = c2178j;
        this.f3068a = abstractC2280e;
        this.f3069b = interfaceC2172d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2180l interfaceC2180l;
        C2178j c2178j = this.f3070c;
        C2179k c2179k = this.f3068a;
        c2178j.getClass();
        if (c2179k != null) {
            synchronized (c2179k) {
                try {
                    if (c2179k.f3074a == null && !c2179k.f3076c) {
                        c2179k.f3076c = true;
                        c2179k.f3074a = c2179k.mo1356a();
                    }
                    interfaceC2180l = c2179k.f3074a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (interfaceC2180l != null) {
                if (this.f3070c.f3072b == null || !C2184c.m1362b()) {
                    InterfaceC2172d interfaceC2172d = this.f3069b;
                    if (interfaceC2172d != null) {
                        C2179k c2179k2 = this.f3068a;
                        new Exception("network is disconnected!");
                        ((C2279d) interfaceC2172d).m1446a(c2179k2, 2);
                        return;
                    }
                    return;
                }
                try {
                    C2178j c2178j2 = this.f3070c;
                    C2179k c2179k3 = this.f3068a;
                    c2178j2.getClass();
                    InterfaceC2180l interfaceC2180lM1357b = c2179k3.m1357b();
                    C2175g c2175gM1348a = ((AbstractC2169a) interfaceC2180lM1357b).m1348a(interfaceC2180lM1357b.mo1353a(true));
                    InterfaceC2172d interfaceC2172d2 = this.f3069b;
                    if (interfaceC2172d2 != null) {
                        ((C2279d) interfaceC2172d2).m1447a(this.f3068a, c2175gM1348a);
                        return;
                    }
                    return;
                } catch (AssertionError e) {
                    C2168a.m1338b("AsyncConnectThread.error: " + e);
                    InterfaceC2172d interfaceC2172d3 = this.f3069b;
                    if (interfaceC2172d3 != null) {
                        C2179k c2179k4 = this.f3068a;
                        new RuntimeException(e);
                        ((C2279d) interfaceC2172d3).m1446a(c2179k4, 6);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    C2168a.m1338b("AsyncConnectThread.error: " + e2);
                    InterfaceC2172d interfaceC2172d4 = this.f3069b;
                    if (interfaceC2172d4 != null) {
                        ((C2279d) interfaceC2172d4).m1446a(this.f3068a, 6);
                        return;
                    }
                    return;
                }
            }
        }
        InterfaceC2172d interfaceC2172d5 = this.f3069b;
        if (interfaceC2172d5 != null) {
            C2179k c2179k5 = this.f3068a;
            new Exception("invalid task!");
            ((C2279d) interfaceC2172d5).m1446a(c2179k5, 9);
        }
    }
}
