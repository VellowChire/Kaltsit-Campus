package com.beizi.fusion;

import android.content.Context;
import android.view.View;
import com.beizi.fusion.InterfaceC6197fd;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.InteractionModel;

/* JADX INFO: renamed from: com.beizi.fusion.r3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC6537r3 implements InterfaceC6815zc, InterfaceC6785ya {

    /* JADX INFO: renamed from: b */
    protected final Context f25995b;

    /* JADX INFO: renamed from: c */
    protected InterfaceC6196fc f25996c;

    /* JADX INFO: renamed from: d */
    protected View f25997d;

    /* JADX INFO: renamed from: f */
    protected InteractionModel f25999f;

    /* JADX INFO: renamed from: g */
    protected EnumC6127d f26000g;

    /* JADX INFO: renamed from: e */
    protected boolean f25998e = false;

    /* JADX INFO: renamed from: h */
    protected boolean f26001h = false;

    /* JADX INFO: renamed from: a */
    protected final C6168ed f25994a = new C6168ed();

    public AbstractC6537r3(Context context) {
        this.f25995b = context.getApplicationContext();
    }

    @Override // com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: b */
    public void mo21063b() {
        this.f25998e = false;
        this.f25994a.m21049b();
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC6757xa mo20438d() {
        return this.f25994a;
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo20164e();

    @Override // com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo21101a(View view, EnumC6127d enumC6127d) {
        this.f25997d = view;
        this.f26000g = enumC6127d;
        this.f25994a.m21048a((Object) null);
    }

    @Override // com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public void mo21058a() {
        this.f25998e = true;
        this.f25994a.mo21044a();
    }

    @Override // com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public void mo21062a(InterfaceC6196fc interfaceC6196fc) {
        this.f25996c = interfaceC6196fc;
    }

    /* JADX INFO: renamed from: a */
    public void m24074a(InterfaceC6197fd.a aVar) {
        if (aVar == InterfaceC6197fd.a.EULER_INTERACTIVE_TRIGGER || aVar == InterfaceC6197fd.a.SHAKE_INTERACTIVE_TRIGGER) {
            ((C6447no) C6744wp.m25561a().m25701b(this.f25995b)).m23439b(this.f26000g);
        }
        this.f25994a.m21047a(aVar, this.f25997d, null);
        InterfaceC6196fc interfaceC6196fc = this.f25996c;
        if (interfaceC6196fc != null) {
            interfaceC6196fc.mo20514a(this.f25997d, aVar.getEventCode());
        }
    }

    @Override // com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo24075a(InteractionModel interactionModel) {
        this.f25999f = interactionModel;
        mo20164e();
    }
}
