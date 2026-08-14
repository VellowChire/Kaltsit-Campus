package com.smartdigimkt.p1400s;

import com.anythink.core.api.ErrorCode;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferBannerView;

/* JADX INFO: renamed from: com.smartdigimkt.s.g */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18816g implements Runnable {
    final /* synthetic */ SDMMyOfferBannerView this$0;

    public RunnableC18816g(SDMMyOfferBannerView sDMMyOfferBannerView) {
        this.this$0 = sDMMyOfferBannerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdLoadFail(AbstractC17996b.m77003a(ErrorCode.placementIdError, ""));
        }
    }
}
