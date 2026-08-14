package com.kwad.components.p890ad.feed;

import android.content.Context;
import android.os.SystemClock;
import android.os.Vibrator;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1117g.C15043c;
import com.kwad.sdk.core.p1117g.C15044d;
import com.kwad.sdk.core.p1117g.InterfaceC15041a;
import com.kwad.sdk.core.p1117g.InterfaceC15042b;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13110d {

    /* JADX INFO: renamed from: hu */
    private static C15044d f55401hu;

    /* JADX INFO: renamed from: hv */
    private static C15043c f55402hv;

    /* JADX INFO: renamed from: hw */
    private static Vibrator f55403hw;

    /* JADX INFO: renamed from: hx */
    private static List<c> f55404hx = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: hy */
    private static List<a> f55405hy = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: hz */
    private static long f55406hz;

    /* JADX INFO: renamed from: com.kwad.components.ad.feed.d$b */
    public interface b {
        /* JADX INFO: renamed from: u */
        boolean mo59574u(String str);
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.feed.d$d */
    public interface d {
        /* JADX INFO: renamed from: b */
        boolean mo59577b(double d);
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.feed.d$c */
    public static class c {

        /* JADX INFO: renamed from: hD */
        private d f55410hD;
        private Context mContext;

        public c(d dVar, Context context) {
            this.f55410hD = dVar;
            this.mContext = context;
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.feed.d$a */
    public static class a {

        /* JADX INFO: renamed from: hC */
        private b f55409hC;
        private Context mContext;

        public a(b bVar, Context context) {
            this.f55409hC = bVar;
            this.mContext = context;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m59562a(boolean z, float f, Context context, d dVar, boolean z2) {
        if (f55401hu == null) {
            m59563a(z, f, context, z2);
        }
        f55404hx.add(new c(dVar, context));
    }

    /* JADX INFO: renamed from: a */
    public static void m59559a(d dVar) {
        for (c cVar : f55404hx) {
            if (cVar != null && cVar.f55410hD == dVar) {
                f55404hx.remove(cVar);
            }
        }
        C14994c.m68247d("KSFeedRotateAndShakeManager", "sShakeItems size " + f55404hx.size());
    }

    /* JADX INFO: renamed from: a */
    private static void m59563a(boolean z, float f, Context context, boolean z2) {
        f55401hu = new C15044d(z, f);
        f55404hx = new CopyOnWriteArrayList();
        f55401hu.m68504bG(z2);
        f55401hu.m68503a(new InterfaceC15042b() { // from class: com.kwad.components.ad.feed.d.1
            @Override // com.kwad.sdk.core.p1117g.InterfaceC15042b
            /* JADX INFO: renamed from: cj */
            public final void mo59570cj() {
            }

            @Override // com.kwad.sdk.core.p1117g.InterfaceC15042b
            /* JADX INFO: renamed from: a */
            public final void mo59569a(double d2) {
                if (C13110d.f55404hx != null) {
                    Iterator it = C13110d.f55404hx.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        c cVar = (c) it.next();
                        if (cVar != null && cVar.f55410hD != null && cVar.f55410hD.mo59577b(d2)) {
                            C15599by.m71275a(cVar.mContext, C13110d.m59556F(cVar.mContext));
                            break;
                        }
                    }
                    C15599by.m71276a(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.d.1.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C14994c.m68247d("KSFeedRotateAndShakeManager", "onShakeEvent openGate2");
                            if (C13110d.f55401hu != null) {
                                C13110d.f55401hu.m68502NJ();
                            }
                        }
                    }, null, 500L);
                }
            }
        });
        f55401hu.m68507m(f);
        f55401hu.m68505cb(context);
    }

    /* JADX INFO: renamed from: a */
    public static void m59561a(AdMatrixInfo.RotateInfo rotateInfo, Context context, b bVar) {
        C15043c c15043c = f55402hv;
        if (c15043c == null) {
            m59560a(rotateInfo, context);
        } else {
            c15043c.m68491a(rotateInfo);
        }
        f55405hy.add(new a(bVar, context));
    }

    /* JADX INFO: renamed from: a */
    public static void m59558a(b bVar) {
        for (a aVar : f55405hy) {
            if (aVar != null && aVar.f55409hC == bVar) {
                f55405hy.remove(aVar);
            }
        }
        C14994c.m68247d("KSFeedRotateAndShakeManager", "sRotateItems size " + f55405hy.size());
    }

    /* JADX INFO: renamed from: a */
    private static void m59560a(AdMatrixInfo.RotateInfo rotateInfo, Context context) {
        C15043c c15043c = new C15043c(rotateInfo);
        f55402hv = c15043c;
        c15043c.m68490a(new InterfaceC15041a() { // from class: com.kwad.components.ad.feed.d.2
            @Override // com.kwad.sdk.core.p1117g.InterfaceC15041a
            /* JADX INFO: renamed from: ck */
            public final void mo59571ck() {
            }

            @Override // com.kwad.sdk.core.p1117g.InterfaceC15041a
            /* JADX INFO: renamed from: t */
            public final void mo59572t(String str) {
                a aVar;
                if (C13110d.f55405hy != null) {
                    Iterator it = C13110d.f55405hy.iterator();
                    while (it.hasNext() && ((aVar = (a) it.next()) == null || aVar.f55409hC == null || !aVar.f55409hC.mo59574u(str))) {
                    }
                    C15599by.m71276a(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.d.2.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C14994c.m68247d("KSFeedRotateAndShakeManager", "onRotateEvent openGate2");
                            if (C13110d.f55402hv != null) {
                                C13110d.f55402hv.m68489NJ();
                            }
                        }
                    }, null, 1000L);
                }
            }
        });
        f55402hv.m68493cb(context);
    }

    /* JADX INFO: renamed from: D */
    public static void m59554D(Context context) {
        try {
            C15043c c15043c = f55402hv;
            if (c15043c != null) {
                c15043c.m68494cc(context);
                f55402hv = null;
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m59555E(Context context) {
        try {
            C15044d c15044d = f55401hu;
            if (c15044d != null) {
                c15044d.m68506cc(context);
                f55401hu = null;
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static Vibrator m59556F(Context context) {
        if (f55403hw == null) {
            f55403hw = (Vibrator) context.getSystemService("vibrator");
        }
        return f55403hw;
    }

    /* JADX INFO: renamed from: ce */
    public static synchronized boolean m59564ce() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - f55406hz <= 500) {
            return false;
        }
        f55406hz = jElapsedRealtime;
        return true;
    }
}
