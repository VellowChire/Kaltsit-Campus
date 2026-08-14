package com.smartdigimkt.p1400s;

import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferBannerView;

/* JADX INFO: renamed from: com.smartdigimkt.s.h */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18817h implements Runnable {
    final /* synthetic */ SDMMyOfferBannerView this$0;

    public RunnableC18817h(SDMMyOfferBannerView sDMMyOfferBannerView) {
        this.this$0 = sDMMyOfferBannerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdLoaded();
        }
    }
}
