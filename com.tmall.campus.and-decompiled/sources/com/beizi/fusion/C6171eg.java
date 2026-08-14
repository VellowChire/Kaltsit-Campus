package com.beizi.fusion;

import android.content.Context;
import android.view.View;
import com.beizi.fusion.InterfaceC6197fd;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.InteractionModel;

/* JADX INFO: renamed from: com.beizi.fusion.eg */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6171eg extends AbstractC6537r3 {
    public C6171eg(Context context) {
        super(context);
    }

    @Override // com.beizi.fusion.AbstractC6537r3
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo24075a(InteractionModel interactionModel) {
        super.mo24075a(interactionModel);
    }

    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: b */
    public void mo21063b() {
        super.mo21063b();
    }

    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6785ya
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ InterfaceC6757xa mo20438d() {
        return super.mo20438d();
    }

    @Override // com.beizi.fusion.AbstractC6537r3
    /* JADX INFO: renamed from: e */
    public void mo20164e() {
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m21065f() {
        try {
            Thread.sleep(1000L);
            this.f25994a.m21047a(InterfaceC6197fd.a.LANDING_PAGE_ENDCARD_INTERACTIVE_TRIGGER, this.f25997d, null);
            InterfaceC6196fc interfaceC6196fc = this.f25996c;
            if (interfaceC6196fc instanceof C6296j1) {
                ((C6296j1) interfaceC6196fc).m22198a(this.f25997d);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.beizi.fusion.AbstractC6537r3
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo21101a(View view, EnumC6127d enumC6127d) {
        super.mo21101a(view, enumC6127d);
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m21064b(InterfaceC6197fd.a aVar) {
        this.f25994a.m21047a(aVar, this.f25997d, null);
        InterfaceC6196fc interfaceC6196fc = this.f25996c;
        if (interfaceC6196fc != null) {
            interfaceC6196fc.mo20514a(this.f25997d, aVar.getEventCode());
        }
    }

    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo21058a() {
        super.mo21058a();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m21059a(Context context, String str) {
        this.f25994a.m21047a(InterfaceC6197fd.a.LANDING_PAGE_INTERACTIVE_TRIGGER, this.f25997d, null);
        InterfaceC6196fc interfaceC6196fc = this.f25996c;
        if (interfaceC6196fc instanceof C6213g1) {
            ((C6213g1) interfaceC6196fc).m21286b(context, str);
        }
    }

    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public void mo21062a(InterfaceC6196fc interfaceC6196fc) {
        super.mo21062a(interfaceC6196fc);
    }
}
