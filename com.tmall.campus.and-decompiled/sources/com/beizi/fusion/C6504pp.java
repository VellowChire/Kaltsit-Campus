package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import com.beizi.fusion.AbstractC5988a1;
import com.beizi.fusion.InterfaceC6787yc;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;
import com.beizi.fusion.asnp.adn.p237ad.publish.p244ad.unified.view.ASNPUnifiedExpressContainer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.pp */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6504pp extends AbstractC5988a1 implements InterfaceC6115cf {

    /* JADX INFO: renamed from: b */
    private final b f25794b;

    /* JADX INFO: renamed from: com.beizi.fusion.pp$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b extends AbstractC5988a1.a {
        private b() {
        }
    }

    public C6504pp(InterfaceC6603td interfaceC6603td) {
        super(interfaceC6603td.getContext(), interfaceC6603td.mo24014c(), interfaceC6603td.mo24013b(), interfaceC6603td.mo24012a());
        this.f25794b = new b();
    }

    @Override // com.beizi.fusion.AbstractC5988a1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC6787yc mo19423a(Context context, AdItemModel adItemModel, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
        return InterfaceC6787yc.a.m26148a(context, adItemModel, abstractC6138da, adTraceModel);
    }

    @Override // com.beizi.fusion.InterfaceC6115cf
    /* JADX INFO: renamed from: c */
    public List mo20444c() {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        return interfaceC6334kb != null ? ((InterfaceC6787yc) interfaceC6334kb).mo26143c() : Collections.EMPTY_LIST;
    }

    @Override // com.beizi.fusion.InterfaceC6115cf
    /* JADX INFO: renamed from: d */
    public InterfaceC6170ef mo20445d() {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        if (interfaceC6334kb != null) {
            return ((InterfaceC6787yc) interfaceC6334kb).mo26144d();
        }
        return null;
    }

    @Override // com.beizi.fusion.InterfaceC6115cf
    /* JADX INFO: renamed from: g */
    public String mo20446g() {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        return interfaceC6334kb != null ? ((InterfaceC6787yc) interfaceC6334kb).mo26145g() : "";
    }

    @Override // com.beizi.fusion.InterfaceC6115cf
    public String getAdLogoUrl() {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        return interfaceC6334kb != null ? ((InterfaceC6787yc) interfaceC6334kb).getAdLogoUrl() : "";
    }

    @Override // com.beizi.fusion.InterfaceC6115cf
    public String getDesc() {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        return interfaceC6334kb != null ? ((InterfaceC6787yc) interfaceC6334kb).getDesc() : "";
    }

    @Override // com.beizi.fusion.InterfaceC6115cf
    public String getIconUrl() {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        return interfaceC6334kb != null ? ((InterfaceC6787yc) interfaceC6334kb).getIconUrl() : "";
    }

    @Override // com.beizi.fusion.InterfaceC6115cf
    public String getTitle() {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        return interfaceC6334kb != null ? ((InterfaceC6787yc) interfaceC6334kb).getTitle() : "";
    }

    @Override // com.beizi.fusion.InterfaceC6115cf
    /* JADX INFO: renamed from: h */
    public String mo20447h() {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        return interfaceC6334kb != null ? ((InterfaceC6787yc) interfaceC6334kb).mo26146h() : "";
    }

    @Override // com.beizi.fusion.InterfaceC6115cf
    /* JADX INFO: renamed from: i */
    public EnumC6618u0 mo20448i() {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        if (interfaceC6334kb != null) {
            return ((InterfaceC6787yc) interfaceC6334kb).mo26147i();
        }
        return null;
    }

    @Override // com.beizi.fusion.InterfaceC6362lb
    /* JADX INFO: renamed from: a */
    public void mo22722a(InterfaceC6631ud interfaceC6631ud) {
        this.f25794b.m19431a(interfaceC6631ud);
        ((InterfaceC6787yc) this.f22738a).mo22559a((InterfaceC6224gc) this.f25794b);
    }

    @Override // com.beizi.fusion.InterfaceC6362lb
    /* JADX INFO: renamed from: a */
    public void mo22723a(InterfaceC6659vd interfaceC6659vd) {
        this.f25794b.m19432a(interfaceC6659vd);
        ((InterfaceC6787yc) this.f22738a).mo22558a((InterfaceC6113cd) this.f25794b);
    }

    @Override // com.beizi.fusion.InterfaceC6115cf
    /* JADX INFO: renamed from: a */
    public void mo20443a(Activity activity, ASNPUnifiedExpressContainer aSNPUnifiedExpressContainer, List list) {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        if (interfaceC6334kb != null) {
            ((InterfaceC6787yc) interfaceC6334kb).mo26142a(activity, aSNPUnifiedExpressContainer, list);
        }
    }
}
