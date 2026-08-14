package com.beizi.fusion;

import android.content.Context;
import android.view.View;
import com.beizi.fusion.AbstractC5988a1;
import com.beizi.fusion.InterfaceC6759xc;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;

/* JADX INFO: renamed from: com.beizi.fusion.zo */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6827zo extends AbstractC5988a1 implements InterfaceC6547rd {

    /* JADX INFO: renamed from: b */
    protected final a f28053b;

    /* JADX INFO: renamed from: com.beizi.fusion.zo$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a extends AbstractC5988a1.a implements InterfaceC6198fe {

        /* JADX INFO: renamed from: d */
        private InterfaceC6687wd f28054d;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m26390a(InterfaceC6687wd interfaceC6687wd) {
            this.f28054d = interfaceC6687wd;
        }

        @Override // com.beizi.fusion.InterfaceC6198fe
        /* JADX INFO: renamed from: a */
        public void mo21187a(View view) {
            InterfaceC6687wd interfaceC6687wd = this.f28054d;
            if (interfaceC6687wd != null) {
                interfaceC6687wd.mo20657a(view);
            }
        }

        @Override // com.beizi.fusion.InterfaceC6198fe
        /* JADX INFO: renamed from: a */
        public void mo21188a(EnumC6661vf enumC6661vf) {
            InterfaceC6687wd interfaceC6687wd = this.f28054d;
            if (interfaceC6687wd != null) {
                interfaceC6687wd.mo20661f();
            }
        }
    }

    public C6827zo(InterfaceC6603td interfaceC6603td) {
        super(interfaceC6603td.getContext(), interfaceC6603td.mo24014c(), interfaceC6603td.mo24013b(), interfaceC6603td.mo24012a());
        this.f28053b = mo22150l();
    }

    @Override // com.beizi.fusion.AbstractC5988a1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC6759xc mo19423a(Context context, AdItemModel adItemModel, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
        return InterfaceC6759xc.a.m25707a(context, adItemModel, abstractC6138da, adTraceModel);
    }

    /* JADX INFO: renamed from: l */
    public a mo22150l() {
        return new a();
    }

    @Override // com.beizi.fusion.InterfaceC6547rd
    /* JADX INFO: renamed from: a */
    public void mo24127a(InterfaceC6687wd interfaceC6687wd) {
        this.f28053b.m26390a(interfaceC6687wd);
        ((InterfaceC6759xc) this.f22738a).mo25705a((InterfaceC6198fe) this.f28053b);
        ((InterfaceC6759xc) this.f22738a).mo25706k();
    }

    @Override // com.beizi.fusion.InterfaceC6547rd
    /* JADX INFO: renamed from: a */
    public View mo24126a() {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        if (interfaceC6334kb != null) {
            return ((InterfaceC6759xc) interfaceC6334kb).mo22557a();
        }
        return null;
    }

    @Override // com.beizi.fusion.InterfaceC6362lb
    /* JADX INFO: renamed from: a */
    public void mo22722a(InterfaceC6631ud interfaceC6631ud) {
        this.f28053b.m19431a(interfaceC6631ud);
        ((InterfaceC6759xc) this.f22738a).mo22559a((InterfaceC6224gc) this.f28053b);
    }

    @Override // com.beizi.fusion.InterfaceC6362lb
    /* JADX INFO: renamed from: a */
    public void mo22723a(InterfaceC6659vd interfaceC6659vd) {
        this.f28053b.m19432a(interfaceC6659vd);
        ((InterfaceC6759xc) this.f22738a).mo22558a((InterfaceC6113cd) this.f28053b);
    }

    @Override // com.beizi.fusion.InterfaceC6362lb
    /* JADX INFO: renamed from: a */
    public void mo22724a(InterfaceC6760xd interfaceC6760xd) {
        this.f28053b.m19433a(interfaceC6760xd);
        ((InterfaceC6759xc) this.f22738a).mo22560a((InterfaceC6255hf) this.f28053b);
    }
}
