package com.beizi.fusion;

import android.content.Context;
import android.view.View;
import com.beizi.fusion.InterfaceC6197fd;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.InteractionModel;

/* JADX INFO: renamed from: com.beizi.fusion.eo */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6179eo extends AbstractC6537r3 {
    public C6179eo(Context context) {
        super(context);
    }

    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo21062a(InterfaceC6196fc interfaceC6196fc) {
        super.mo21062a(interfaceC6196fc);
    }

    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo21063b() {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m21100b(View view) {
        m24074a(InterfaceC6197fd.a.CLICK_INTERACTIVE_TRIGGER);
    }

    @Override // com.beizi.fusion.AbstractC6537r3
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo24075a(InteractionModel interactionModel) {
        super.mo24075a(interactionModel);
    }

    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo21058a() {
        super.mo21058a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.beizi.fusion.AbstractC6537r3, com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public void mo21101a(View view, EnumC6127d enumC6127d) {
        super.mo21101a(view, enumC6127d);
        if (view != 0) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.fusion.eo$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f$0.m21099a(view2);
                }
            });
            if (view instanceof InterfaceC6335kc) {
                ((InterfaceC6335kc) view).addExtraExecutor(new InterfaceC6141dd() { // from class: com.beizi.fusion.eo$$ExternalSyntheticLambda1
                    @Override // com.beizi.fusion.InterfaceC6141dd
                    /* JADX INFO: renamed from: a */
                    public final void mo20710a(View view2) {
                        this.f$0.m21100b(view2);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m21099a(View view) {
        m24074a(InterfaceC6197fd.a.CLICK_INTERACTIVE_TRIGGER);
    }
}
