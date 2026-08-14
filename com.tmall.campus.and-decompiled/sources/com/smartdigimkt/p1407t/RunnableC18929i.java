package com.smartdigimkt.p1407t;

import android.content.Context;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1383p1.C18453m;
import com.smartdigimkt.p1390q1.C18492d;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;

/* JADX INFO: renamed from: com.smartdigimkt.t.i */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18929i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18932l f69933a;

    public RunnableC18929i(C18932l c18932l) {
        this.f69933a = c18932l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (C18492d.m77479a().m77480b()) {
                String str = this.f69933a.f69936a;
                C18453m c18453mM77418a = C18453m.m77418a();
                Context context = this.f69933a.f69942g;
                c18453mM77418a.m77421b();
                C18453m c18453mM77418a2 = C18453m.m77418a();
                Context context2 = this.f69933a.f69942g;
                c18453mM77418a2.m77422c();
                C18453m c18453mM77418a3 = C18453m.m77418a();
                Context context3 = this.f69933a.f69942g;
                if (c18453mM77418a3.m77421b()) {
                    C19229g c19229gM78213f = C19229g.m78213f();
                    RunnableC18927g runnableC18927g = new RunnableC18927g(this);
                    c19229gM78213f.getClass();
                    C19202e.m78157a().m78163a(runnableC18927g, 0L, 7);
                } else {
                    C18453m c18453mM77418a4 = C18453m.m77418a();
                    Context context4 = this.f69933a.f69942g;
                    if (c18453mM77418a4.m77422c()) {
                        C19229g c19229gM78213f2 = C19229g.m78213f();
                        RunnableC18927g runnableC18927g2 = new RunnableC18927g(this);
                        c19229gM78213f2.getClass();
                        C19202e.m78157a().m78163a(runnableC18927g2, 0L, 7);
                    }
                }
            }
            String str2 = this.f69933a.f69936a;
            C18444d c18444dM77410a = C18444d.m77410a();
            Context context5 = this.f69933a.f69942g;
            c18444dM77410a.m77414b();
            C18444d c18444dM77410a2 = C18444d.m77410a();
            Context context6 = this.f69933a.f69942g;
            if (c18444dM77410a2.m77414b()) {
                C19229g c19229gM78213f3 = C19229g.m78213f();
                RunnableC18928h runnableC18928h = new RunnableC18928h(this);
                c19229gM78213f3.getClass();
                C19202e.m78157a().m78163a(runnableC18928h, 0L, 7);
            }
        } catch (Throwable th) {
            C18932l c18932l = this.f69933a;
            th.getMessage();
            c18932l.m77867a(false);
        }
    }
}
