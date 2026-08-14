package com.smartdigimkt.p1396r1;

import com.smartdigimkt.p1372n2.AbstractC18332n;
import com.smartdigimkt.sdk.basead.p1406ui.SplashEndCardView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.i6 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18643i6 implements InterfaceC18736v1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SplashEndCardView f68607a;

    public C18643i6(SplashEndCardView splashEndCardView) {
        this.f68607a = splashEndCardView;
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18736v1
    /* JADX INFO: renamed from: a */
    public final boolean mo76944a() {
        InterfaceC18597d0 interfaceC18597d0;
        SplashEndCardView splashEndCardView = this.f68607a;
        if (!AbstractC18332n.m77345a(splashEndCardView.f69469m, splashEndCardView.f69069b) || (interfaceC18597d0 = this.f68607a.mListener) == null) {
            return false;
        }
        interfaceC18597d0.mo77548a(9);
        return true;
    }
}
