package com.smartdigimkt.p1400s;

import com.smartdigimkt.p1292a5.InterfaceC17498h;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferBannerView;

/* JADX INFO: renamed from: com.smartdigimkt.s.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C18814e implements InterfaceC17498h {
    final /* synthetic */ SDMMyOfferBannerView this$0;

    public C18814e(SDMMyOfferBannerView sDMMyOfferBannerView) {
        this.this$0 = sDMMyOfferBannerView;
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17498h
    public void onBannerClicked() {
        C19202e.m78157a().m78162a(new RunnableC18808a(this));
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17498h
    public void onBannerClose() {
        C19202e.m78157a().m78162a(new RunnableC18812c(this));
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17498h
    public void onBannerShow(boolean z) {
        C19202e.m78157a().m78162a(new RunnableC18810b(this));
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17498h
    public void onDeeplinkCallback(boolean z) {
        C19202e.m78157a().m78162a(new RunnableC18813d(this, z));
    }
}
