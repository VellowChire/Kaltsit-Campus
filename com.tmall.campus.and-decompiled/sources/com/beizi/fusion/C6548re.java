package com.beizi.fusion;

import android.view.View;
import com.beizi.fusion.InterfaceC6576se;

/* JADX INFO: renamed from: com.beizi.fusion.re */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6548re implements InterfaceC6757xa {

    /* JADX INFO: renamed from: a */
    private InterfaceC6576se f26060a;

    @Override // com.beizi.fusion.InterfaceC6757xa
    /* JADX INFO: renamed from: a */
    public void mo21044a() {
    }

    /* JADX INFO: renamed from: a */
    public void m24129a(InterfaceC6813za interfaceC6813za, View view, Integer num) {
        InterfaceC6576se interfaceC6576se = this.f26060a;
        if (interfaceC6576se != null && (interfaceC6813za instanceof InterfaceC6576se.a) && InterfaceC6576se.a.REWARD_CLAIM_EVENT == interfaceC6813za) {
            interfaceC6576se.mo24484g(interfaceC6813za);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6757xa
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo21045a(InterfaceC6576se interfaceC6576se) {
        this.f26060a = interfaceC6576se;
        interfaceC6576se.mo19479a(this);
    }
}
