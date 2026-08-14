package com.beizi.fusion;

import android.view.View;
import com.beizi.fusion.InterfaceC6812z9;

/* JADX INFO: renamed from: com.beizi.fusion.y9 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6784y9 implements InterfaceC6757xa {

    /* JADX INFO: renamed from: a */
    protected InterfaceC6812z9 f27800a;

    @Override // com.beizi.fusion.InterfaceC6757xa
    /* JADX INFO: renamed from: a */
    public void mo21044a() {
    }

    /* JADX INFO: renamed from: a */
    public void mo23767a(InterfaceC6813za interfaceC6813za, View view, Integer num) {
        InterfaceC6812z9 interfaceC6812z9 = this.f27800a;
        if (interfaceC6812z9 == null || !(interfaceC6813za instanceof InterfaceC6812z9.a)) {
            return;
        }
        if (InterfaceC6812z9.a.AD_CLOSE == interfaceC6813za) {
            interfaceC6812z9.mo26226d(interfaceC6813za);
        }
        if (InterfaceC6812z9.a.COMPLAIN_CONFIRM == interfaceC6813za) {
            this.f27800a.mo26227f(interfaceC6813za);
        }
        if (InterfaceC6812z9.a.AD_CLICK == interfaceC6813za) {
            this.f27800a.mo26225a(interfaceC6813za, view);
        }
        this.f27800a.mo26224a((InterfaceC6812z9.a) interfaceC6813za);
    }

    @Override // com.beizi.fusion.InterfaceC6757xa
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo21045a(InterfaceC6812z9 interfaceC6812z9) {
        this.f27800a = interfaceC6812z9;
        interfaceC6812z9.mo19479a(this);
    }
}
