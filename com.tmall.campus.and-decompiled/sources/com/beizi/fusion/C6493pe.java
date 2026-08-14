package com.beizi.fusion;

import android.view.View;
import com.beizi.fusion.InterfaceC6812z9;

/* JADX INFO: renamed from: com.beizi.fusion.pe */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6493pe extends C6167ec {
    @Override // com.beizi.fusion.C6784y9
    /* JADX INFO: renamed from: a */
    public void mo23767a(InterfaceC6813za interfaceC6813za, View view, Integer num) {
        InterfaceC6812z9 interfaceC6812z9 = this.f27800a;
        if (interfaceC6812z9 != null && (interfaceC6813za instanceof InterfaceC6812z9.a) && (interfaceC6812z9 instanceof InterfaceC6521qe)) {
            if (InterfaceC6812z9.a.REWARD_PRIMARY_CLOSE == interfaceC6813za) {
                ((InterfaceC6521qe) interfaceC6812z9).mo23980h(interfaceC6813za);
            }
            if (InterfaceC6812z9.a.REWARD_TO_PRIVILEGE == interfaceC6813za) {
                ((InterfaceC6521qe) this.f27800a).mo23981k(interfaceC6813za);
            }
            if (InterfaceC6812z9.a.REWARD_TO_END_CARD == interfaceC6813za) {
                ((InterfaceC6521qe) this.f27800a).mo23979b(interfaceC6813za);
            }
            if (InterfaceC6812z9.a.REWARD_TO_RETAIN == interfaceC6813za) {
                ((InterfaceC6521qe) this.f27800a).mo23978a(interfaceC6813za);
            }
        }
        super.mo23767a(interfaceC6813za, view, null);
    }
}
