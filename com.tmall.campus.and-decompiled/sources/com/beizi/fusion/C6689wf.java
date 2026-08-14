package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.AbstractC6803z0;
import com.beizi.fusion.InterfaceC6307jc;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;

/* JADX INFO: renamed from: com.beizi.fusion.wf */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6689wf extends C6762xf {

    /* JADX INFO: renamed from: A */
    private InterfaceC6307jc.a f27085A;

    /* JADX INFO: renamed from: B */
    private final b f27086B;

    /* JADX INFO: renamed from: C */
    private InterfaceC6686wc f27087C;

    /* JADX INFO: renamed from: z */
    private InterfaceC6658vc f27088z;

    /* JADX INFO: renamed from: com.beizi.fusion.wf$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6576se {
        private b() {
        }

        @Override // com.beizi.fusion.InterfaceC5998ab
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo19479a(C6548re c6548re) {
        }

        @Override // com.beizi.fusion.InterfaceC6576se
        /* JADX INFO: renamed from: g */
        public void mo24484g(InterfaceC6813za interfaceC6813za) {
            C6689wf.this.f27874o.mo21975a(interfaceC6813za, C6689wf.this.f27863d, C6689wf.this.m26218n());
            if (C6689wf.this.f27087C != null) {
                C6689wf.this.f27087C.mo21948c();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.wf$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c extends AbstractC6803z0.b implements InterfaceC6521qe {
        private c() {
            super();
        }

        @Override // com.beizi.fusion.InterfaceC6521qe
        /* JADX INFO: renamed from: a */
        public void mo23978a(InterfaceC6813za interfaceC6813za) {
            if (C6689wf.this.f27088z != null) {
                C6689wf.this.f27088z.mo21874h();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6521qe
        /* JADX INFO: renamed from: b */
        public void mo23979b(InterfaceC6813za interfaceC6813za) {
            if (C6689wf.this.f27088z != null) {
                C6689wf.this.f27088z.mo21877k();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6521qe
        /* JADX INFO: renamed from: h */
        public void mo23980h(InterfaceC6813za interfaceC6813za) {
            if (C6689wf.this.f27088z != null) {
                C6689wf.this.f27088z.mo21875i();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6521qe
        /* JADX INFO: renamed from: k */
        public void mo23981k(InterfaceC6813za interfaceC6813za) {
            if (C6689wf.this.f27088z != null) {
                C6689wf.this.f27088z.mo21876j();
            }
        }
    }

    public C6689wf(Context context, AdItemModel adItemModel, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
        super(context, adItemModel, abstractC6138da, adTraceModel);
        this.f27086B = new b();
    }

    @Override // com.beizi.fusion.AbstractC6803z0
    /* JADX INFO: renamed from: m */
    public InterfaceC6812z9 mo25325m() {
        return new c();
    }

    /* JADX INFO: renamed from: s */
    public void m25326s() {
        C6131d3 c6131d3 = this.f27880u;
        if (c6131d3 != null) {
            c6131d3.m20528a();
        }
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC6576se m25327t() {
        return this.f27086B;
    }

    /* JADX INFO: renamed from: a */
    public void m25323a(InterfaceC6658vc interfaceC6658vc) {
        this.f27088z = interfaceC6658vc;
    }

    /* JADX INFO: renamed from: a */
    public void m25324a(InterfaceC6686wc interfaceC6686wc) {
        this.f27087C = interfaceC6686wc;
    }

    @Override // com.beizi.fusion.AbstractC6803z0
    /* JADX INFO: renamed from: a */
    public InterfaceC6196fc mo25321a(String str, int i, NativeModel nativeModel, String str2) {
        InterfaceC6196fc interfaceC6196fcMo25321a = super.mo25321a(str, i, nativeModel, str2);
        if (interfaceC6196fcMo25321a instanceof InterfaceC6307jc) {
            ((InterfaceC6307jc) interfaceC6196fcMo25321a).mo22411a(this.f27085A);
        }
        return interfaceC6196fcMo25321a;
    }

    /* JADX INFO: renamed from: a */
    public void m25322a(InterfaceC6307jc.a aVar) {
        this.f27085A = aVar;
    }
}
