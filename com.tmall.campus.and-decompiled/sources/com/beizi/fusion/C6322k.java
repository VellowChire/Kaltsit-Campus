package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.C6211g;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.log2.Analyse2ConfigModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.log2.crash.Crash2ConfigModel;

/* JADX INFO: renamed from: com.beizi.fusion.k */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6322k {

    /* JADX INFO: renamed from: d */
    private static volatile C6322k f24812d;

    /* JADX INFO: renamed from: a */
    private final Context f24813a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6463oc f24814b = new b();

    /* JADX INFO: renamed from: c */
    private final C6211g f24815c;

    /* JADX INFO: renamed from: com.beizi.fusion.k$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6463oc {
        private b() {
        }

        @Override // com.beizi.fusion.InterfaceC6463oc
        /* JADX INFO: renamed from: a */
        public void mo19381a(ConfigResponseModel configResponseModel, C6211g.a aVar, boolean z) {
            Crash2ConfigModel crash;
            if (configResponseModel == null || C6211g.a.EXPIRED.equals(aVar) || C6322k.this.f24815c == null) {
                return;
            }
            C6645v c6645vM21260a = C6322k.this.f24815c.m21260a();
            if (AbstractC6561s.m24340a(c6645vM21260a != null ? c6645vM21260a.m24833p() : null, "forbid_collect_crash", false)) {
                C6322k.this.f24815c.m21267b(this);
                return;
            }
            Analyse2ConfigModel analyse2ConfigModel = configResponseModel.getAnalyse2ConfigModel();
            if (analyse2ConfigModel == null || (crash = analyse2ConfigModel.getCrash()) == null || (!crash.isClose())) {
                new C6294j(C6322k.this.f24813a).m22184a();
                C6322k.this.f24815c.m21267b(this);
            }
        }
    }

    private C6322k(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f24813a = applicationContext;
        this.f24815c = (C6211g) C6239h.m21589a().m25701b(applicationContext);
    }

    /* JADX INFO: renamed from: a */
    public static C6322k m22470a(Context context) {
        if (f24812d == null) {
            synchronized (C6322k.class) {
                try {
                    if (f24812d == null) {
                        f24812d = new C6322k(context);
                    }
                } finally {
                }
            }
        }
        return f24812d;
    }

    /* JADX INFO: renamed from: a */
    public void m22472a() {
        C6211g c6211g = this.f24815c;
        if (c6211g != null) {
            c6211g.m21264a(this.f24814b);
        }
    }
}
