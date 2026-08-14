package com.smartdigimkt.p1400s;

import com.anythink.core.api.ErrorCode;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferRewardedVideoAd;

/* JADX INFO: renamed from: com.smartdigimkt.s.x */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18833x implements Runnable {
    final /* synthetic */ SDMMyOfferRewardedVideoAd this$0;

    public RunnableC18833x(SDMMyOfferRewardedVideoAd sDMMyOfferRewardedVideoAd) {
        this.this$0 = sDMMyOfferRewardedVideoAd;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdLoadFail(AbstractC17996b.m77003a(ErrorCode.placementIdError, ""));
        }
    }
}
