package com.beizi.fusion;

import android.view.View;
import com.beizi.fusion.AbstractC6318jn;
import com.beizi.fusion.InterfaceC6280ic;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.ReportModel3;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.beizi.fusion.hc */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6252hc implements InterfaceC6757xa {

    /* JADX INFO: renamed from: a */
    private final View f24394a;

    /* JADX INFO: renamed from: b */
    private InterfaceC6280ic f24395b;

    /* JADX INFO: renamed from: c */
    private ReportModel3 f24396c;

    /* JADX INFO: renamed from: d */
    private d f24397d;

    /* JADX INFO: renamed from: e */
    private b f24398e = b.VIEW_PAUSE;

    /* JADX INFO: renamed from: com.beizi.fusion.hc$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum b {
        VIEW_RESUME,
        VIEW_PAUSE
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hc$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC6318jn.a.m22450a(C6252hc.this.f24394a, 10)) {
                if (C6252hc.this.f24398e == b.VIEW_PAUSE) {
                    C6252hc c6252hc = C6252hc.this;
                    c6252hc.m21814a(InterfaceC6280ic.a.AD_VIEW_SHOWN, c6252hc.f24394a, null);
                }
                C6252hc.this.f24398e = b.VIEW_RESUME;
            } else {
                if (C6252hc.this.f24398e == b.VIEW_RESUME) {
                    C6252hc c6252hc2 = C6252hc.this;
                    c6252hc2.m21814a(InterfaceC6280ic.a.AD_VIEW_PAUSE, c6252hc2.f24394a, null);
                }
                C6252hc.this.f24398e = b.VIEW_PAUSE;
            }
            if (AbstractC6318jn.a.m22450a(C6252hc.this.f24394a, (C6252hc.this.f24396c == null || C6252hc.this.f24396c.getShow() == null) ? 0 : C6252hc.this.f24396c.getShow().getAv())) {
                C6252hc c6252hc3 = C6252hc.this;
                c6252hc3.m21814a(InterfaceC6280ic.a.ADN_RECOGNIZE, c6252hc3.f24394a, null);
                C6252hc c6252hc4 = C6252hc.this;
                c6252hc4.m21814a(InterfaceC6280ic.a.AD_EXPOSURE, c6252hc4.f24394a, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hc$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class d extends AbstractC6142de {

        /* JADX INFO: renamed from: d */
        private ScheduledExecutorService f24403d;

        public d(Runnable runnable) {
            super(runnable);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m21819d() {
            m21040a(0L, 100L, TimeUnit.MILLISECONDS);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public void m21820e() {
            m21041c();
        }

        @Override // com.beizi.fusion.AbstractC6142de, com.beizi.fusion.AbstractC6166eb
        /* JADX INFO: renamed from: b */
        public ScheduledExecutorService mo19405b() {
            ScheduledExecutorService scheduledExecutorService;
            synchronized (this) {
                try {
                    if (this.f24403d == null) {
                        InterfaceC6251hb interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(null);
                        if (interfaceC6251hb instanceof C6178en) {
                            this.f24403d = ((C6178en) interfaceC6251hb).m21092b();
                        }
                    }
                    scheduledExecutorService = this.f24403d;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return scheduledExecutorService;
        }
    }

    public C6252hc(View view) {
        this.f24394a = view;
    }

    /* JADX INFO: renamed from: b */
    public void m21815b() {
        d dVar = this.f24397d;
        if (dVar != null) {
            dVar.m21820e();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21812a(ReportModel3 reportModel3) {
        this.f24396c = reportModel3;
    }

    @Override // com.beizi.fusion.InterfaceC6757xa
    /* JADX INFO: renamed from: a */
    public void mo21044a() {
        if (this.f24397d == null) {
            this.f24397d = new d(new c());
        }
        this.f24397d.m21819d();
    }

    /* JADX INFO: renamed from: a */
    public void m21814a(InterfaceC6813za interfaceC6813za, View view, Object obj) {
        InterfaceC6280ic interfaceC6280ic = this.f24395b;
        if (interfaceC6280ic != null) {
            if (interfaceC6813za == InterfaceC6280ic.a.AD_EXPOSURE) {
                interfaceC6280ic.mo19745b(interfaceC6813za, view);
            }
            if (interfaceC6813za == InterfaceC6280ic.a.ADN_RECOGNIZE) {
                this.f24395b.mo19744b(view);
            }
            if (interfaceC6813za == InterfaceC6280ic.a.AD_VIEW_SHOWN) {
                this.f24395b.mo19746c(interfaceC6813za, view);
            }
            if (interfaceC6813za == InterfaceC6280ic.a.AD_VIEW_PAUSE) {
                this.f24395b.mo19742a(view);
            }
        }
    }

    @Override // com.beizi.fusion.InterfaceC6757xa
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo21045a(InterfaceC6280ic interfaceC6280ic) {
        this.f24395b = interfaceC6280ic;
        interfaceC6280ic.mo19479a(this);
    }
}
