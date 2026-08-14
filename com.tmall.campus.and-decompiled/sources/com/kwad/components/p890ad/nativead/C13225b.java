package com.kwad.components.p890ad.nativead;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1117g.C15043c;
import com.kwad.sdk.core.p1117g.C15044d;
import com.kwad.sdk.core.p1117g.InterfaceC15041a;
import com.kwad.sdk.core.p1117g.InterfaceC15042b;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13225b {

    /* JADX INFO: renamed from: hz */
    private static long f56236hz;

    /* JADX INFO: renamed from: hu */
    private C15044d f56237hu;

    /* JADX INFO: renamed from: hv */
    private C15043c f56238hv;

    /* JADX INFO: renamed from: pf */
    private CopyOnWriteArrayList<d> f56239pf = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: pg */
    private CopyOnWriteArrayList<b> f56240pg = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: ph */
    private int f56241ph;

    /* JADX INFO: renamed from: com.kwad.components.ad.nativead.b$c */
    public interface c {
        /* JADX INFO: renamed from: u */
        boolean mo60633u(String str);
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.nativead.b$e */
    public interface e {
        /* JADX INFO: renamed from: b */
        boolean mo60635b(double d);
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.nativead.b$a */
    public static final class a {

        /* JADX INFO: renamed from: pk */
        private static final C13225b f56245pk = new C13225b();
    }

    /* JADX INFO: renamed from: ft */
    public static C13225b m60624ft() {
        return a.f56245pk;
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.nativead.b$d */
    public static class d {

        /* JADX INFO: renamed from: pm */
        private final e f56247pm;

        /* JADX INFO: renamed from: pn */
        private final WeakReference<View> f56248pn;

        public d(e eVar, View view) {
            this.f56248pn = new WeakReference<>(view);
            this.f56247pm = eVar;
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.nativead.b$b */
    public static class b {
        private Context mContext;

        /* JADX INFO: renamed from: pl */
        private c f56246pl;

        public b(c cVar, Context context) {
            this.f56246pl = cVar;
            this.mContext = context;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m60630a(boolean z, float f, View view, e eVar, boolean z2) {
        if (view == null || view.getContext() == null) {
            return;
        }
        if (this.f56237hu == null) {
            this.f56241ph = C14445a.m66643bA(view.getContext());
            m60620a(z, f, view.getContext(), z2);
        }
        this.f56239pf.add(new d(eVar, view));
    }

    /* JADX INFO: renamed from: a */
    public final void m60628a(e eVar) {
        for (d dVar : this.f56239pf) {
            if (dVar.f56247pm == eVar) {
                this.f56239pf.remove(dVar);
            }
        }
        C14994c.m68247d("KSNativeAdRotateAndShakeManager", "sShakeItems size " + this.f56239pf.size());
    }

    /* JADX INFO: renamed from: a */
    private void m60620a(boolean z, float f, Context context, boolean z2) {
        this.f56237hu = new C15044d(z, f);
        this.f56239pf = new CopyOnWriteArrayList<>();
        this.f56237hu.m68504bG(z2);
        this.f56237hu.m68503a(new InterfaceC15042b() { // from class: com.kwad.components.ad.nativead.b.1
            @Override // com.kwad.sdk.core.p1117g.InterfaceC15042b
            /* JADX INFO: renamed from: cj */
            public final void mo59570cj() {
            }

            @Override // com.kwad.sdk.core.p1117g.InterfaceC15042b
            /* JADX INFO: renamed from: a */
            public final void mo59569a(double d2) {
                d dVar;
                if (C13225b.this.f56239pf != null) {
                    Iterator it = C13225b.this.f56239pf.iterator();
                    while (it.hasNext() && ((dVar = (d) it.next()) == null || dVar.f56247pm == null || !dVar.f56247pm.mo60635b(d2))) {
                    }
                    C15599by.m71276a(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.nativead.b.1.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C14994c.m68247d("KSNativeAdRotateAndShakeManager", "onShakeEvent openGate2");
                            if (C13225b.this.f56237hu != null) {
                                C13225b.this.f56237hu.m68502NJ();
                            }
                        }
                    }, null, 500L);
                }
            }
        });
        this.f56237hu.m68507m(f);
        this.f56237hu.m68505cb(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m60629a(AdMatrixInfo.RotateInfo rotateInfo, Context context, c cVar) {
        C15043c c15043c = this.f56238hv;
        if (c15043c == null) {
            m60619a(rotateInfo, context);
        } else {
            c15043c.m68491a(rotateInfo);
        }
        this.f56240pg.add(new b(cVar, context));
    }

    /* JADX INFO: renamed from: a */
    public final void m60627a(c cVar) {
        for (b bVar : this.f56240pg) {
            if (bVar != null && bVar.f56246pl == cVar) {
                this.f56240pg.remove(bVar);
            }
        }
        C14994c.m68247d("KSNativeAdRotateAndShakeManager", "sRotateItems size " + this.f56240pg.size());
    }

    /* JADX INFO: renamed from: a */
    private void m60619a(AdMatrixInfo.RotateInfo rotateInfo, Context context) {
        C15043c c15043c = new C15043c(rotateInfo);
        this.f56238hv = c15043c;
        c15043c.m68490a(new InterfaceC15041a() { // from class: com.kwad.components.ad.nativead.b.2
            @Override // com.kwad.sdk.core.p1117g.InterfaceC15041a
            /* JADX INFO: renamed from: ck */
            public final void mo59571ck() {
            }

            @Override // com.kwad.sdk.core.p1117g.InterfaceC15041a
            /* JADX INFO: renamed from: t */
            public final void mo59572t(String str) {
                if (C13225b.this.f56240pg != null) {
                    for (b bVar : C13225b.this.f56240pg) {
                        if (bVar != null && bVar.f56246pl != null && bVar.f56246pl.mo60633u(str)) {
                            return;
                        }
                    }
                }
            }
        });
        this.f56238hv.m68493cb(context);
    }

    /* JADX INFO: renamed from: N */
    public final void m60626N(Context context) {
        try {
            C15043c c15043c = this.f56238hv;
            if (c15043c != null) {
                c15043c.m68493cb(context);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m60625D(Context context) {
        try {
            C15043c c15043c = this.f56238hv;
            if (c15043c != null) {
                c15043c.m68494cc(context);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: ce */
    public static synchronized boolean m60623ce() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - f56236hz <= 500) {
            return false;
        }
        f56236hz = jElapsedRealtime;
        return true;
    }
}
