package com.smartdigimkt.p1400s;

import com.anythink.core.api.ErrorCode;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd;

/* JADX INFO: renamed from: com.smartdigimkt.s.z */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18835z implements Runnable {
    final /* synthetic */ SDMMyOfferSplashAd this$0;

    public RunnableC18835z(SDMMyOfferSplashAd sDMMyOfferSplashAd) {
        this.this$0 = sDMMyOfferSplashAd;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdLoadFail(AbstractC17996b.m77003a(ErrorCode.placementIdError, ""));
        }
    }
}
