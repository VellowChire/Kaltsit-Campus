package com.smartdigimkt.p1400s;

import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferBannerView;

/* JADX INFO: renamed from: com.smartdigimkt.s.f */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18815f implements Runnable {
    final /* synthetic */ SDMMyOfferBannerView this$0;

    public RunnableC18815f(SDMMyOfferBannerView sDMMyOfferBannerView) {
        this.this$0 = sDMMyOfferBannerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdLoadFail(AbstractC17996b.m77003a("10001", "Please call setPlacementId(placementId) first."));
        }
    }
}
