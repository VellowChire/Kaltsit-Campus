package com.smartdigimkt.p1396r1;

import com.smartdigimkt.p1372n2.InterfaceC18331m;
import com.smartdigimkt.sdk.basead.p1406ui.SplashEndCardView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.h6 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18635h6 implements InterfaceC18331m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SplashEndCardView f68599a;

    public C18635h6(SplashEndCardView splashEndCardView) {
        this.f68599a = splashEndCardView;
    }

    @Override // com.smartdigimkt.p1372n2.InterfaceC18331m
    /* JADX INFO: renamed from: a */
    public final void mo76466a(int i, int i2) {
        InterfaceC18597d0 interfaceC18597d0 = this.f68599a.mListener;
        if (interfaceC18597d0 != null) {
            interfaceC18597d0.mo77548a(i2);
        }
    }
}
