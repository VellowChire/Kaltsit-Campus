package com.smartdigimkt.p1400s;

import com.anythink.core.api.ErrorCode;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferInterstitialAd;

/* JADX INFO: renamed from: com.smartdigimkt.s.o */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18824o implements Runnable {
    final /* synthetic */ SDMMyOfferInterstitialAd this$0;

    public RunnableC18824o(SDMMyOfferInterstitialAd sDMMyOfferInterstitialAd) {
        this.this$0 = sDMMyOfferInterstitialAd;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdLoadFail(AbstractC17996b.m77003a(ErrorCode.placementIdError, ""));
        }
    }
}
